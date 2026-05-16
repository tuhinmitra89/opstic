package com.capgemini.ip.mavuno.service.bean;

public class TestCaseDTO implements Comparable<TestCaseDTO> {

	private String testCaseName;
	private long testCaseCount;

	public String getTestCaseName() {
		return testCaseName;
	}

	public void setTestCaseName(final String testCaseName) {
		this.testCaseName = testCaseName;
	}

	public long getTestCaseCount() {
		return testCaseCount;
	}

	public void setTestCaseCount(final long testCaseCount) {
		this.testCaseCount = testCaseCount;
	}

	@Override
	public int compareTo(final TestCaseDTO o) {
		final long testCaseCount = o.getTestCaseCount();
		final Long result = testCaseCount - this.testCaseCount;
		return Integer.valueOf(result.intValue());
	}
}
