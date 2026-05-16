package com.capgemini.ip.mavuno.service.email.impl;

import java.util.HashMap;
import java.util.Map;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

import org.apache.log4j.Logger;
import org.apache.velocity.app.VelocityEngine;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.mail.javamail.MimeMessagePreparator;
import org.springframework.ui.velocity.VelocityEngineUtils;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.email.MavunoEmailService;

/**
 * The Class MavunoEmailServiceImpl.
 */
public class MavunoEmailServiceImpl implements MavunoEmailService {
    /** The logger. */
    private static final Logger logger = Logger.getLogger(MavunoEmailServiceImpl.class);

    /** The mail sender. */
    private JavaMailSender mailSender;

    private VelocityEngine velocityEngine;

    /** The email from. */
    private String emailFrom;

    /**
     * Gets the email from.
     *
     * @return the email from
     */
    public String getEmailFrom() {
        return emailFrom;
    }

    /**
     * Sets the email from.
     *
     * @param emailFrom
     *            the new email from
     */
    public void setEmailFrom(final String emailFrom) {
        this.emailFrom = emailFrom;
    }

    /**
     * Sets the mail sender.
     *
     * @param mailSender
     *            the new mail sender
     */
    public void setMailSender(final JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    /**
     * Method to send plain text emails.
     *
     * @param to
     *            the to
     * @param subject
     *            the subject
     * @param msg
     *            the msg
     * @throws MessagingException
     *             the messaging exception
     */
    @Override
    public void sendMail(final String to, final String subject, final String msg) throws MessagingException {
        // TODO Auto-generated method stub
        final SimpleMailMessage message = new SimpleMailMessage();

        message.setFrom(getEmailFrom());
        message.setTo(to);
        message.setSubject(subject);
        message.setText(msg);
        logger.info("emailFrom = " + emailFrom + "    to = " + to);
        logger.info("Email message - " + msg);
        mailSender.send(message);
    }

    @Override
    public void sendEmailTemplate(final String to, final String subject, final User user) throws MessagingException {
        final MimeMessagePreparator preparator = new MimeMessagePreparator() {
            @Override
            @SuppressWarnings({"rawtypes", "unchecked"})
            public void prepare(final MimeMessage mimeMessage) throws Exception {
                final MimeMessageHelper message = new MimeMessageHelper(mimeMessage);
                message.setFrom(getEmailFrom());
                message.setTo(to);
                message.setSubject("Register New User");
                final Map model = new HashMap();
                model.put("emailMessage", user);
                System.out.println("velocityEngine" + velocityEngine);
                final String text = VelocityEngineUtils.mergeTemplateIntoString(velocityEngine, "registerUser.vm", "UTF-8", model);
                message.setText(text, true);
            }
        };
        try {
            this.mailSender.send(preparator);
        } catch (final MailException ex) {
            ex.printStackTrace();
            logger.error(ex.getMessage());

        }
    }

    @Override
    public void sendForgotPassWordMail(final String to, final String subject, final String msg) throws MailException,
        AddressException, MessagingException {

        final MimeMessage message = mailSender.createMimeMessage();
        message.setFrom(new InternetAddress(getEmailFrom()));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject(subject);
        String content = "<font color=blue>Set your new password with below provided link :-</font><br>";
        content += "<br><a href = " + msg + "\">Click here to reset</a><br>";
        content += "<i>This is a system-generated message through <b>Forget Password Support</b> requested by you. If you believe this is an error, please contact your support immediately.Link expires after being used once.</i><br>";
        message.setContent(content, "text/html");

        mailSender.send(message);
        System.out.println("message sent....");
        logger.info("Mail Sent Successfully...!");
    }

    @Override
    public void sendSuccessResetPassword(final String to, final String subject, final String msg) throws MailException,
        AddressException, MessagingException {
        final MimeMessage message = mailSender.createMimeMessage();
        message.setFrom(new InternetAddress(getEmailFrom()));
        message.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
        message.setSubject(subject);
        String content = "<br><font color=blue>" + msg + "</font><br>";
        content += "<br><i>You have successfully updated your password. If you did not perform this request please contact your administrator immediately. </i><br>";
        message.setContent(content, "text/html");

        mailSender.send(message);
        System.out.println("password reset successful....");
        logger.info("password reset successful....!");

    }

    /**
     * @return the velocityEngine
     */
    public VelocityEngine getVelocityEngine() {
        return velocityEngine;
    }

    /**
     * @param velocityEngine
     *            the velocityEngine to set
     */
    public void setVelocityEngine(final VelocityEngine velocityEngine) {
        this.velocityEngine = velocityEngine;
    }

    /**
     * Method to send emails with attachment
     *
     * @Override public void sendMailWithAttachment(final String from, final
     *           String to, final String subject, final String msg) throws
     *           MessagingException { // TODO Auto-generated method stub final
     *           MimeMessage message = mailSender.createMimeMessage();
     *
     *           final MimeMessageHelper helper = new
     *           MimeMessageHelper(message, true); helper.setFrom(emailFrom);
     *           helper.setTo(to); helper.setSubject(subject);
     *           helper.setText(msg);
     *
     *           // FETCH DB RECORDS
     *
     *           // attach the file final FileSystemResource file = new
     *           FileSystemResource(new File("C:/Desert.jpg"));
     *           helper.addAttachment("attachImage.jpg", file);
     *
     *           mailSender.send(message); }
     */
}
