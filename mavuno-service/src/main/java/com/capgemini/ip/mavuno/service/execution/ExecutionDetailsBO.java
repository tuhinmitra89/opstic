package com.capgemini.ip.mavuno.service.execution;

import java.io.File;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.ExecutionDetailsDAO;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;


/**
 * The Class ExecutionDetailsBO.
 */
@Service("executionDetailsBO")
public class ExecutionDetailsBO {

	/** The execution details dao. */
	@Autowired
	private ExecutionDetailsDAO executionDetailsDAO;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/**
	 * Insert execution details.
	 *
	 * @param eventContext
	 *            the event context
	 * @param stepDescription
	 *            the step description
	 * @param executionId
	 *            the execution id
	 * @param screenShotPath
	 *            the screen shot path
	 * @param totalSteps
	 *            the total steps
	 */
	public void insertExecutionDetails(final EventContext eventContext, final String stepDescription, final int executionId,
		final String screenShotPath, final int totalSteps) {
		final ExecutionDetails executionDetails = new ExecutionDetails();
		executionDetails.setStepCount(eventContext.getStep());
		executionDetails.setStepDescription(stepDescription);
		executionDetails.setStepMessage(eventContext.getResultMap().get(eventContext.getStep()).getMessage());
		executionDetails.setStepStatus(eventContext.getResultMap().get(eventContext.getStep()).getStatus());
		executionDetails.setEnvironmentalError(eventContext.getResultMap().get(eventContext.getStep()).getEnvironmentalError());
		executionDetails.setKeyWord(eventContext.getKeyWord());
		final File file = new File(screenShotPath);
		if (eventContext.getKeyWord().equals(EventEnum.scroll.name())) {
			final String[] scrollPath = screenShotPath.split(",");
			final File scrollFile = new File(scrollPath[0]);
			if (eventContext.isScreenshotRequired() && scrollFile.isFile()) {
				executionDetails.setScreenShotPath(screenShotPath);
			} else {
				executionDetails.setScreenShotPath("Not Available");
			}
		} else {
			if ((eventContext.isScreenshotRequired() || eventContext.getResultMap().get(eventContext.getStep()).getStatus()
				.equals("Fail"))
				&& file.isFile()) {
				executionDetails.setScreenShotPath(screenShotPath);
			} else {
				executionDetails.setScreenShotPath("Not Available");
			}
		}
		// To insert the total number of steps
		executionDetails.setTotalSteps(totalSteps);
		final Execution execution = batchExecutionBO.getExecution(executionId);
		executionDetails.setExecution(execution);
		executionDetailsDAO.insertExecutionDetails(executionDetails);
	}

	/**
	 * Insert individual execution details.
	 *
	 * @param stepCount
	 *            the step count
	 * @param stepMessage
	 *            the step message
	 * @param stepStatus
	 *            the step status
	 * @param keyword
	 *            the keyword
	 * @param stepDescription
	 *            the step description
	 * @param executionId
	 *            the execution id
	 * @param screenShotPath
	 *            the screen shot path
	 * @param totalSteps
	 *            the total steps
	 */
	public void insertIndividualExecutionDetails(final int stepCount, final String stepMessage, final String stepStatus,
		final String keyword, final String stepDescription, final int executionId, final String screenShotPath,
		final int totalSteps, final String environmentalError) {
		final ExecutionDetails executionDetails = new ExecutionDetails();
		executionDetails.setStepCount(stepCount);
		executionDetails.setStepDescription(stepDescription);
		executionDetails.setStepMessage(stepMessage);
		executionDetails.setStepStatus(stepStatus);
		executionDetails.setKeyWord(keyword);
		executionDetails.setScreenShotPath(screenShotPath);
		if (environmentalError != null) {
			executionDetails.setEnvironmentalError(KeyConstants.NO_ENVIRONMENTAL_ERROR);
		} else {
			executionDetails.setEnvironmentalError(environmentalError);
		}

		// To insert the total number of steps
		executionDetails.setTotalSteps(totalSteps);

		final Execution execution = batchExecutionBO.getExecution(executionId);
		executionDetails.setExecution(execution);
		executionDetailsDAO.insertExecutionDetails(executionDetails);
	}

	/**
	 * Gets the execution details list.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the execution details list
	 */
	public List<ExecutionDetails> getExecutionDetailsList(final int executionId) {
		return executionDetailsDAO.getExecutionDetailsList(executionId);
	}

	/**
	 * Checks if is execution details present.
	 *
	 * @param executionId
	 *            the execution id
	 * @param stepCount
	 *            the step count
	 * @return true, if is execution details present
	 */
	public boolean isExecutionDetailsPresent(final int executionId, final int stepCount) {
		return executionDetailsDAO.isExecutionDetailsPresent(executionId, stepCount);
	}

	/**
	 * Get latest screenshot from database.
	 *
	 * @param executionIdList
	 *            the execution id list
	 * @return the latest screenshot
	 */
	public List<ExecutionDetails> getLatestScreenshot(final List<String> executionIdList) {
		final List<ExecutionDetails> executionScrList = executionDetailsDAO.getLatestScreenShot(executionIdList);
		return executionScrList;
	}

	/**
	 * Retrieve execution detail list for given execution id.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the executed step list
	 */
	public List<ExecutionDetails> getExecutedStepList(final int executionId) {
		final List<ExecutionDetails> executionDetailsList = executionDetailsDAO.getExecutedStepList(executionId);
		return executionDetailsList;
	}

	/**
	 * Update diff percentage.
	 *
	 * @param executionId
	 *            the execution id
	 * @param stepCount
	 *            the step count
	 * @param transitionDifferencePercentage
	 *            the transition difference percentage
	 * @param xrayDifferencePercentage
	 *            the xray difference percentage
	 * @param domDifferences
	 *            the dom differences
	 * @return true, if successful
	 */
	public boolean updateDiffPercentage(final int executionId, final int stepCount, final int transitionDifferencePercentage,
		final int xrayDifferencePercentage, final int domDifferences) {
		executionDetailsDAO.updateTransitionPercentage(executionId, stepCount, transitionDifferencePercentage,
			xrayDifferencePercentage, domDifferences);
		return true;
	}

	/**
	 * Gets the execution detail.
	 *
	 * @param executionId
	 *            the execution id
	 * @param stepCount
	 *            the step count
	 * @return the execution detail
	 */
	public int[] getExecutionDetail(final int executionId, final int stepCount) {
		int[] percentages = new int[3];
		final ExecutionDetails executionDetails = executionDetailsDAO.getExecutionDetail(executionId, stepCount);
		if (executionDetails != null) {
			percentages = new int[] { executionDetails.getTransitionDifferencePercentage(),
				executionDetails.getXrayDifferencePercentage(), executionDetails.getDomDifferences() };
		} else {
			percentages = new int[] { 0, 0, 0 };
		}
		return percentages;
	}

	public ExecutionDetails getExecutionDetail(final int executionDetailId) {
		final ExecutionDetails executionDetail = executionDetailsDAO.getExecutionDetail(executionDetailId);
		return executionDetail;
	}

	public ExecutionDetails getExecutionDetailByExecutionIdAndStepNo(final int executionId, final int stepNo) {
		final ExecutionDetails executionDetail = executionDetailsDAO.getExecutionDetailByExecutionIdAndStepNo(executionId, stepNo);
		return executionDetail;
	}

	public boolean updateRunStepId(final int executionDetailId, final String runStepId) {
		return executionDetailsDAO.updateRunStepId(executionDetailId, runStepId);
	}

	public boolean updateDefectId(final int executionDetailId, final String runStepId) {
		return executionDetailsDAO.updateDefectId(executionDetailId, runStepId);
	}

}
