package com.capgemini.ip.mavuno.service.bean;

import java.util.List;

public class BatchResultVO {

	String batchName;
	String userName;
	String executeionDate;
	String status;

	List<ExecutionResultVO> executionList;
	List<TestCaseResultVO> testCaseList;

	public String getBatchName() {
		return batchName;
	}

	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(final String userName) {
		this.userName = userName;
	}

	public String getExecuteionDate() {
		return executeionDate;
	}

	public void setExecuteionDate(final String executeionDate) {
		this.executeionDate = executeionDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(final String status) {
		this.status = status;
	}

	public List<ExecutionResultVO> getExecutionList() {
		return executionList;
	}

	public void setExecutionList(final List<ExecutionResultVO> executionList) {
		this.executionList = executionList;
	}

	public List<TestCaseResultVO> getTestCaseList() {
		return testCaseList;
	}

	public void setTestCaseList(final List<TestCaseResultVO> testCaseList) {
		this.testCaseList = testCaseList;
	}
}