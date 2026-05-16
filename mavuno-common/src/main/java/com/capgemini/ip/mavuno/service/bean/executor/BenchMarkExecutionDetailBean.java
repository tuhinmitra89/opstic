package com.capgemini.ip.mavuno.service.bean.executor;


public class BenchMarkExecutionDetailBean {

	private int executionDetailsId;
	private int stepCount;
	private String keyWord;
	private String stepDescription;
	private String stepStatus;
	private String stepMessage;
	private String screenShotPath;
	private int totalSteps;
	private int transitionDifferencePercentage;
	private int xrayDifferencePercentage;
	private int domDifferences;
	private String environmentalError;

	private BenchMarkExecutionDetailBean benchMarkExecutionDetailBeanForParent;

	/**
	 * Gets the execution details id.
	 *
	 * @return the execution details id
	 */
	public int getExecutionDetailsId() {
		return executionDetailsId;
	}

	/**
	 * Sets the execution details id.
	 *
	 * @param executionDetailsId
	 *            the new execution details id
	 */
	public void setExecutionDetailsId(final int executionDetailsId) {
		this.executionDetailsId = executionDetailsId;
	}


	/**
	 * Gets the step count.
	 *
	 * @return the step count
	 */
	public int getStepCount() {
		return stepCount;
	}

	/**
	 * Sets the step count.
	 *
	 * @param stepCount
	 *            the new step count
	 */
	public void setStepCount(final int stepCount) {
		this.stepCount = stepCount;
	}

	/**
	 * Gets the key word.
	 *
	 * @return the key word
	 */
	public String getKeyWord() {
		return keyWord;
	}

	/**
	 * Sets the key word.
	 *
	 * @param keyWord
	 *            the new key word
	 */
	public void setKeyWord(final String keyWord) {
		this.keyWord = keyWord;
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
	 * Gets the step status.
	 *
	 * @return the step status
	 */
	public String getStepStatus() {
		return stepStatus;
	}

	/**
	 * Sets the step status.
	 *
	 * @param stepStatus
	 *            the new step status
	 */
	public void setStepStatus(final String stepStatus) {
		this.stepStatus = stepStatus;
	}

	/**
	 * Gets the step message.
	 *
	 * @return the step message
	 */
	public String getStepMessage() {
		return stepMessage;
	}

	/**
	 * Sets the step message.
	 *
	 * @param stepMessage
	 *            the new step message
	 */
	public void setStepMessage(final String stepMessage) {
		this.stepMessage = stepMessage;
	}

	/**
	 * Gets the screen shot path.
	 *
	 * @return the screen shot path
	 */
	public String getScreenShotPath() {
		return screenShotPath;
	}

	/**
	 * Sets the screen shot path.
	 *
	 * @param screenShotPath
	 *            the new screen shot path
	 */
	public void setScreenShotPath(final String screenShotPath) {
		this.screenShotPath = screenShotPath;
	}

	/**
	 * Gets the total steps.
	 *
	 * @return the totalSteps
	 */
	public int getTotalSteps() {
		return totalSteps;
	}

	/**
	 * Sets the total steps.
	 *
	 * @param totalSteps
	 *            the totalSteps to set
	 */
	public void setTotalSteps(final int totalSteps) {
		this.totalSteps = totalSteps;
	}

	/**
	 * Gets the transition difference percentage.
	 *
	 * @return the transition difference percentage
	 */
	public int getTransitionDifferencePercentage() {
		return transitionDifferencePercentage;
	}

	/**
	 * Sets the transition difference percentage.
	 *
	 * @param transitionDifferencePercentage
	 *            the new transition difference percentage
	 */
	public void setTransitionDifferencePercentage(final int transitionDifferencePercentage) {
		this.transitionDifferencePercentage = transitionDifferencePercentage;
	}

	/**
	 * Gets the xray difference percentage.
	 *
	 * @return the xray difference percentage
	 */
	public int getXrayDifferencePercentage() {
		return xrayDifferencePercentage;
	}

	/**
	 * Sets the xray difference percentage.
	 *
	 * @param xrayDifferencePercentage
	 *            the new xray difference percentage
	 */
	public void setXrayDifferencePercentage(final int xrayDifferencePercentage) {
		this.xrayDifferencePercentage = xrayDifferencePercentage;
	}

	public int getDomDifferences() {
		return domDifferences;
	}

	public void setDomDifferences(final int domDifferences) {
		this.domDifferences = domDifferences;
	}

	public String getEnvironmentalError() {
		return environmentalError;
	}

	public void setEnvironmentalError(final String environmentalError) {
		this.environmentalError = environmentalError;
	}

	public BenchMarkExecutionDetailBean getBenchMarkExecutionDetailBeanForParent() {
		return benchMarkExecutionDetailBeanForParent;
	}

	public void setBenchMarkExecutionDetailBeanForParent(final BenchMarkExecutionDetailBean benchMarkExecutionDetailBeanForParent) {
		this.benchMarkExecutionDetailBeanForParent = benchMarkExecutionDetailBeanForParent;
	}


}
