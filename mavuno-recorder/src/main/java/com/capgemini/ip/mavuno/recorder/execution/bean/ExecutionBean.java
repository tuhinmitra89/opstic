package com.capgemini.ip.mavuno.recorder.execution.bean;

import java.util.HashMap;
import java.util.List;

/**
 * The Class ExecutionBean.
 *
 * @author marathod
 */
public class ExecutionBean {

	/** The host. */
	private String host;

	/** The test case name. */
	private String testCaseName;

	/** The selected broswer. */
	private String selectedBroswer;

	/** The excel sheet path. */
	private String excelSheetPath;

	/** The url. */
	private String url;

	/** The test suits case list. */
	private List<String> testSuitsCaseList;

	/** The html chunk. */
	private String htmlChunk;

	/** The selected url map values. */
	private String selectedURLMapValues;

	/** The selected url map keys. */
	private String selectedURLMapKeys;

	/** The ui url map. */
	private HashMap<Integer, String> uiUrlMap;

	/** The reference browser. */
	private String referenceBrowser;

	/** The reference browser name. */
	private String referenceBrowserName;

	/** The reference browser version. */
	private int referenceBrowserVersion;

	/** The combined reference browser ver. */
	private String combinedReferenceBrowserVer;

	/** The reference os. */
	private String referenceOS;

	/** The form fatcor. */
	private String formFatcor;

	/** The batch name. */
	private String batchName;

	/** The user name. */
	private String userName;

	/** The upload path. */
	private String uploadPath;

	/** The test case list. */
	private List<String> testCaseList;

	/** The width. */
	private int width; // Browser width for testing

	/** The height. */
	private int height; // Browser height for testing.

	/** The excel_ file_ name. */
	private String excelFileName;

	private String deviceName;


	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(final String deviceName) {
		this.deviceName = deviceName;
	}

	/**
	 * Gets the reference browser version.
	 *
	 * @return the referenceBrowserVersion
	 */
	public int getReferenceBrowserVersion() {
		return this.referenceBrowserVersion;
	}

	/**
	 * Sets the reference browser version.
	 *
	 * @param referenceBrowserVersion
	 *            the referenceBrowserVersion to set
	 */
	public void setReferenceBrowserVersion(final int referenceBrowserVersion) {
		this.referenceBrowserVersion = referenceBrowserVersion;
	}

	/**
	 * Gets the combined reference browser ver.
	 *
	 * @return the combinedReferenceBrowserVer
	 */
	public String getCombinedReferenceBrowserVer() {
		return this.combinedReferenceBrowserVer;
	}

	/**
	 * Sets the combined reference browser ver.
	 *
	 * @param combinedReferenceBrowserVer
	 *            the combinedReferenceBrowserVer to set
	 */
	public void setCombinedReferenceBrowserVer(final String combinedReferenceBrowserVer) {
		this.combinedReferenceBrowserVer = combinedReferenceBrowserVer;
	}

	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public int getWidth() {
		return this.width;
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

	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public int getHeight() {
		return this.height;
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
	 * Gets the user name.
	 *
	 * @return the userName
	 */
	public String getUserName() {
		return this.userName;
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
	 * Gets the upload path.
	 *
	 * @return the uploadPath
	 */
	public String getUploadPath() {
		return this.uploadPath;
	}

	/**
	 * Sets the upload path.
	 *
	 * @param uploadPath
	 *            the uploadPath to set
	 */
	public void setUploadPath(final String uploadPath) {
		this.uploadPath = uploadPath;
	}


	/**
	 * Gets the test case list.
	 *
	 * @return the testCaseList
	 */
	public List<String> getTestCaseList() {
		return this.testCaseList;
	}

	/**
	 * Sets the test case list.
	 *
	 * @param testCaseList
	 *            the testCaseList to set
	 */
	public void setTestCaseList(final List<String> testCaseList) {
		this.testCaseList = testCaseList;
	}

	/**
	 * Gets the batch name.
	 *
	 * @return the batchName
	 */
	public String getBatchName() {
		return this.batchName;
	}

	/**
	 * Sets the batch name.
	 *
	 * @param batchName
	 *            the batchName to set
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * Gets the form fatcor.
	 *
	 * @return the formFatcor
	 */
	public String getFormFatcor() {
		return this.formFatcor;
	}

	/**
	 * Sets the form fatcor.
	 *
	 * @param formFatcor
	 *            the formFatcor to set
	 */
	public void setFormFatcor(final String formFatcor) {
		this.formFatcor = formFatcor;
	}

	/**
	 * Gets the reference browser.
	 *
	 * @return the referenceBrowser
	 */
	public String getReferenceBrowser() {
		return this.referenceBrowser;
	}

	/**
	 * Sets the reference browser.
	 *
	 * @param referenceBrowser
	 *            the referenceBrowser to set
	 */
	public void setReferenceBrowser(final String referenceBrowser) {
		this.referenceBrowser = referenceBrowser;
	}

	/**
	 * Gets the reference browser name.
	 *
	 * @return the referenceBrowserName
	 */
	public String getReferenceBrowserName() {
		return this.referenceBrowserName;
	}

	/**
	 * Sets the reference browser name.
	 *
	 * @param referenceBrowserName
	 *            the referenceBrowserName to set
	 */
	public void setReferenceBrowserName(final String referenceBrowserName) {
		this.referenceBrowserName = referenceBrowserName;
	}

	/**
	 * Gets the reference os.
	 *
	 * @return the referenceOS
	 */
	public String getReferenceOS() {
		return this.referenceOS;
	}

	/**
	 * Sets the reference os.
	 *
	 * @param referenceOS
	 *            the referenceOS to set
	 */
	public void setReferenceOS(final String referenceOS) {
		this.referenceOS = referenceOS;
	}

	/**
	 * Gets the ui url map.
	 *
	 * @return the uiUrlMap
	 */
	public HashMap<Integer, String> getUiUrlMap() {
		return this.uiUrlMap;
	}

	/**
	 * Sets the ui url map.
	 *
	 * @param uiUrlMap
	 *            the uiUrlMap to set
	 */
	public void setUiUrlMap(final HashMap<Integer, String> uiUrlMap) {
		this.uiUrlMap = uiUrlMap;
	}

	/**
	 * Gets the selected url map values.
	 *
	 * @return the selectedURLMapValues
	 */
	public String getSelectedURLMapValues() {
		return this.selectedURLMapValues;
	}

	/**
	 * Sets the selected url map values.
	 *
	 * @param selectedURLMapValues
	 *            the selectedURLMapValues to set
	 */
	public void setSelectedURLMapValues(final String selectedURLMapValues) {
		this.selectedURLMapValues = selectedURLMapValues;
	}

	/**
	 * Gets the selected url map keys.
	 *
	 * @return the selectedURLMapKeys
	 */
	public String getSelectedURLMapKeys() {
		return this.selectedURLMapKeys;
	}

	/**
	 * Sets the selected url map keys.
	 *
	 * @param selectedURLMapKeys
	 *            the selectedURLMapKeys to set
	 */
	public void setSelectedURLMapKeys(final String selectedURLMapKeys) {
		this.selectedURLMapKeys = selectedURLMapKeys;
	}

	/**
	 * Gets the html chunk.
	 *
	 * @return the htmlChunk
	 */
	public String getHtmlChunk() {
		return this.htmlChunk;
	}

	/**
	 * Sets the html chunk.
	 *
	 * @param htmlChunk
	 *            the htmlChunk to set
	 */
	public void setHtmlChunk(final String htmlChunk) {
		this.htmlChunk = htmlChunk;
	}

	/**
	 * Gets the test suits case list.
	 *
	 * @return the testSuitsCaseList
	 */
	public List<String> getTestSuitsCaseList() {
		return this.testSuitsCaseList;
	}

	/**
	 * Sets the test suits case list.
	 *
	 * @param testSuitsCaseList
	 *            the testSuitsCaseList to set
	 */
	public void setTestSuitsCaseList(final List<String> testSuitsCaseList) {
		this.testSuitsCaseList = testSuitsCaseList;
	}

	/**
	 * Gets the excel sheet path.
	 *
	 * @return the excelSheetPath
	 */
	public String getExcelSheetPath() {
		return this.excelSheetPath;
	}

	/**
	 * Sets the excel sheet path.
	 *
	 * @param excelSheetPath
	 *            the excelSheetPath to set
	 */
	public void setExcelSheetPath(final String excelSheetPath) {
		this.excelSheetPath = excelSheetPath;
	}

	/**
	 * Gets the host.
	 *
	 * @return the host
	 */
	public String getHost() {
		return this.host;
	}

	/**
	 * Sets the host.
	 *
	 * @param host
	 *            the host to set
	 */
	public void setHost(final String host) {
		this.host = host;
	}

	/**
	 * Gets the test case name.
	 *
	 * @return the testCaseNames
	 */
	public String getTestCaseName() {
		return this.testCaseName;
	}

	/**
	 * Sets the test case name.
	 *
	 * @param testCaseName
	 *            the new test case name
	 */
	public void setTestCaseName(final String testCaseName) {
		this.testCaseName = testCaseName;
	}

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
	 * Gets the url.
	 *
	 * @return the url
	 */
	public String getUrl() {
		return this.url;
	}

	/**
	 * Sets the url.
	 *
	 * @param url
	 *            the url to set
	 */
	public void setUrl(final String url) {
		this.url = url;
	}

	/**
	 * @return the excelFileName
	 */
	public String getExcelFileName() {
		return excelFileName;
	}

	/**
	 * @param excelFileName
	 *            the excelFileName to set
	 */
	public void setExcelFileName(final String excelFileName) {
		this.excelFileName = excelFileName;
	}


}
