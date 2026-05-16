package com.capgemini.ip.mavuno.service.bean.executor;

import java.net.URL;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.CommandExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;

/**
 * The Class MavunoWebDriver.
 */
public class MavunoWebDriver extends RemoteWebDriver {


    /** The reference browser. */
    private String referenceBrowser;

    /** The reference browser version. */
    private String referenceBrowserVersion;

    /** The reference os. */
    private String referenceOS;

    /** The driver browser. */
    private String driverBrowser;

    /** The driver browser version. */
    private String driverBrowserVersion;

    /** The driver os. */
    private String driverOS;

    /** The height. */
    private int height;

    /** The width. */
    private int width;

    /**
     * Instantiates a new mavuno web driver.
     */
    public MavunoWebDriver() {
        super();
        // TODO Auto-generated constructor stub
    }

    /**
     * Instantiates a new mavuno web driver.
     *
     * @param desiredCapabilities
     *            the desired capabilities
     */
    public MavunoWebDriver(final Capabilities desiredCapabilities) {
        super(desiredCapabilities);
        // TODO Auto-generated constructor stub
    }

    /**
     * Instantiates a new mavuno web driver.
     *
     * @param arg0
     *            the arg0
     * @param arg1
     *            the arg1
     * @param arg2
     *            the arg2
     */
    public MavunoWebDriver(final CommandExecutor arg0, final Capabilities arg1, final Capabilities arg2) {
        super(arg0, arg1, arg2);
        // TODO Auto-generated constructor stub
    }

    /**
     * Instantiates a new mavuno web driver.
     *
     * @param executor
     *            the executor
     * @param desiredCapabilities
     *            the desired capabilities
     */
    public MavunoWebDriver(final CommandExecutor executor, final Capabilities desiredCapabilities) {
        super(executor, desiredCapabilities);
        // TODO Auto-generated constructor stub
    }

    /**
     * Instantiates a new mavuno web driver.
     *
     * @param remoteAddress
     *            the remote address
     * @param desiredCapabilities
     *            the desired capabilities
     * @param requiredCapabilities
     *            the required capabilities
     */
    public MavunoWebDriver(final URL remoteAddress, final Capabilities desiredCapabilities, final Capabilities requiredCapabilities) {
        super(remoteAddress, desiredCapabilities, requiredCapabilities);
        // TODO Auto-generated constructor stub
    }

    /**
     * Instantiates a new mavuno web driver.
     *
     * @param remoteAddress
     *            the remote address
     * @param desiredCapabilities
     *            the desired capabilities
     */
    public MavunoWebDriver(final URL remoteAddress, final Capabilities desiredCapabilities) {
        super(remoteAddress, desiredCapabilities);
        // TODO Auto-generated constructor stub
    }

    /**
     * Gets the reference browser.
     *
     * @return the reference browser
     */
    public String getReferenceBrowser() {
        return referenceBrowser;
    }

    /**
     * Sets the reference browser.
     *
     * @param referenceBrowser
     *            the new reference browser
     */
    public void setReferenceBrowser(final String referenceBrowser) {
        this.referenceBrowser = referenceBrowser;
    }

    /**
     * Gets the reference browser version.
     *
     * @return the reference browser version
     */
    public String getReferenceBrowserVersion() {
        return referenceBrowserVersion;
    }

    /**
     * Sets the reference browser version.
     *
     * @param referenceBrowserVersion
     *            the new reference browser version
     */
    public void setReferenceBrowserVersion(final String referenceBrowserVersion) {
        this.referenceBrowserVersion = referenceBrowserVersion;
    }

    /**
     * Gets the reference os.
     *
     * @return the reference os
     */
    public String getReferenceOS() {
        return referenceOS;
    }

    /**
     * Sets the reference os.
     *
     * @param referenceOS
     *            the new reference os
     */
    public void setReferenceOS(final String referenceOS) {
        this.referenceOS = referenceOS;
    }


    /**
     * Gets the driver browser.
     *
     * @return the driver browser
     */
    public String getDriverBrowser() {
        return driverBrowser;
    }

    /**
     * Sets the driver browser.
     *
     * @param driverBrowser
     *            the new driver browser
     */
    public void setDriverBrowser(final String driverBrowser) {
        this.driverBrowser = driverBrowser;
    }

    /**
     * Gets the driver browser version.
     *
     * @return the driver browser version
     */
    public String getDriverBrowserVersion() {
        return driverBrowserVersion;
    }

    /**
     * Sets the driver browser version.
     *
     * @param driverBrowserVersion
     *            the new driver browser version
     */
    public void setDriverBrowserVersion(final String driverBrowserVersion) {
        this.driverBrowserVersion = driverBrowserVersion;
    }

    /**
     * Gets the driver os.
     *
     * @return the driver os
     */
    public String getDriverOS() {
        return driverOS;
    }

    /**
     * Sets the driver os.
     *
     * @param driverOS
     *            the new driver os
     */
    public void setDriverOS(final String driverOS) {
        this.driverOS = driverOS;
    }

    /**
     * Gets the height.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Sets the height.
     *
     * @param height
     *            the height to set
     */
    public void setHeight(final int height) {
        this.height = height;
    }

    /**
     * Gets the width.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Sets the width.
     *
     * @param width
     *            the width to set
     */
    public void setWidth(final int width) {
        this.width = width;
    }
}
