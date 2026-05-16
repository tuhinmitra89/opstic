package com.capgemini.ip.mavuno.valueobject;


public class ResultSummaryVO {

	private String testCasesRunning;
	private String totalBatchesRunning;
	private String overallcompletionPercentage;
	private String successRate;

	public String getTestCasesRunning() {
		return testCasesRunning;
	}

	public void setTestCasesRunning(final String testCasesRunning) {
		this.testCasesRunning = testCasesRunning;
	}

	public String getTotalBatchesRunning() {
		return totalBatchesRunning;
	}

	public void setTotalBatchesRunning(final String totalBatchesRunning) {
		this.totalBatchesRunning = totalBatchesRunning;
	}

	public String getOverallcompletionPercentage() {
		return overallcompletionPercentage;
	}

	public void setOverallcompletionPercentage(final String overallcompletionPercentage) {
		this.overallcompletionPercentage = overallcompletionPercentage;
	}

	public String getSuccessRate() {
		return successRate;
	}

	public void setSuccessRate(final String successRate) {
		this.successRate = successRate;
	}

	/*
	 * private String userName; private String totalBatches; private String
	 * totalBatchesCompleted; private String totalBatchesCompletedWithException;
	 * private String totalBatchesWithException; private String
	 * totalBatchesWithReferenceRunning; private String
	 * totalBatchesWithTargetRunning;
	 * 
	 * private String testCasesFailed;
	 * 
	 * List<String> runningTestCaseNames; List<String> toRunTestCaseNames;
	 */
}
