package com.capgemini.ip.mavuno.listener;

import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.persistence.service.LoginHelper;
import com.capgemini.ip.mavuno.utilities.SpringApplicationContext;


/**
 * The listener interface for receiving mavunoSession events. The class that is
 * interested in processing a mavunoSession event implements this interface,
 * and the object created with that class is registered with a component using
 * the component's <code>addMavunoSessionListener<code> method. When
 * the mavunoSession event occurs, that object's appropriate
 * method is invoked.
 *
 * @see MavunoSessionEvent
 */
public class MavunoSessionListener implements HttpSessionListener {
    /** The logger. */
    private static final Logger logger = Logger.getLogger(MavunoSessionListener.class);

    /** The login helper. */
    private LoginHelper loginHelper;

    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.http.HttpSessionListener#sessionCreated(javax.servlet.
     * http.HttpSessionEvent)
     */
    @Override
    public void sessionCreated(final HttpSessionEvent sessionEvent) {

    }

    /*
     * (non-Javadoc)
     * 
     * @see
     * javax.servlet.http.HttpSessionListener#sessionDestroyed(javax.servlet
     * .http.HttpSessionEvent)
     */
    @Override
    public void sessionDestroyed(final HttpSessionEvent sessionEvent) {
        if (sessionEvent.getSession() != null) {
            proccessLogout(sessionEvent);
        }
    }

    private synchronized void proccessLogout(HttpSessionEvent sessionEvent) {

        final String authenticated_user = (String) sessionEvent.getSession().getAttribute("authenticated_user");
        final SpringApplicationContext springApplicationContext = SpringApplicationContext.getInstance();
        loginHelper = springApplicationContext.getApplicationContext().getBean(LoginHelper.class);

        if (authenticated_user != null && !authenticated_user.isEmpty()) {
            logger.info("Expiring session for User " + authenticated_user);
            loginHelper.proccessLogout(authenticated_user);
        }
    }
}
