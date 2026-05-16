package com.capgemini.ip.mavuno.service.email.impl;

import javax.mail.MessagingException;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;
import com.capgemini.ip.mavuno.service.email.MavunoEmailService;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;

/**
 * The Class EmailNotificationServiceImpl.
 */
@Service("emailNotificationService")
public class EmailNotificationServiceImpl implements EmailNotificationService {

    /** The logger. */
    private static final Logger logger = Logger.getLogger(EmailNotificationServiceImpl.class);

    /** The batch execution bo. */
    @Autowired
    private BatchExecutionBO batchExecutionBO;

    /** The mavuno email service. */
    @Autowired
    @Qualifier("mavunoEmailService")
    private MavunoEmailService mavunoEmailService;

    /** The user dao. */
    @Autowired
    private UserDAO userDAO;

    /** The waittime config dao. */
    @Autowired
    WaittimeConfigDAO waittimeConfigDAO;


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.service.email.EmailNotificationService#sendEmail
     * (com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean)
     */
    @Override
    public void sendEmail(final ExecutionBean executionBean) {
        // Get batch details for email notification
        final String userName = executionBean.getUserName();
        final User globalAdminUser = userDAO.getGlobalAdminUser();
        final Long globalAdminUserId = globalAdminUser.getId();
        final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(globalAdminUserId).isEmailIndicator();
        // if global admin user of form have email enabled.
        if (isEmailNotify) {
            final Batch batchDetails = batchExecutionBO.getBatchTestScriptDetail(executionBean.getBatchName());

            final String msgBody = "Batch Name : " + batchDetails.getBatchName() + "\n" + "\nStatus : "
                + batchDetails.getBatchStatus() + "\n" + "\nExecution Type : " + batchDetails.getBatchType() + "\n"
                + "\nStart Date Time : " + batchDetails.getStartDtm() + "\n" + "\nEnd Date Time : " + batchDetails.getEndDtm()
                + "\n" + "\nHub URL : " + batchDetails.getGridUrl() + "\n" + "\nUser : " + batchDetails.getUserName();

            // get user email-id by username
            final User userDetails = batchExecutionBO.getUserDetails(userName);

            // get toEmail
            final String toEmail = userDetails.getEmailId();

            try {
                mavunoEmailService.sendMail(toEmail, "Mavuno Batch Execution Details", "" + msgBody);
            } catch (final MessagingException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
    }


    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.service.email.EmailNotificationService#
     * sendRegisterEmail(com.capgemini.ip.mavuno.persistence.entity.User)
     */
    @Override
    public void sendRegisterEmail(final User user) {
        final User globalAdminUser = userDAO.getGlobalAdminUser();
        final String globalAdminEmailId = globalAdminUser.getEmailId();
        final Long globalAdminUserId = globalAdminUser.getId();
        final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(globalAdminUserId).isEmailIndicator();
        if (isEmailNotify) {
            logger.info("Notification enabled...mail sending");
            try {
                mavunoEmailService.sendEmailTemplate(globalAdminEmailId, "Register New User", user);
            } catch (final MessagingException e) {
                e.printStackTrace();
            }
        } else {
            logger.info("Email Notification disabled.....Do not send mail");
        }
    }


    @Override
    public void sendMailForgotPassword(final String to, final String subject, final String expirationUrl) {
        final User globalAdminUser = userDAO.getGlobalAdminUser();
        final Long globalAdminUserId = globalAdminUser.getId();
        final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(globalAdminUserId).isEmailIndicator();
        if (isEmailNotify) {
            logger.info("Forgot Password...mail sending");
//            System.out.println("Forgot Password...mail sending");
            try {
                mavunoEmailService.sendForgotPassWordMail(to, subject, expirationUrl);
            } catch (final MessagingException e) {
                e.printStackTrace();
            }

        } else {
            logger.info("Email Notification disabled.....Do not send mail");
//            System.out.println("Email Notification disabled.....Do not send mail");
        }

    }


    @Override
    public void sendMailSuccessResetPassword(String to, String subject, String msg) {
        final User globalAdminUser = userDAO.getGlobalAdminUser();
        final Long globalAdminUserId = globalAdminUser.getId();
        final boolean isEmailNotify = waittimeConfigDAO.getWaittimeConfig(globalAdminUserId).isEmailIndicator();
        if (isEmailNotify) {
            logger.info("Reset Password...mail sending");
//            System.out.println("Reset Password...mail sending");
            try {
                mavunoEmailService.sendSuccessResetPassword(to, subject, msg);
            } catch (final MessagingException e) {
                e.printStackTrace();
            }

        } else {
            logger.info("Email Notification disabled.....Do not send mail");
//            System.out.println("Email Notification disabled.....Do not send mail");
        }
        
    }
}
