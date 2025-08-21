package com.ecommerce.micropanier.service;

import com.ecommerce.micropanier.dto.Client;
import com.ecommerce.micropanier.entity.Utilisateur;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
public class EmailService {

    private JavaMailSender mailSender;
    private final VerificationTokenService verificationTokenService;

    public EmailService(VerificationTokenService verificationTokenService) {
        this.verificationTokenService = verificationTokenService;
    }

    public void envoyerEmailVerification(Utilisateur client) {
        String token = verificationTokenService.genererToken(client);

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(client.getEmail());
        message.setSubject("Vérification de votre email");
        message.setText("Bonjour " + client.getNom() + ",\n\nVeuillez cliquer sur le lien suivant pour vérifier votre adresse email : " +
                "http://localhost:8989/verifie-email?token=" + token);

        mailSender.send(message);
    }

    public void envoyerNotification(String emailDestinataire, String sujet, String messageTexte) throws MessagingException, MessagingException {
        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true);
        helper.setTo(emailDestinataire);
        helper.setSubject(sujet);
        helper.setText(messageTexte, true);
        mailSender.send(message);
    }


}
