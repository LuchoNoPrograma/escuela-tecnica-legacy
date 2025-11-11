package com.uap.cpeyfp.model.service.impls;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;

@Service
@RequiredArgsConstructor
public class EmailServiceImpl {
    private final JavaMailSender javaMailSender;//NO TOCAR NO TOCAR, NO TOCAR!!!!!!!!!

    public void enviarEmail(String email, String asunto, String mensaje) throws MessagingException, jakarta.mail.MessagingException {
        MimeMessage mimeMessage = javaMailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

        helper.setTo(email);
        helper.setSubject(asunto);
        helper.setText(mensaje, true); // true indica que el contenido es HTML

        javaMailSender.send(mimeMessage);
    }
}
