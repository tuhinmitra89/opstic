package com.capgemini.ip.mavuno.service.execution.impl;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;

public interface ResultSummaryService {

	public List<Batch> getAllDetails(String userName);

	public List<TestCaseDetails> getExecutionList(List<Integer> listOfRunningBatches);
}
