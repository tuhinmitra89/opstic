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

import org.codehaus.jackson.annotate.JsonBackReference;


/**
 * The Class ExecutionDetails.
 */
@Entity
@Table(name = "EXECUTION_DETAILS")
public class ExecutionDetails {

	/** The execution details id. */
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "EXECUTION_DETAILS_ID")
	private int executionDetailsId;

	/** The execution. */
	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "EXECUTION_ID")
	@JsonBackReference
	private Execution execution;

	/** The step count. */
	@Column(name = "STEP_COUNT")
	private int stepCount;

	/** The key word. */
	@Column(name = "KEYWORD")
	private String keyWord;

	/** The step description. */
	@Column(name = "STEP_DESCRIPTION")
	private String stepDescription;

	/** The step status. */
	@Column(name = "STEP_STATUS")
	private String stepStatus;

	/** The step message. */
	@Column(name = "STEP_MESSAGE")
	private String stepMessage;

	/** The screen shot path. */
	@Column(name = "SCREEN_SHOT_PATH")
	private String screenShotPath;

	/** The total steps. */
	@Column(name = "TOTAL_STEP")
	private int totalSteps;

	/** The transition difference percentage. */
	@Column(name = "TRAN_PER")
	private int transitionDifferencePercentage;

	/** The xray difference percentage. */
	@Column(name = "XRAY_PER")
	private int xrayDifferencePercentage;

	/** The dom differences. */
	@Column(name = "DOM_DIF")
	private int domDifferences;

	@Column(name = "ENVIRONMENT_ERROR")
	private String environmentalError;

	@Column(name = "RUNSTEP_ID")
	private long runStepId;

	@Column(name = "DEFECT_ID")
	private long defectId;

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
	 * Gets the execution.
	 *
	 * @return the execution
	 */
	public Execution getExecution() {
		return execution;
	}

	/**
	 * Sets the execution.
	 *
	 * @param execution
	 *            the new execution
	 */
	public void setExecution(final Execution execution) {
		this.execution = execution;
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

	public long getRunStepId() {
		return runStepId;
	}

	public void setRunStepId(final long runStepId) {
		this.runStepId = runStepId;
	}

	public long getDefectId() {
		return defectId;
	}

	public void setDefectId(final long defectId) {
		this.defectId = defectId;
	}
}
