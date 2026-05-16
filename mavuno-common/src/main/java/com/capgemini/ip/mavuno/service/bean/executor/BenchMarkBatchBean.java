package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.List;

/**
 * The Class BenchMarkBatchBean.
 */
public class BenchMarkBatchBean {

	/** The user name. */
	private String userName;

	/** The host. */
	private String host;

	/** The batch name. */
	private String batchName;

	/** The batch status. */
	private String batchStatus;

	/** The start time. */
	private String startTime;

	/** The end time. */
	private String endTime;

	/** The parent user name. */
	private String parentUserName;

	/** The parent host. */
	private String parentHost;

	/** The parent batch name. */
	private String parentBatchName;

	/** The parent batch status. */
	private String parentBatchStatus;

	/** The parent start time. */
	private String parentStartTime;

	/** The parent end time. */
	private String parentEndTime;

	/** The test case name list. */
	private List<String> testCaseNameList;

	/** The bench mark test case bean list. */
	private List<BenchMarkTestCaseBean> benchMarkTestCaseBeanList;

	/** The is parent needed. */
	private String isParentNeeded;

	/**
	 * Gets the host.
	 *
	 * @return the host
	 */
	public String getHost() {
		return host;
	}

	/**
	 * Sets the host.
	 *
	 * @param host
	 *            the new host
	 */
	public void setHost(final String host) {
		this.host = host;
	}

	/**
	 * Gets the batch name.
	 *
	 * @return the batch name
	 */
	public String getBatchName() {
		return batchName;
	}

	/**
	 * Sets the batch name.
	 *
	 * @param batchName
	 *            the new batch name
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * Gets the user name.
	 *
	 * @return the user name
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * Sets the user name.
	 *
	 * @param userName
	 *            the new user name
	 */
	public void setUserName(final String userName) {
		this.userName = userName;
	}

	/**
	 * Gets the batch status.
	 *
	 * @return the batch status
	 */
	public String getBatchStatus() {
		return batchStatus;
	}

	/**
	 * Sets the batch status.
	 *
	 * @param batchStatus
	 *            the new batch status
	 */
	public void setBatchStatus(final String batchStatus) {
		this.batchStatus = batchStatus;
	}

	/**
	 * Gets the start time.
	 *
	 * @return the start time
	 */
	public String getStartTime() {
		return startTime;
	}

	/**
	 * Sets the start time.
	 *
	 * @param startTime
	 *            the new start time
	 */
	public void setStartTime(final String startTime) {
		this.startTime = startTime;
	}

	/**
	 * Gets the end time.
	 *
	 * @return the end time
	 */
	public String getEndTime() {
		return endTime;
	}

	/**
	 * Sets the end time.
	 *
	 * @param endTime
	 *            the new end time
	 */
	public void setEndTime(final String endTime) {
		this.endTime = endTime;
	}

	/**
	 * Gets the parent user name.
	 *
	 * @return the parent user name
	 */
	public String getParentUserName() {
		return parentUserName;
	}

	/**
	 * Sets the parent user name.
	 *
	 * @param parentUserName
	 *            the new parent user name
	 */
	public void setParentUserName(final String parentUserName) {
		this.parentUserName = parentUserName;
	}

	/**
	 * Gets the parent host.
	 *
	 * @return the parent host
	 */
	public String getParentHost() {
		return parentHost;
	}

	/**
	 * Sets the parent host.
	 *
	 * @param parentHost
	 *            the new parent host
	 */
	public void setParentHost(final String parentHost) {
		this.parentHost = parentHost;
	}

	/**
	 * Gets the parent batch name.
	 *
	 * @return the parent batch name
	 */
	public String getParentBatchName() {
		return parentBatchName;
	}

	/**
	 * Sets the parent batch name.
	 *
	 * @param parentBatchName
	 *            the new parent batch name
	 */
	public void setParentBatchName(final String parentBatchName) {
		this.parentBatchName = parentBatchName;
	}

	/**
	 * Gets the parent batch status.
	 *
	 * @return the parent batch status
	 */
	public String getParentBatchStatus() {
		return parentBatchStatus;
	}

	/**
	 * Sets the parent batch status.
	 *
	 * @param parentBatchStatus
	 *            the new parent batch status
	 */
	public void setParentBatchStatus(final String parentBatchStatus) {
		this.parentBatchStatus = parentBatchStatus;
	}

	/**
	 * Gets the parent start time.
	 *
	 * @return the parent start time
	 */
	public String getParentStartTime() {
		return parentStartTime;
	}

	/**
	 * Sets the parent start time.
	 *
	 * @param parentStartTime
	 *            the new parent start time
	 */
	public void setParentStartTime(final String parentStartTime) {
		this.parentStartTime = parentStartTime;
	}

	/**
	 * Gets the parent end time.
	 *
	 * @return the parent end time
	 */
	public String getParentEndTime() {
		return parentEndTime;
	}

	/**
	 * Sets the parent end time.
	 *
	 * @param parentEndTime
	 *            the new parent end time
	 */
	public void setParentEndTime(final String parentEndTime) {
		this.parentEndTime = parentEndTime;
	}

	/**
	 * Gets the bench mark test case bean list.
	 *
	 * @return the bench mark test case bean list
	 */
	public List<BenchMarkTestCaseBean> getBenchMarkTestCaseBeanList() {
		return benchMarkTestCaseBeanList;
	}

	/**
	 * Sets the bench mark test case bean list.
	 *
	 * @param benchMarkTestCaseBeanList
	 *            the new bench mark test case bean list
	 */
	public void setBenchMarkTestCaseBeanList(final List<BenchMarkTestCaseBean> benchMarkTestCaseBeanList) {
		this.benchMarkTestCaseBeanList = benchMarkTestCaseBeanList;
	}

	/**
	 * Gets the test case name list.
	 *
	 * @return the test case name list
	 */
	public List<String> getTestCaseNameList() {
		return testCaseNameList;
	}

	/**
	 * Sets the test case name list.
	 *
	 * @param testCaseNameList
	 *            the new test case name list
	 */
	public void setTestCaseNameList(final List<String> testCaseNameList) {
		this.testCaseNameList = testCaseNameList;
	}

	/**
	 * Gets the checks if is parent needed.
	 *
	 * @return the checks if is parent needed
	 */
	public String getIsParentNeeded() {
		return isParentNeeded;
	}

	/**
	 * Sets the checks if is parent needed.
	 *
	 * @param isParentNeeded
	 *            the new checks if is parent needed
	 */
	public void setIsParentNeeded(final String isParentNeeded) {
		this.isParentNeeded = isParentNeeded;
	}
}
