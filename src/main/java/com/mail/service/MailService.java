package com.mail.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import java.io.File;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendMailWithAttachment(String[] toEmails,
                                       String subject,
                                       String attachmentPath) throws MessagingException {
        // 🔥 Static body (plain text, preserved formatting with \n)
        String body = """
                Dear Hiring Team,
                
                I am excited to apply for the Backend Java Developer position. With over 1.5 years of experience in Java, Spring Boot, and microservices, I am eager to contribute to your team by building scalable and secure backend solutions.
                
                At Infusion Analysts, I developed microservices using Java and Spring Boot, integrated Kafka for real-time event streaming, and designed RESTful APIs secured with OAuth2 and JWT. I optimized PostgreSQL and MySQL databases for performance and deployed applications on AWS. My work on projects like a nightlife platform and an employee management system aligns with focus on innovative technology solutions.
                
                Please find my resume attached for your review. I am enthusiastic about bringing my technical expertise and Agile collaboration skills. I’d be happy to discuss how I can support your team’s goals.
                
                Thank you for considering my application. I look forward to the opportunity to contribute to success.
                
                Best regards,
                Harsh Jain
                +91 9998900600
                harshjain2425@gmail.com
                """;

        for (String mail : toEmails) {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true);

            helper.setFrom("harshtemporaryhj@gmail.com");
            helper.setTo(mail);
            helper.setSubject(subject);
            helper.setText(body, false); // false = plain text

            FileSystemResource file = new FileSystemResource(new File(attachmentPath));
            helper.addAttachment(file.getFilename(), file);

            mailSender.send(message);
            System.out.println("✅ Mail sent successfully to: " + mail);
        }
    }
}
