package com.capgemini.ip.mavuno.service.bean;

public class ExecutionResultVO {
	private String osName;
	private String browserName;
	private String executionStatus;
	private String testCaseName;

	public String getOsName() {
		return osName;
	}

	public void setOsName(final String osName) {
		this.osName = osName;
	}

	public String getBrowserName() {
		return browserName;
	}

	public void setBrowserName(final String browserName) {
		this.browserName = browserName;
	}

	public String getExecutionStatus() {
		return executionStatus;
	}

	public void setExecutionStatus(final String executionStatus) {
		this.executionStatus = executionStatus;
	}

	public String getTestCaseName() {
		return testCaseName;
	}

	public void setTestCaseName(final String testCaseName) {
		this.testCaseName = testCaseName;
	}


}
