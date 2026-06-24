package com.sponsor.util;

import jakarta.mail.*;
import jakarta.mail.internet.*;

import java.util.Properties;

public class EmailUtil {

    public static void sendOTP(String recipientEmail, String otp) {

        final String senderEmail = "pavankukkapalli123@gmail.com";
        final String appPassword = "kqlx qtwy xeoq hxtg";

        Properties props = new Properties();

        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(props,
                new Authenticator() {
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new PasswordAuthentication(
                                senderEmail,
                                appPassword);
                    }
                });

        try {

            Message message = new MimeMessage(session);

            message.setFrom(new InternetAddress(senderEmail));

            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(recipientEmail));

            message.setSubject("OTP Verification");

            message.setText(
                    "Your OTP is: " + otp);

            Transport.send(message);

            System.out.println("OTP Email Sent Successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}