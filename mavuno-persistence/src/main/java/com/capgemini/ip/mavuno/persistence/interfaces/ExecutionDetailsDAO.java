package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;

/**
 * The Interface ExecutionDetailsDAO.
 */
public interface ExecutionDetailsDAO {

	/**
	 * Insert execution details.
	 *
	 * @param executionDetails
	 *            the execution details
	 */
	public void insertExecutionDetails(ExecutionDetails executionDetails);

	/**
	 * Gets the execution details list.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the execution details list
	 */
	public List<ExecutionDetails> getExecutionDetailsList(int executionId);

	/**
	 * Checks if is execution details present.
	 *
	 * @param executionId
	 *            the execution id
	 * @param stepCount
	 *            the step count
	 * @return true, if is execution details present
	 */
	public boolean isExecutionDetailsPresent(int executionId, int stepCount);

	/**
	 * Gets the latest screen shot.
	 *
	 * @param executionIdList
	 *            the execution id list
	 * @return the latest screen shot
	 */
	public List<ExecutionDetails> getLatestScreenShot(List<String> executionIdList);

	/**
	 * Gets the executed step list.
	 *
	 * @param executionId
	 *            the execution id
	 * @return the executed step list
	 */
	public List<ExecutionDetails> getExecutedStepList(final int executionId);

	/**
	 * Update transition percentage.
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
	public boolean updateTransitionPercentage(final int executionId, final int stepCount, final int transitionDifferencePercentage,
		final int xrayDifferencePercentage, final int domDifferences);

	/**
	 * Gets the execution detail.
	 *
	 * @param executionId
	 *            the execution id
	 * @param stepCount
	 *            the step count
	 * @return the execution detail
	 */
	public ExecutionDetails getExecutionDetail(final int executionId, final int stepCount);

	/**
	 * Get ExecutionDetail bean.
	 *
	 * @param executionDetailsId
	 * @return ExecutionDetails
	 */
	public ExecutionDetails getExecutionDetail(final int executionDetailsId);

	/**
	 * Get ExecutionDetailUIComparison bean.
	 *
	 * @param executionDetailsId
	 * @param stepNo
	 * @return ExecutionDetails
	 */
	public ExecutionDetails getExecutionDetailByExecutionIdAndStepNo(final int executionDetailsId, final int stepNo);

	/**
	 * This method updates updateRunStepId.
	 *
	 * @param executionId
	 * @param runStepId
	 * @return
	 */
	public boolean updateRunStepId(int executionDetailId, String runStepId);

	/**
	 * This method updates updateRunStepId.
	 *
	 * @param executionId
	 * @param runStepId
	 * @return
	 */
	public boolean updateDefectId(int executionDetailId, String defectId);


}
