package sn.famata.gestion_librerie.mail;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.io.File;
import java.util.Properties;

public class SendEmail {

    private static final String FROM = "famata.thiam2004@gmail.com";
    private static final String PASSWORD = "epxh edwj ogrp phxa"; // IMPORTANT

    public static void envoyerEmailAvecPdf(String destinataire,
                                           String sujet,
                                           String messageTexte,
                                           String cheminPdf) throws Exception {

        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "465");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(FROM, PASSWORD);
                    }
                });

        Message message = new MimeMessage(session);
        message.setFrom(new InternetAddress(FROM));
        message.setRecipients(Message.RecipientType.TO,
                InternetAddress.parse(destinataire));
        message.setSubject(sujet);

        // 🔹 Partie texte
        MimeBodyPart textPart = new MimeBodyPart();
        textPart.setText(messageTexte);

        // 🔹 Partie pièce jointe
        MimeBodyPart attachmentPart = new MimeBodyPart();
        attachmentPart.attachFile(new File(cheminPdf));

        Multipart multipart = new MimeMultipart();
        multipart.addBodyPart(textPart);
        multipart.addBodyPart(attachmentPart);

        message.setContent(multipart);

        Transport.send(message);

        System.out.println("MAIL AVEC PDF ENVOYÉ !");
    }
}
