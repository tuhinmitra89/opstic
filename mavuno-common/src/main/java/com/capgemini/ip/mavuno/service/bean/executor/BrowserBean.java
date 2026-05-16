package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

/**
 * The Class BrowserBean.
 */
public class BrowserBean {

    /** The browser name. */
    private String browserName;

    /** The browser img. */
    private String browserImg;

    /**
     * Gets the browser img.
     *
     * @return the browser img
     */
    public String getBrowserImg() {
        return browserImg;
    }

    /**
     * Sets the browser img.
     *
     * @param browserImg
     *            the new browser img
     */
    public void setBrowserImg(final String browserImg) {
        this.browserImg = browserImg;
    }

    /** The browser version. */
    List<String> browserVersion;

    /**
     * Gets the browser name.
     *
     * @return the browser name
     */
    public String getBrowserName() {
        return browserName;
    }

    /**
     * Sets the browser name.
     *
     * @param browserName
     *            the new browser name
     */
    public void setBrowserName(final String browserName) {
        this.browserName = browserName;
    }

    /**
     * Gets the browser version.
     *
     * @return the browser version
     */
    public List<String> getBrowserVersion() {
        return browserVersion;
    }

    /**
     * Sets the browser version.
     *
     * @param browserVersion
     *            the new browser version
     */
    public void setBrowserVersion(final List<String> browserVersion) {
        this.browserVersion = browserVersion;
    }
}
