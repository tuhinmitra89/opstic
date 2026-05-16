package com.capgemini.ip.mavuno.service.email;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;


/**
 * The Interface EmailNotificationService.
 */
public interface EmailNotificationService {

    /**
     * Send email.
     *
     * @param executionBean
     *            the execution bean
     */
    void sendEmail(ExecutionBean executionBean);

    /**
     * Send register email.
     *
     * @param user
     *            the user
     */
    void sendRegisterEmail(User user);

    public void sendMailForgotPassword(String to, String subject, String expirationUrl);

    public void sendMailSuccessResetPassword(final String to, final String subject, final String msg);
}
