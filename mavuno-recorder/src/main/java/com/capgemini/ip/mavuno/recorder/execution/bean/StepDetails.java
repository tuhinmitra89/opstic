package com.capgemini.ip.mavuno.recorder.execution.bean;

/**
 * The Class StepDetails.
 */
public class StepDetails {

	/** The keyword. */
	private String keyword;

	/** The id. */
	private String id;

	/** The name. */
	private String name;

	/** The xpath. */
	private String xpath;

	/** The data. */
	private String data;

	/** The wait time. */
	private String waitTime;

	/** The step description. */
	private String stepDescription;

	/** The is screenshot required. */
	private boolean isUIRequired;

	/** The is ui required. */
	private boolean isScreenshotRequired;

	/** The is failure check. */
	private boolean isFailureCheck;

	/** The comments. */
	private String comments;

	/** The object key. */
	private String objectKey;


	/**
	 * Instantiates a new step details.
	 *
	 * @param keyword
	 *            the keyword
	 * @param id
	 *            the id
	 * @param name
	 *            the name
	 * @param xpath
	 *            the xpath
	 * @param data
	 *            the data
	 * @param waitTime
	 *            the wait time
	 * @param stepDescription
	 *            the step description
	 * @param isUIRequired
	 *            the is ui required
	 * @param isScreenshotRequired
	 *            the is screenshot required
	 * @param isFailureCheck
	 *            the is failure check
	 * @param comments
	 *            the comments
	 */
	public StepDetails(final String keyword, final String id, final String name, final String xpath, final String data,
		final String waitTime, final String stepDescription, final boolean isUIRequired, final boolean isScreenshotRequired,
		final boolean isFailureCheck, final String objectKey, final String comments) {
		super();
		this.keyword = keyword;
		this.id = id;
		this.name = name;
		this.xpath = xpath;
		this.data = data;
		this.waitTime = waitTime;
		this.stepDescription = stepDescription;
		this.isUIRequired = isUIRequired;
		this.isScreenshotRequired = isScreenshotRequired;
		this.isFailureCheck = isFailureCheck;
		this.comments = comments;
		this.objectKey = objectKey;
	}

	/**
	 * Instantiates a new step details.
	 */
	public StepDetails() {
		super();
	}

	/**
	 * Gets the keyword.
	 *
	 * @return the keyword
	 */
	public String getKeyword() {
		return keyword;
	}

	/**
	 * Sets the keyword.
	 *
	 * @param keyword
	 *            the new keyword
	 */
	public void setKeyword(final String keyword) {
		this.keyword = keyword;
	}

	/**
	 * Gets the id.
	 *
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * Sets the id.
	 *
	 * @param id
	 *            the new id
	 */
	public void setId(final String id) {
		this.id = id;
	}

	/**
	 * Gets the name.
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the name.
	 *
	 * @param name
	 *            the new name
	 */
	public void setName(final String name) {
		this.name = name;
	}

	/**
	 * Gets the xpath.
	 *
	 * @return the xpath
	 */
	public String getXpath() {
		return xpath;
	}

	/**
	 * Sets the xpath.
	 *
	 * @param xpath
	 *            the new xpath
	 */
	public void setXpath(final String xpath) {
		this.xpath = xpath;
	}

	/**
	 * Gets the data.
	 *
	 * @return the data
	 */
	public String getData() {
		return data;
	}

	/**
	 * Sets the data.
	 *
	 * @param data
	 *            the new data
	 */
	public void setData(final String data) {
		this.data = data;
	}

	/**
	 * Gets the wait time.
	 *
	 * @return the wait time
	 */
	public String getWaitTime() {
		return waitTime;
	}

	/**
	 * Sets the wait time.
	 *
	 * @param waitTime
	 *            the new wait time
	 */
	public void setWaitTime(final String waitTime) {
		this.waitTime = waitTime;
	}

	/**
	 * Gets the step description.
	 *
	 * @return the step description
	 */
	public String getStepDescription() {
		return stepDescription;
	}

	/**
	 * Sets the step description.
	 *
	 * @param stepDescription
	 *            the new step description
	 */
	public void setStepDescription(final String stepDescription) {
		this.stepDescription = stepDescription;
	}

	/**
	 * Checks if is UI required.
	 *
	 * @return true, if is UI required
	 */
	public boolean isUIRequired() {
		return isUIRequired;
	}

	/**
	 * Sets the UI required.
	 *
	 * @param isUIRequired
	 *            the new UI required
	 */
	public void setUIRequired(final boolean isUIRequired) {
		this.isUIRequired = isUIRequired;
	}

	/**
	 * Checks if is screenshot required.
	 *
	 * @return true, if is screenshot required
	 */
	public boolean isScreenshotRequired() {
		return isScreenshotRequired;
	}

	/**
	 * Sets the screenshot required.
	 *
	 * @param isScreenshotRequired
	 *            the new screenshot required
	 */
	public void setScreenshotRequired(final boolean isScreenshotRequired) {
		this.isScreenshotRequired = isScreenshotRequired;
	}

	/**
	 * Checks if is failure check.
	 *
	 * @return true, if is failure check
	 */
	public boolean isFailureCheck() {
		return isFailureCheck;
	}

	/**
	 * Sets the failure check.
	 *
	 * @param isFailureCheck
	 *            the new failure check
	 */
	public void setFailureCheck(final boolean isFailureCheck) {
		this.isFailureCheck = isFailureCheck;
	}

	/**
	 * Gets the comments.
	 *
	 * @return the comments
	 */
	public String getComments() {
		return comments;
	}

	/**
	 * Sets the comments.
	 *
	 * @param comments
	 *            the new comments
	 */
	public void setComments(final String comments) {
		this.comments = comments;
	}

	@Override
	public String toString() {
		return "StepDetails [keyword=" + keyword + ", id=" + id + ", name=" + name + ", xpath=" + xpath + ", data=" + data
			+ ", waitTime=" + waitTime + ", stepDescription=" + stepDescription + ", isUIRequired=" + isUIRequired
			+ ", isScreenshotRequired=" + isScreenshotRequired + ", isFailureCheck=" + isFailureCheck + ", comments=" + comments
			+ "]";
	}

	public String getObjectKey() {
		return objectKey;
	}

	public void setObjectKey(final String objectKey) {
		this.objectKey = objectKey;
	}


}
