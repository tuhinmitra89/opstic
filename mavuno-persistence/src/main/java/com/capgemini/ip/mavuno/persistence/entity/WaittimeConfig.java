package com.capgemini.ip.mavuno.persistence.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Type;

/**
 * The Class WaittimeConfig.
 */
@Entity
@Table(name = "WAITTIME_CONFIG")
public class WaittimeConfig {


    /** The id. */
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private Long id;


    /** The user. */
    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID")
    private User user;


    /** The driver implicit waittime. */
    @Column(name = "DRIVER_IMPLICIT_WAITTIME")
    private int driverImplicitWaittime;


    /** The childwindow waittime. */
    @Column(name = "CHILDWINDOW_WAITTIME")
    private int childwindowWaittime;


    /** The navigatetourl waittime. */
    @Column(name = "NAVIGATETOURL_WAITTIME")
    private int navigatetourlWaittime;


    /** The element retry waittime. */
    @Column(name = "ELEMENT_RETRY_WAITTIME")
    private int elementRetryWaittime;


    /** The baseurl waittime. */
    @Column(name = "BASEURL_WAITTIME")
    private int baseurlWaittime;


    /** The email indicator. */
    @Column(name = "IS_EMAIL", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean emailIndicator = false;


    /** The parallel execution indicator. */
    @Column(name = "IS_PARALLEL_EXECUTION", insertable = true, nullable = false)
    @Type(type = "yes_no")
    private boolean parallelExecutionIndicator = false;

    /**
     * Checks if is email indicator.
     *
     * @return true, if is email indicator
     */
    public boolean isEmailIndicator() {
        return emailIndicator;
    }


    /**
     * Sets the email indicator.
     *
     * @param emailIndicator
     *            the new email indicator
     */
    public void setEmailIndicator(final boolean emailIndicator) {
        this.emailIndicator = emailIndicator;
    }


    /**
     * Gets the id.
     *
     * @return the id
     */
    public Long getId() {
        return id;
    }


    /**
     * Sets the id.
     *
     * @param id
     *            the new id
     */
    public void setId(final Long id) {
        this.id = id;
    }


    /**
     * Gets the user.
     *
     * @return the user
     */
    public User getUser() {
        return user;
    }


    /**
     * Sets the user.
     *
     * @param user
     *            the new user
     */
    public void setUser(final User user) {
        this.user = user;
    }


    /**
     * Gets the driver implicit waittime.
     *
     * @return the driver implicit waittime
     */
    public int getDriverImplicitWaittime() {
        return driverImplicitWaittime;
    }


    /**
     * Sets the driver implicit waittime.
     *
     * @param driverImplicitWaittime
     *            the new driver implicit waittime
     */
    public void setDriverImplicitWaittime(final int driverImplicitWaittime) {
        this.driverImplicitWaittime = driverImplicitWaittime;
    }


    /**
     * Gets the childwindow waittime.
     *
     * @return the childwindow waittime
     */
    public int getChildwindowWaittime() {
        return childwindowWaittime;
    }


    /**
     * Sets the childwindow waittime.
     *
     * @param childwindowWaittime
     *            the new childwindow waittime
     */
    public void setChildwindowWaittime(final int childwindowWaittime) {
        this.childwindowWaittime = childwindowWaittime;
    }


    /**
     * Gets the navigatetourl waittime.
     *
     * @return the navigatetourl waittime
     */
    public int getNavigatetourlWaittime() {
        return navigatetourlWaittime;
    }


    /**
     * Sets the navigatetourl waittime.
     *
     * @param navigatetourlWaittime
     *            the new navigatetourl waittime
     */
    public void setNavigatetourlWaittime(final int navigatetourlWaittime) {
        this.navigatetourlWaittime = navigatetourlWaittime;
    }


    /**
     * Gets the element retry waittime.
     *
     * @return the element retry waittime
     */
    public int getElementRetryWaittime() {
        return elementRetryWaittime;
    }


    /**
     * Sets the element retry waittime.
     *
     * @param elementRetryWaittime
     *            the new element retry waittime
     */
    public void setElementRetryWaittime(final int elementRetryWaittime) {
        this.elementRetryWaittime = elementRetryWaittime;
    }


    /**
     * Gets the baseurl waittime.
     *
     * @return the baseurl waittime
     */
    public int getBaseurlWaittime() {
        return baseurlWaittime;
    }


    /**
     * Sets the baseurl waittime.
     *
     * @param baseurlWaittime
     *            the new baseurl waittime
     */
    public void setBaseurlWaittime(final int baseurlWaittime) {
        this.baseurlWaittime = baseurlWaittime;
    }


    /**
     * Checks if is parallel execution indicator.
     *
     * @return true, if is parallel execution indicator
     */
    public boolean isParallelExecutionIndicator() {
        return parallelExecutionIndicator;
    }


    /**
     * Sets the parallel execution indicator.
     *
     * @param parallelExecutionIndicator
     *            the new parallel execution indicator
     */
    public void setParallelExecutionIndicator(final boolean parallelExecutionIndicator) {
        this.parallelExecutionIndicator = parallelExecutionIndicator;
    }

}
