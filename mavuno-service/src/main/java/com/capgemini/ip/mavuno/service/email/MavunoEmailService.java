package com.capgemini.ip.mavuno.service.email;

import javax.mail.MessagingException;
import javax.mail.internet.AddressException;

import org.springframework.mail.MailException;

import com.capgemini.ip.mavuno.persistence.entity.User;


public interface MavunoEmailService {
    // for plain text mails
    public void sendMail(String to, String subject, String msg) throws MessagingException;

    public void sendEmailTemplate(final String to, final String subject, final User user) throws MessagingException;

    public void sendForgotPassWordMail(final String to, final String subject, final String msg) throws MailException,
        AddressException, MessagingException;

    public void sendSuccessResetPassword(final String to, final String subject, final String msg) throws MailException,
        AddressException, MessagingException;

    // for attachment mails
    /*
     * public void sendMailWithAttachment(final String from, final String to,
     * final String subject, final String msg) throws MessagingException;
     */
}
