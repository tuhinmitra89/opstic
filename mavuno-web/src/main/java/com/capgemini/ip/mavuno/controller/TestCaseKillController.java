package com.capgemini.ip.mavuno.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * The Class TestCaseKillController.
 */
@Controller
public class TestCaseKillController {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(TestCaseKillController.class);

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The driver instance cache. */
	@Autowired
	private DriverInstanceCache driverInstanceCache;

	/** The driver creator impl. */
	@Autowired
	private DriverCreator driverCreatorImpl;

	/** The batch dao impl. */
	@Autowired
	private BatchDAO batchDaoImpl;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Kill batch by id.
	 *
	 * @param batchId
	 *            the batch id
	 * @param request
	 *            the request
	 * @return the string
	 */
	@RequestMapping(value = "/killBatch/{batchId}")
	public @ResponseBody String killBatchById(@PathVariable(value = "batchId") final String batchId,
		final HttpServletRequest request) {
		try {
			logger.info(request.getRemoteAddr() + " : Kill batch process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			final int batchIdNo = Integer.parseInt(batchId);
			final Batch batch = new Batch();
			batch.setBatchId(batchIdNo);
			updateBatchStatusInDb(batchIdNo, KeyConstants.EXECUTION_KILLING);
			testCaseBO.updateTestCaseStatusForBatch(batchIdNo, KeyConstants.EXECUTION_KILLING);
			final List<Execution> executionList = batchExecutionBO.getExecutionList(batchIdNo);
			killExecution(executionList, batch);
			updateBatchStatusInDb(batchIdNo, KeyConstants.EXECUTION_KILLED);
			testCaseBO.updateTestCaseStatusForBatch(batchIdNo, KeyConstants.EXECUTION_KILLED);
			logger.info(request.getRemoteAddr() + " : Kill batch process completed. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			return "Success";
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
			;
			TestCaseKillController.logger.error(e.getMessage());
		}
		return "Failure";
	}

	/**
	 * Kill test case by name.
	 *
	 * @param testCaseName_batchId
	 *            the test case name_batch id
	 * @param request
	 *            the request
	 * @return the string
	 */
	@RequestMapping(value = "/killTestCase/{testCaseName_batchId}")
	public @ResponseBody String killTestCaseByName(@PathVariable(value = "testCaseName_batchId") final String testCaseName_batchId,
		final HttpServletRequest request) {
		try {
			logger.info(request.getRemoteAddr() + " : Kill testcase process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			final String stringArray[] = testCaseName_batchId.split("_");
			final int batchId = Integer.parseInt(stringArray[1]);
			final List<Execution> executionList = batchExecutionBO.getExecutionList(batchId, stringArray[0]);
			testCaseBO.updateTestCaseStatus(stringArray[0], batchId, KeyConstants.EXECUTION_KILLING,
				KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);

			updateExecutionStatus(executionList, KeyConstants.EXECUTION_KILLING);
			killExecution(executionList);
			updateExecutionStatus(executionList, KeyConstants.EXECUTION_KILLED);
			testCaseBO.updateTestCaseStatus(stringArray[0], batchId, KeyConstants.EXECUTION_KILLED,
				KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
			logger.info(request.getRemoteAddr() + " : Kill testcase process completed. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			return "Success";
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
			TestCaseKillController.logger.error(e.getMessage());
		}
		return "Failure";
	}

	/**
	 * Kill target browser by execution id.
	 *
	 * @param executionId
	 *            the execution id
	 * @param request
	 *            the request
	 * @return the string
	 */
	@RequestMapping(value = "/killTargetBrowser/{executionId}")
	public @ResponseBody String killTargetBrowserByExecutionId(@PathVariable(value = "executionId") final String executionId,
		final HttpServletRequest request) {
		try {
			logger.info(request.getRemoteAddr() + " : Kill browser process started. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			final int executionIdNo = Integer.parseInt(executionId);
			final Execution execution = batchExecutionBO.getExecution(executionIdNo);
			final List<Execution> executionList = new ArrayList<Execution>();
			executionList.add(execution);
			updateExecutionStatus(executionList, KeyConstants.EXECUTION_KILLING);
			killExecution(executionList);
			logger.info(request.getRemoteAddr() + " : Kill browser process completed. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
			return "Success";
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			TestCaseKillController.logger.error(e.getMessage());
		}
		return "Failure";
	}

	/**
	 * Kill execution.
	 *
	 * @param executionList
	 *            the execution list
	 * @param batch
	 *            the batch
	 */
	@Async
	private void killExecution(final List<Execution> executionList, final Batch batch) {
		for (final Execution execution : executionList) {
			execution.setBatchTestDetail(batch);
			mavunoUtilities.killDriver(execution.getExecutionId());
		}
	}

	/**
	 * Kill execution.
	 *
	 * @param executionList
	 *            the execution list
	 */
	@Async
	private void killExecution(final List<Execution> executionList) {
		for (final Execution execution : executionList) {
			mavunoUtilities.killDriver(execution.getExecutionId());
		}
		updateExecutionStatus(executionList, KeyConstants.EXECUTION_KILLED);
	}

	/*
	 * This method updates the status of batch row and its corresponding
	 * execution rows in database.
	 */
	/**
	 * Update batch status in db.
	 *
	 * @param batchId
	 *            the batch id
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	private boolean updateBatchStatusInDb(final int batchId, final String status) {
		final boolean isDriverStatusUpdated = batchExecutionBO.updateBatchStatus(batchId, status);
		return isDriverStatusUpdated;

	}


	/**
	 * Update execution status.
	 *
	 * @param executionList
	 *            the execution list
	 * @param status
	 *            the status
	 * @return true, if successful
	 */
	private boolean updateExecutionStatus(final List<Execution> executionList, final String status) {
		return batchExecutionBO.updateExecutionStatusToKilled(executionList, status);
	}
}
