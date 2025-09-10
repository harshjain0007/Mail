package com.mail.controller;

import com.mail.service.MailService;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/mail")
public class MailController {

    @Autowired
    private MailService mailService;

    @PostMapping("/send")
    public String sendMail(@RequestParam("toEmail") String[] toEmails,
                           @RequestParam String subject,
                           @RequestParam String attachmentPath) {
        try {
            mailService.sendMailWithAttachment(toEmails, subject, attachmentPath);
            return " Mail sent successfully!";
        } catch (MessagingException e) {
            return " Error while sending mail: " + e.getMessage();
        }
    }
}
