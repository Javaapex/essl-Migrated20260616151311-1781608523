package com.example.project.service;

.example.project.service;

import com.example.project.model.Log;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessage;
import org.springframework.mail.javamail.MimeMessageHelper;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.InternetAddress;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmailServiceTest {

    @Mock
    private JavaMailSender mailSender;

    @InjectMocks
    private EmailService emailService;

    @BeforeEach
    public void setup() {
        emailService = new EmailService(mailSender);
    }

    @Test
    public void testSendHtmlEmail_ToNull_ThrowsMessagingException() {
        assertThrows(MessagingException.class, () -> emailService.sendHtmlEmail(null, new String[]{}, new String[]{}, "Subject", "Content"));
    }

    @Test
    public void testSendHtmlEmail_ToEmptyArray_ThrowsMessagingException() {
        assertThrows(MessagingException.class, () -> emailService.sendHtmlEmail(new String[0], new String[]{}, new String[]{}, "Subject", "Content"));
    }

    @Test
    public void testSendHtmlEmail_ToValid() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Subject";
        String htmlContent = "Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender).setFrom(any(String.class));
        verify(mailSender).setTo(to);
        verify(mailSender).setCc(cc);
        verify(mailSender).setBcc(bcc);
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }

    @Test
    public void testSendHtmlEmail_CcNull_DoesNotSetCC() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = null;
        String[] bcc = {"bcc@example.com"};
        String subject = "Subject";
        String htmlContent = "Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender).setFrom(any(String.class));
        verify(mailSender).setTo(to);
        verify(mailSender, never()).setCc(any(String[].class));
        verify(mailSender).setBcc(bcc);
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }

    @Test
    public void testSendHtmlEmail_BccNull_DoesNotSetBCC() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = null;
        String subject = "Subject";
        String htmlContent = "Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender).setFrom(any(String.class));
        verify(mailSender).setTo(to);
        verify(mailSender).setCc(cc);
        verify(mailSender, never()).setBcc(any(String[].class));
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }

    @Test
    public void testSendHtmlEmail_FromNull_DoesNotSetFrom() throws MessagingException {
        String[] to = {"to@example.com"};
        String[] cc = {"cc@example.com"};
        String[] bcc = {"bcc@example.com"};
        String subject = "Subject";
        String htmlContent = "Content";

        emailService.sendHtmlEmail(to, cc, bcc, subject, htmlContent);

        verify(mailSender).send(any(MimeMessage.class));
        verify(mailSender).createMimeMessage();
        verify(mailSender, never()).setFrom(any(String.class));
        verify(mailSender).setTo(to);
        verify(mailSender).setCc(cc);
        verify(mailSender).setBcc(bcc);
        verify(mailSender).setSubject(subject);
        verify(mailSender).setText(htmlContent, true);
    }
}