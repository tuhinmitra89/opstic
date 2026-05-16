package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

import org.openqa.selenium.Dimension;

import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;

/**
 * The Class SingleThreadExecutionBean.
 */
public class SingleThreadExecutionBean {

	/** The browser. */
	private String browser;

	/** The os. */
	private String os;

	/** The test name. */
	private String testName;

	/** The host. */
	private String host;

	/** The width. */
	private int width;

	/** The height. */
	private int height;

	/** The url. */
	private String url;

	/** The dimension. */
	private Dimension dimension;

	/** The version. */
	private String version;

	/** The user name. */
	private String userName;

	/** The upload path. */
	private String uploadPath;

	/** The batch id. */
	private int batchId;

	/** The test script id. */
	private int testScriptId;

	/** The batch name. */
	private String batchName;

	/** The test script type. */
	private String testScriptType;

	/** The form factor. */
	private String formFactor;

	/** The ui test description. */
	private String uiTestDescription;

	/** The wait time. */
	private String waitTime;

	/** The ui steps count. */
	private int uiStepsCount;

	/** The execution id. */
	private int executionId;

	/** The Test Instance Id. */
	private long testInstanceId;

	/** Run Id. */
	private long runId;

	/** The ref browser. */
	private String refBrowser;

	/** The ref version. */
	private int refVersion;

	/** The ref os. */
	private String refOs;

	/** The excel sheet name. */
	private String excelSheetName;

	/** The target device. */
	private String targetDevice;

	/** The ref device. */
	private String refDevice;

	private String benchMark;

	private List<DeviceConfigForm> deviceList;

	private String benchMarkReferenceName;

	private boolean hasBenchMarkReference;

	private int parentExecutionId;

	public List<DeviceConfigForm> getDeviceList() {
		return deviceList;
	}

	public void setDeviceList(final List<DeviceConfigForm> deviceList) {
		this.deviceList = deviceList;
	}

	/**
	 * @return the testInstanceId
	 */
	public long getTestInstanceId() {
		return testInstanceId;
	}

	/**
	 * @param testInstanceId
	 *            the testInstanceId to set
	 */
	public void setTestInstanceId(final long testInstanceId) {
		this.testInstanceId = testInstanceId;
	}

	/**
	 * @return the runId
	 */
	public long getRunId() {
		return runId;
	}

	/**
	 * @param runId
	 *            the runId to set
	 */
	public void setRunId(final long runId) {
		this.runId = runId;
	}

	/**
	 * Gets the form factor.
	 *
	 * @return the formFactor
	 */
	public String getFormFactor() {
		return formFactor;
	}

	/**
	 * Sets the form factor.
	 *
	 * @param formFactor
	 *            the formFactor to set
	 */
	public void setFormFactor(final String formFactor) {
		this.formFactor = formFactor;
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

	/**
	 * Gets the browser.
	 *
	 * @return the browser
	 */
	public String getBrowser() {
		return browser;
	}

	/**
	 * Sets the browser.
	 *
	 * @param browser
	 *            the new browser
	 */
	public void setBrowser(final String browser) {
		this.browser = browser;
	}

	/**
	 * Gets the os.
	 *
	 * @return the os
	 */
	public String getOs() {
		return os;
	}

	/**
	 * Sets the os.
	 *
	 * @param os
	 *            the new os
	 */
	public void setOs(final String os) {
		this.os = os;
	}

	/**
	 * Gets the test name.
	 *
	 * @return the test name
	 */
	public String getTestName() {
		return testName;
	}

	/**
	 * Sets the test name.
	 *
	 * @param testName
	 *            the new test name
	 */
	public void setTestName(final String testName) {
		this.testName = testName;
	}

	/**
	 * Gets the host.
	 *
	 * @return the host
	 */
	public String getHost() {
		return host;
	}

	/**
	 * Sets the host.
	 *
	 * @param host
	 *            the new host
	 */
	public void setHost(final String host) {
		this.host = host;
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
	 *            the new width
	 */
	public void setWidth(final int width) {
		this.width = width;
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
	 *            the new height
	 */
	public void setHeight(final int height) {
		this.height = height;
	}

	/**
	 * Gets the url.
	 *
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}

	/**
	 * Sets the url.
	 *
	 * @param url
	 *            the new url
	 */
	public void setUrl(final String url) {
		this.url = url;
	}

	/**
	 * Gets the dimension.
	 *
	 * @return the dimension
	 */
	public Dimension getDimension() {
		return dimension;
	}

	/**
	 * Sets the dimension.
	 *
	 * @param dimension
	 *            the new dimension
	 */
	public void setDimension(final Dimension dimension) {
		this.dimension = dimension;
	}

	/**
	 * Gets the version.
	 *
	 * @return the version
	 */
	public String getVersion() {
		return version;
	}

	/**
	 * Sets the version.
	 *
	 * @param version
	 *            the new version
	 */
	public void setVersion(final String version) {
		this.version = version;
	}

	/**
	 * Gets the user name.
	 *
	 * @return the user name
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * Sets the user name.
	 *
	 * @param userName
	 *            the new user name
	 */
	public void setUserName(final String userName) {
		this.userName = userName;
	}

	/**
	 * Gets the upload path.
	 *
	 * @return the upload path
	 */
	public String getUploadPath() {
		return uploadPath;
	}

	/**
	 * Sets the upload path.
	 *
	 * @param uploadPath
	 *            the new upload path
	 */
	public void setUploadPath(final String uploadPath) {
		this.uploadPath = uploadPath;
	}

	/**
	 * @return the batchId
	 */
	public int getBatchId() {
		return batchId;
	}

	/**
	 * @param batchId
	 *            the batchId to set
	 */
	public void setBatchId(final int batchId) {
		this.batchId = batchId;
	}

	/**
	 * @return the batchName
	 */
	public String getBatchName() {
		return batchName;
	}

	/**
	 * @param batchName
	 *            the batchName to set
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * @return the testScriptType
	 */
	public String getTestScriptType() {
		return testScriptType;
	}

	/**
	 * @param testScriptType
	 *            the testScriptType to set
	 */
	public void setTestScriptType(final String testScriptType) {
		this.testScriptType = testScriptType;
	}

	/**
	 * @return the testScriptId
	 */
	public int getTestScriptId() {
		return testScriptId;
	}

	/**
	 * @param testScriptId
	 *            the testScriptId to set
	 */
	public void setTestScriptId(final int testScriptId) {
		this.testScriptId = testScriptId;
	}

	/**
	 * Gets the ui test description.
	 *
	 * @return the uiTestDescription
	 */
	public String getUiTestDescription() {
		return uiTestDescription;
	}

	/**
	 * Sets the ui test description.
	 *
	 * @param uiTestDescription
	 *            the uiTestDescription to set
	 */
	public void setUiTestDescription(final String uiTestDescription) {
		this.uiTestDescription = uiTestDescription;
	}

	/**
	 * Gets the wait time.
	 *
	 * @return the waitTime
	 */
	public String getWaitTime() {
		return waitTime;
	}

	/**
	 * Sets the wait time.
	 *
	 * @param waitTime
	 *            the waitTime to set
	 */
	public void setWaitTime(final String waitTime) {
		this.waitTime = waitTime;
	}

	/**
	 * Gets the ui steps count.
	 *
	 * @return the ui steps count
	 */
	public int getUiStepsCount() {
		return uiStepsCount;
	}

	/**
	 * Sets the ui steps count.
	 *
	 * @param uiStepsCount
	 *            the new ui steps count
	 */
	public void setUiStepsCount(final int uiStepsCount) {
		this.uiStepsCount = uiStepsCount;
	}

	/**
	 * Gets the ref browser.
	 *
	 * @return the ref browser
	 */
	public String getRefBrowser() {
		return refBrowser;
	}

	/**
	 * Sets the ref browser.
	 *
	 * @param refBrowser
	 *            the new ref browser
	 */
	public void setRefBrowser(final String refBrowser) {
		this.refBrowser = refBrowser;
	}

	/**
	 * Gets the ref version.
	 *
	 * @return the ref version
	 */
	public int getRefVersion() {
		return refVersion;
	}

	/**
	 * Sets the ref version.
	 *
	 * @param refVersion
	 *            the new ref version
	 */
	public void setRefVersion(final int refVersion) {
		this.refVersion = refVersion;
	}

	/**
	 * Gets the ref os.
	 *
	 * @return the ref os
	 */
	public String getRefOs() {
		return refOs;
	}

	/**
	 * Sets the ref os.
	 *
	 * @param refOs
	 *            the new ref os
	 */
	public void setRefOs(final String refOs) {
		this.refOs = refOs;
	}

	/**
	 * Gets the excel sheet name.
	 *
	 * @return the excel sheet name
	 */
	public String getExcelSheetName() {
		return excelSheetName;
	}

	/**
	 * Sets the excel sheet name.
	 *
	 * @param excelSheetName
	 *            the new excel sheet name
	 */
	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	/**
	 * Gets the target device.
	 *
	 * @return the target device
	 */
	public String getTargetDevice() {
		return targetDevice;
	}

	/**
	 * Sets the target device.
	 *
	 * @param targetDevice
	 *            the new target device
	 */
	public void setTargetDevice(final String targetDevice) {
		this.targetDevice = targetDevice;
	}

	/**
	 * Gets the ref device.
	 *
	 * @return the ref device
	 */
	public String getRefDevice() {
		return refDevice;
	}

	/**
	 * Sets the ref device.
	 *
	 * @param refDevice
	 *            the new ref device
	 */
	public void setRefDevice(final String refDevice) {
		this.refDevice = refDevice;
	}

	public String getBenchMarkReferenceName() {
		return benchMarkReferenceName;
	}

	public void setBenchMarkReferenceName(final String benchMarkReferenceName) {
		this.benchMarkReferenceName = benchMarkReferenceName;
	}

	public boolean isHasBenchMarkReference() {
		return hasBenchMarkReference;
	}

	public void setHasBenchMarkReference(final boolean hasBenchMarkReference) {
		this.hasBenchMarkReference = hasBenchMarkReference;
	}

	public String getBenchMark() {
		return benchMark;
	}

	public void setBenchMark(final String benchMark) {
		this.benchMark = benchMark;
	}

	public int getParentExecutionId() {
		return parentExecutionId;
	}

	public void setParentExecutionId(final int parentExecutionId) {
		this.parentExecutionId = parentExecutionId;
	}
}
