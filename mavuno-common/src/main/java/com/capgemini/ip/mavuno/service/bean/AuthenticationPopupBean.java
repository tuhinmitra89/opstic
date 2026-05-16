package com.capgemini.ip.mavuno.service.bean;

import com.capgemini.ip.mavuno.event.handler.EventContext;

/**
 * The Class AuthenticationPopupBean.
 *
 * @author marathod
 */
public class AuthenticationPopupBean {

    /** The event context. */
    private EventContext eventContext;

    /** The user name. */
    private String userName;

    /** The password. */
    private String password;

    /** The wait time. */
    private long waitTime;

    /**
     * Gets the event context.
     *
     * @return the eventContext
     */
    public EventContext getEventContext() {
        return eventContext;
    }

    /**
     * Sets the event context.
     *
     * @param eventContext
     *            the eventContext to set
     */
    public void setEventContext(final EventContext eventContext) {
        this.eventContext = eventContext;
    }

    /**
     * Gets the user name.
     *
     * @return the userName
     */
    public String getUserName() {
        return userName;
    }

    /**
     * Sets the user name.
     *
     * @param userName
     *            the userName to set
     */
    public void setUserName(final String userName) {
        this.userName = userName;
    }

    /**
     * Gets the password.
     *
     * @return the password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the password.
     *
     * @param password
     *            the password to set
     */
    public void setPassword(final String password) {
        this.password = password;
    }

    /**
     * Gets the wait time.
     *
     * @return the waitTime
     */
    public long getWaitTime() {
        return waitTime;
    }

    /**
     * Sets the wait time.
     *
     * @param waitTime
     *            the waitTime to set
     */
    public void setWaitTime(final long waitTime) {
        this.waitTime = waitTime;
    }


}
