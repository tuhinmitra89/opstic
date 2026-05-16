package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;

public interface ResultSummaryDAO {
	public List<Batch> getAllDetails(String userName);

	public List<TestCaseDetails> getExecutionList(List<Integer> listOfRunningBatches);
}
