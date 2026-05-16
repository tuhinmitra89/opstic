package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

public class BenchMarkTestCaseBean {

	private String testCaseName;
	private List<BenchmarkExecutionBean> benchmarkExecutionBeans;

	public List<BenchmarkExecutionBean> getBenchmarkExecutionBeans() {
		return benchmarkExecutionBeans;
	}

	public void setBenchmarkExecutionBeans(final List<BenchmarkExecutionBean> benchmarkExecutionBeans) {
		this.benchmarkExecutionBeans = benchmarkExecutionBeans;
	}

	public String getTestCaseName() {
		return testCaseName;
	}

	public void setTestCaseName(final String testCaseName) {
		this.testCaseName = testCaseName;
	}
}
