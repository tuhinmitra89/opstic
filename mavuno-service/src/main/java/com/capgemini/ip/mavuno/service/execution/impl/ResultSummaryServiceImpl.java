package com.capgemini.ip.mavuno.service.execution.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.persistence.interfaces.ResultSummaryDAO;

@Service("resultSummaryServiceImpl")
public class ResultSummaryServiceImpl implements ResultSummaryService {

	@Autowired
	ResultSummaryDAO resultSummaryDAO;

	@Override
	public List<Batch> getAllDetails(final String userName) {
		return resultSummaryDAO.getAllDetails(userName);
	}

	@Override
	public List<TestCaseDetails> getExecutionList(final List<Integer> listOfRunningBatches) {
		return resultSummaryDAO.getExecutionList(listOfRunningBatches);
	}

}
