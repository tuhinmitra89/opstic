/**
 *
 */
package com.capgemini.ip.mavuno.event.handler;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.AuthenticationPopupBean;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * The Class AuthenticationPopupHandler.
 *
 * @author marathod
 */
public class AuthenticationPopupHandler implements EventHandler {

    /** The logger. */
    private static final Logger logger = Logger.getLogger(AuthenticationPopupHandler.class);

    /** The Constant AUTH. */
    private final static String AUTH = "AUTH";

    /** The Constant ERROR_MESSAGE. */
    private final static String ERROR_MESSAGE = "Unable to enter Authentication Popup credentials";

    /** The Constant SUCCESS_MESSAGE. */
    private final static String SUCCESS_MESSAGE = "Authentication Popup credentials entered successfully";

    /** The security cert handler. */
    @Autowired
    private EventHandler securityCertHandler;

    /** The base url. */
    private String baseUrl = "";

    /** The futures. */
    private List<Future<String>> futures;

    /** The executor service. */
    private ExecutorService executorService;


    /**
     * Submit waiting thread before event.
     *
     * @param eventContext
     *            the event context
     * @throws MavunoException
     *             the mavuno exception
     */
    public void submitWaitingThreadBeforeEvent(final EventContext eventContext) throws MavunoException {
        // eventContext.setTakeScreenShot(true);
        logger.info("AuthenticationPopupHandler.submitWaitingThreadBeforeEvent() started.");
        final List<String> authCredentials = getAuthCredentials(eventContext);
        logger.info("List of authCredentials created.");
        final List<AuthenticationPopupExecutor> executors = new ArrayList<AuthenticationPopupExecutor>();

        for (int i = 0; i < authCredentials.size(); i++) {
            // CHECK IF THE EXECUTION EVENT IS COMING FROM BASE URL OR STEP
            if (eventContext.getEventEnum().equals(EventEnum.baseurl) && i == 0) {
                baseUrl = authCredentials.get(i);
            } else {
                final List<String> lst = Arrays.asList(authCredentials.get(i).split(":"));
                if (lst != null && lst.size() > 1 && lst.get(0).equalsIgnoreCase(AUTH)) {
                    final String userName = lst.get(1);
                    final String password = lst.get(2);
                    final long waitTime = Long.valueOf(lst.get(3)) * 1000;
                    final AuthenticationPopupBean authenticationPopupBean = new AuthenticationPopupBean();
                    authenticationPopupBean.setUserName(userName);
                    authenticationPopupBean.setPassword(password);
                    authenticationPopupBean.setWaitTime(waitTime);
                    authenticationPopupBean.setEventContext(eventContext);
                    final AuthenticationPopupExecutor authenticationPopupExecutor = new AuthenticationPopupExecutor();
                    authenticationPopupExecutor.setAuthenticationPopupBean(authenticationPopupBean);
                    executors.add(authenticationPopupExecutor);
                }
            }
        }

        logger.info("List of executors created.");
        futures = new ArrayList<Future<String>>();
        executorService = Executors.newSingleThreadExecutor();

        for (final AuthenticationPopupExecutor executor : executors) {
            final Future<String> future = executorService.submit(executor);
            futures.add(future);
            logger.info(Thread.currentThread().getName() + " is submitted...");
        }
    }

    /**
     * Perform authentication after event.
     *
     * @param eventContext
     *            the event context
     * @throws MavunoException
     *             the mavuno exception
     */
    public void performAuthenticationAfterEvent(final EventContext eventContext) throws MavunoException {
        logger.info("performAuthenticationAfterEvent called.");
        try {
            for (final Future<String> future : futures) {
                final String status = future.get();
                if (status.equalsIgnoreCase("failed")) {
                    logger.error("Execution failed in Authentication Popup Handler thread.");
                    setStatusInEventContext("Fail", ERROR_MESSAGE, eventContext);
                }
            }
            if (executorService != null) {
                executorService.awaitTermination(1, TimeUnit.SECONDS);
                executorService.shutdown();
            }
            setStatusInEventContext("Pass", SUCCESS_MESSAGE, eventContext);
        } catch (final Exception e) {
            logger.error("An exception occured due to " + e.getMessage());
            setStatusInEventContext("Fail", ERROR_MESSAGE, eventContext);
            throw new MavunoException(e);
        }
        logger.info("performAuthenticationAfterEvent finished.");
    }

    /**
     * Sets the status in event context.
     *
     * @param status
     *            the status
     * @param statusMessage
     *            the status message
     * @param eventContext
     *            the event context
     */
    private void setStatusInEventContext(final String status, String statusMessage, final EventContext eventContext) {
        if (eventContext.getResultMap() != null && eventContext.getStep() != null) {
            final Result existingResult = eventContext.getResultMap().get(eventContext.getStep());
            if (existingResult != null) {
                statusMessage = existingResult.getMessage() + ", " + statusMessage;
            }
            eventContext.getResultMap().put(eventContext.getStep(), new Result(status, statusMessage));
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
     * .ip.mavuno.event.handler.EventContext)
     */
    @Override
    public void handleEvent(final EventContext eventContext) throws MavunoException {
        logger.info("AuthenticationPopupHandler.handleEvent() started.");
        try {
            submitWaitingThreadBeforeEvent(eventContext);
            if (!baseUrl.trim().equals("")) {
                eventContext.getWebDriver().get(baseUrl);
            }
            handleSecurityCertificationErrorPage(eventContext);
            performAuthenticationAfterEvent(eventContext);
        } catch (final Exception e) {
            logger.error("An exception occured in AuthenticationPopupHandler.handleEvent(). The error is " + e.getMessage());
        }

        logger.info("AuthenticationPopupHandler.handleEvent() finished.");
    }

    /**
     * <p>
     * <b> TODO : Insert description of the method's responsibility/role. </b>
     * </p>
     *
     * @param eventContext
     *            the event context
     * @throws MavunoException
     *             the mavuno exception
     */
    private void handleSecurityCertificationErrorPage(final EventContext eventContext) throws MavunoException {
        try {
            securityCertHandler.handleEvent(eventContext);
        } catch (final MavunoException e) {
            logger.error("A MavunoException occured while executing Security Certification Handler. The exception is "
                + e.getMessage());
        }
    }

    /**
     * Gets the auth credentials.
     *
     * @param eventContext
     *            the event context
     * @return the auth credentials
     */
    private List<String> getAuthCredentials(final EventContext eventContext) {
        final String searchValue = eventContext.getSearchData();
        if (searchValue != null) {
            return Arrays.asList(searchValue.split(","));
        } else {
            return Collections.emptyList();
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
     * (com.capgemini.ip.mavuno.event.handler.EventContext)
     */
    @Override
    public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
        logger.info("AuthenticationPopuHandler isExecutableEvent not supported!!");
        return false;
    }

    /**
     * @param securityCertHandler
     *            the securityCertHandler to set
     */
    public void setSecurityCertHandler(final EventHandler securityCertHandler) {
        this.securityCertHandler = securityCertHandler;
    }

}
