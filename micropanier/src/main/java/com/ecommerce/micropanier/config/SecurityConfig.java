package com.ecommerce.micropanier.config;

import com.ecommerce.micropanier.entity.Utilisateur;
import com.ecommerce.micropanier.repository.UtilisateurRepository;
import com.ecommerce.micropanier.service.CustomerUserDetailsService;
import com.ecommerce.micropanier.service.EmailService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.util.Set;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final CustomerUserDetailsService customUserDetailsService;
    private final UtilisateurRepository utilisateurRepository;
    private final EmailService emailService;

    public SecurityConfig(CustomerUserDetailsService customUserDetailsService, UtilisateurRepository utilisateurRepository, EmailService emailService) {
        this.customUserDetailsService = customUserDetailsService;
        this.utilisateurRepository = utilisateurRepository;
        this.emailService = emailService;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests((authorize) -> authorize
                        .requestMatchers("/login", "/user/", "/produits", "/inscription-client").permitAll()
                        .requestMatchers("/admin/").hasRole("ADMIN")
                        .anyRequest().authenticated()
                )
                .formLogin((form) -> form
                        .loginPage("/login")
                        .failureUrl("/login?error=true")
                        .successHandler(customAuthenticationSuccessHandler(utilisateurRepository, emailService)) // Passer les paramètres ici
                        .permitAll()
                )
                .logout((logout) -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                );
        return http.build();
    }

    @Bean
    AuthenticationSuccessHandler customAuthenticationSuccessHandler(UtilisateurRepository utilisateurRepository, EmailService emailService) {
        return (request, response, authentication) -> {
            // Récupérer l'email de l'utilisateur authentifié
            String email = authentication.getName();

            // Chercher l'utilisateur dans le repository
            Utilisateur utilisateur = utilisateurRepository.findByEmail(email).orElse(null);

            if (utilisateur == null) {
                // Si l'utilisateur n'existe pas dans la base (ce qui ne devrait pas arriver après authentification réussie)
                request.getSession().setAttribute("message", "Utilisateur introuvable.");
                response.sendRedirect("/login");
                return;
            }

            // Vérification de l'activation de l'utilisateur
            if (!utilisateur.isActif()) {
                // Envoyer un email de vérification et informer l'utilisateur
                emailService.envoyerEmailVerification(utilisateur);
                request.getSession().setAttribute("message", "Votre compte n'est pas activé. Un email vous a été envoyé pour l'activer.");
                response.sendRedirect("/login");

            } else {
                // Vérification des rôles et redirection en conséquence
                Set<String> roles = AuthorityUtils.authorityListToSet(authentication.getAuthorities());

                if (roles.contains("ROLE_ADMIN")) {
                    response.sendRedirect("/admin/dasboard");
                } else if (roles.contains("ROLE_USER")) {
                    response.sendRedirect("/produits");
                } else {
                    response.sendRedirect("/produits");  // Redirection par défaut
                }
            }
        };
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    AuthenticationManager authenticationManager(HttpSecurity http, PasswordEncoder passwordEncoder) throws Exception {
        AuthenticationManagerBuilder authenticationManagerBuilder = http.getSharedObject(AuthenticationManagerBuilder.class);
        authenticationManagerBuilder.userDetailsService(customUserDetailsService).passwordEncoder(passwordEncoder);
        return authenticationManagerBuilder.build();
    }
}
