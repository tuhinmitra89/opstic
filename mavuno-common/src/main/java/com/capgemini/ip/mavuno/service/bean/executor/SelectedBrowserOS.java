/**
 *
 */
package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

/**
 * The Class SelectedBrowserOS.
 *
 * @author nwahane
 */
public class SelectedBrowserOS {

	/** The selected broswer. */
	private String selectedBroswer;

	/** The broswer version. */
	private String broswerVersion;

	/** The operating system. */
	private String operatingSystem;

	/** The execution id. */
	private int executionId;

	/** The browser count. */
	private int browserCount;

	private String udid;
	private List<String> udidListOfDevice;
	private int parentExecutionId;

	/**
	 * Gets the selected broswer.
	 *
	 * @return the selectedBroswer
	 */
	public String getSelectedBroswer() {
		return this.selectedBroswer;
	}

	/**
	 * Sets the selected broswer.
	 *
	 * @param selectedBroswer
	 *            the selectedBroswer to set
	 */
	public void setSelectedBroswer(final String selectedBroswer) {
		this.selectedBroswer = selectedBroswer;
	}

	/**
	 * Gets the broswer version.
	 *
	 * @return the broswerVersion
	 */
	public String getBroswerVersion() {
		return this.broswerVersion;
	}

	/**
	 * Sets the broswer version.
	 *
	 * @param broswerVersion
	 *            the broswerVersion to set
	 */
	public void setBroswerVersion(final String broswerVersion) {
		this.broswerVersion = broswerVersion;
	}

	/**
	 * Gets the operating system.
	 *
	 * @return the operatingSystem
	 */
	public String getOperatingSystem() {
		return this.operatingSystem;
	}

	/**
	 * Sets the operating system.
	 *
	 * @param operatingSystem
	 *            the operatingSystem to set
	 */
	public void setOperatingSystem(final String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}

	/**
	 * Gets the execution id.
	 *
	 * @return the executionId
	 */
	public int getExecutionId() {
		return executionId;
	}

	/**
	 * Sets the execution id.
	 *
	 * @param executionId
	 *            the executionId to set
	 */
	public void setExecutionId(final int executionId) {
		this.executionId = executionId;
	}

	public int getBrowserCount() {
		return browserCount;
	}

	public void setBrowserCount(final int browserCount) {
		this.browserCount = browserCount;
	}

	public List<String> getUdidListOfDevice() {
		return udidListOfDevice;
	}

	public void setUdidListOfDevice(final List<String> udidListOfDevice) {
		this.udidListOfDevice = udidListOfDevice;
	}

	public String getUdid() {
		return udid;
	}

	public void setUdid(final String udid) {
		this.udid = udid;
	}

	public int getParentExecutionId() {
		return parentExecutionId;
	}

	public void setParentExecutionId(final int parentExecutionId) {
		this.parentExecutionId = parentExecutionId;
	}

}
