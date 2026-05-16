package com.capgemini.ip.mavuno.recorder.execution.bean;

/**
 * The Class RecordingInformation.
 */
public class RecordingInformation {

	/** The testcase name. */
	private String testcaseName;

	/** The description. */
	private String description;

	/** The tester. */
	private String tester;

	/** The device. */
	private String device;

	/** The form factor. */
	private String formFactor;

	/** The reference browser. */
	private String referenceBrowser;

	/** The reference os. */
	private String referenceOS;

	/** The url. */
	private String url;

	/** The excel file path. */
	private String excelFilePath;

	/**
	 * Instantiates a new recording information.
	 */
	public RecordingInformation() {
		super();
	}

	/**
	 * Instantiates a new recording information.
	 *
	 * @param testcaseName
	 *            the testcase name
	 * @param description
	 *            the description
	 * @param tester
	 *            the tester
	 * @param device
	 *            the device
	 * @param formFactor
	 *            the form factor
	 * @param referenceBrowser
	 *            the reference browser
	 * @param referenceOS
	 *            the reference os
	 * @param url
	 *            the url
	 */
	public RecordingInformation(final String testcaseName, final String description, final String tester, final String device,
		final String formFactor, final String referenceBrowser, final String referenceOS, final String url,
		final String excelFilePath) {
		super();
		this.testcaseName = testcaseName;
		this.description = description;
		this.tester = tester;
		this.device = device;
		this.formFactor = formFactor;
		this.referenceBrowser = referenceBrowser;
		this.referenceOS = referenceOS;
		this.url = url;
		this.excelFilePath = excelFilePath;
	}

	/**
	 * Gets the testcase name.
	 *
	 * @return the testcase name
	 */
	public String getTestcaseName() {
		return testcaseName;
	}

	/**
	 * Sets the testcase name.
	 *
	 * @param testcaseName
	 *            the new testcase name
	 */
	public void setTestcaseName(final String testcaseName) {
		this.testcaseName = testcaseName;
	}

	/**
	 * Gets the description.
	 *
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * Sets the description.
	 *
	 * @param description
	 *            the new description
	 */
	public void setDescription(final String description) {
		this.description = description;
	}

	/**
	 * Gets the tester.
	 *
	 * @return the tester
	 */
	public String getTester() {
		return tester;
	}

	/**
	 * Sets the tester.
	 *
	 * @param tester
	 *            the new tester
	 */
	public void setTester(final String tester) {
		this.tester = tester;
	}

	/**
	 * Gets the device.
	 *
	 * @return the device
	 */
	public String getDevice() {
		return device;
	}

	/**
	 * Sets the device.
	 *
	 * @param device
	 *            the new device
	 */
	public void setDevice(final String device) {
		this.device = device;
	}

	/**
	 * Gets the form factor.
	 *
	 * @return the form factor
	 */
	public String getFormFactor() {
		return formFactor;
	}

	/**
	 * Sets the form factor.
	 *
	 * @param formFactor
	 *            the new form factor
	 */
	public void setFormFactor(final String formFactor) {
		this.formFactor = formFactor;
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
	 * Gets the excel file path.
	 *
	 * @return the excel file path
	 */
	public String getExcelFilePath() {
		return excelFilePath;
	}

	/**
	 * Sets the excel file path.
	 *
	 * @param excelFilePath
	 *            the new excel file path
	 */
	public void setExcelFilePath(final String excelFilePath) {
		this.excelFilePath = excelFilePath;
	}


}
