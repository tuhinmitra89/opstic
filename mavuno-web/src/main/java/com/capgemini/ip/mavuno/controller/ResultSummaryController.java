package com.capgemini.ip.mavuno.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.impl.ResultSummaryService;
import com.capgemini.ip.mavuno.valueobject.ResultSummaryVO;

@Controller
public class ResultSummaryController {

	private final Logger logger = Logger.getLogger(ResultSummaryController.class);

	@Autowired
	ResultSummaryService resultSummaryService;

	@RequestMapping(value = "/getResultSummaryVO", method = RequestMethod.GET)
	public @ResponseBody ResultSummaryVO getResultSummaryVO(final HttpServletRequest request) {
		ResultSummaryVO resultSummaryVO = new ResultSummaryVO();
		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final List<Batch> batchList = resultSummaryService.getAllDetails(userName);
			resultSummaryVO = setStatictics(batchList, resultSummaryVO);
		} catch (final Exception e) {

			logger.error(e.getMessage());
		}
		return resultSummaryVO;
	}

	private ResultSummaryVO setStatictics(final List<Batch> batchList, final ResultSummaryVO resultSummaryVO) {
		try {
			long totalBatchesRunning = 0;
			final List<Integer> listOfRunningBatches = new ArrayList<Integer>();

			long testCasesRunning = 0;
			long testCasesFinished = 0;
			long testCasesFinishedSuccessfully = 0;
			long successRate = 0;

			if (batchList != null) {
				for (final Batch batch : batchList) {
					if (batch.getBatchStatus().equals(KeyConstants.EXECUTION_RUNNING)
						|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_STARTED)
						|| batch.getBatchStatus().equals(KeyConstants.EXECUTION_INITIALIZED)) {
						totalBatchesRunning++;
					}
					if (batch.getBatchStatus().equals(KeyConstants.EXECUTION_STARTED)) {
						listOfRunningBatches.add(batch.getBatchId());
					}
				}

				final List<TestCaseDetails> executionList = resultSummaryService.getExecutionList(listOfRunningBatches);
				for (final TestCaseDetails testCaseDetails : executionList) {
					if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED)) {
						testCasesFinishedSuccessfully++;
						testCasesFinished++;
					} else if (testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_COMPLETED_EXCEPTION)
						|| testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_KILLED)
						|| testCaseDetails.getTestCaseStatus().equals(KeyConstants.EXECUTION_EXCEPTION)) {
						testCasesFinished++;
					}
				}

				testCasesRunning = executionList.size();
				if (testCasesFinished > 0) {
					successRate = testCasesFinishedSuccessfully * 100;
					successRate = successRate / testCasesFinished;
				} else {
					successRate = 0;
				}

				resultSummaryVO.setTotalBatchesRunning(String.valueOf(totalBatchesRunning));
				resultSummaryVO.setTestCasesRunning(String.valueOf(testCasesRunning));
				resultSummaryVO.setOverallcompletionPercentage(String.valueOf(testCasesFinished));
				resultSummaryVO.setSuccessRate(String.valueOf((int) successRate));
			}
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return resultSummaryVO;
	}
}
