package com.capgemini.ip.mavuno.service.bean.executor;

import java.sql.Timestamp;
import java.util.List;


public class BenchmarkExecutionBean {

	private int executionId;
	private String testScriptName;
	private String os;
	private String browser;
	private String formFactor;
	boolean refExeInd;
	private String exeStatus;
	private Timestamp startDtm;
	private Timestamp endDtm;
	private long parentExecutionId;
	private long testInstanceId;
	private String excelSheetName;
	private int browserWidth;

	private List<BenchMarkExecutionDetailBean> benchMarkExeDetailList;

	private BenchmarkExecutionBean benchmarkParentExecutionBean;

	/**
	 * Gets the execution id.
	 *
	 * @return the execution id
	 */
	public int getExecutionId() {
		return executionId;
	}

	/**
	 * Sets the execution id.
	 *
	 * @param executionId
	 *            the new execution id
	 */
	public void setExecutionId(final int executionId) {
		this.executionId = executionId;
	}

	/**
	 * Gets the test script name.
	 *
	 * @return the test script name
	 */
	public String getTestScriptName() {
		return testScriptName;
	}

	/**
	 * Sets the test script name.
	 *
	 * @param testScriptName
	 *            the new test script name
	 */
	public void setTestScriptName(final String testScriptName) {
		this.testScriptName = testScriptName;
	}

	/**
	 * Gets the os.
	 *
	 * @return the os
	 */
	public String getOs() {
		return os;
	}

	/**
	 * Sets the os.
	 *
	 * @param os
	 *            the new os
	 */
	public void setOs(final String os) {
		this.os = os;
	}

	/**
	 * Gets the browser.
	 *
	 * @return the browser
	 */
	public String getBrowser() {
		return browser;
	}

	/**
	 * Sets the browser.
	 *
	 * @param browser
	 *            the new browser
	 */
	public void setBrowser(final String browser) {
		this.browser = browser;
	}

	/**
	 * Gets the form factor.
	 *
	 * @return the form factor
	 */
	public String getFormFactor() {
		return formFactor;
	}

	/**
	 * Sets the form factor.
	 *
	 * @param formFactor
	 *            the new form factor
	 */
	public void setFormFactor(final String formFactor) {
		this.formFactor = formFactor;
	}

	/**
	 * Checks if is ref exe ind.
	 *
	 * @return true, if is ref exe ind
	 */
	public boolean isRefExeInd() {
		return refExeInd;
	}

	/**
	 * Sets the ref exe ind.
	 *
	 * @param refExeInd
	 *            the new ref exe ind
	 */
	public void setRefExeInd(final boolean refExeInd) {
		this.refExeInd = refExeInd;
	}

	/**
	 * Gets the exe status.
	 *
	 * @return the exe status
	 */
	public String getExeStatus() {
		return exeStatus;
	}

	/**
	 * Sets the exe status.
	 *
	 * @param exeStatus
	 *            the new exe status
	 */
	public void setExeStatus(final String exeStatus) {
		this.exeStatus = exeStatus;
	}

	/**
	 * Gets the start dtm.
	 *
	 * @return the start dtm
	 */
	public Timestamp getStartDtm() {
		return startDtm;
	}

	/**
	 * Sets the start dtm.
	 *
	 * @param startDtm
	 *            the new start dtm
	 */
	public void setStartDtm(final Timestamp startDtm) {
		this.startDtm = startDtm;
	}

	/**
	 * Gets the end dtm.
	 *
	 * @return the end dtm
	 */
	public Timestamp getEndDtm() {
		return endDtm;
	}

	/**
	 * Sets the end dtm.
	 *
	 * @param endDtm
	 *            the new end dtm
	 */
	public void setEndDtm(final Timestamp endDtm) {
		this.endDtm = endDtm;
	}

	/**
	 * Gets the parent execution id.
	 *
	 * @return the parentExecutionId
	 */
	public long getParentExecutionId() {
		return parentExecutionId;
	}

	/**
	 * Sets the parent execution id.
	 *
	 * @param parentExecutionId
	 *            the parentExecutionId to set
	 */
	public void setParentExecutionId(final long parentExecutionId) {
		this.parentExecutionId = parentExecutionId;
	}

	/**
	 * Gets the test instance id.
	 *
	 * @return the testInstanceId
	 */
	public long getTestInstanceId() {
		return testInstanceId;
	}

	/**
	 * Sets the test instance id.
	 *
	 * @param testInstanceId
	 *            the testInstanceId to set
	 */
	public void setTestInstanceId(final long testInstanceId) {
		this.testInstanceId = testInstanceId;
	}


	/**
	 * Gets the excel sheet name.
	 *
	 * @return the excel sheet name
	 */
	public String getExcelSheetName() {
		return excelSheetName;
	}

	/**
	 * Sets the excel sheet name.
	 *
	 * @param excelSheetName
	 *            the new excel sheet name
	 */
	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append("Execution [executionId=");
		builder.append(executionId);
		builder.append(", ");
		if (exeStatus != null) {
			builder.append("exeStatus=");
			builder.append(exeStatus);
		}
		builder.append("]");
		return builder.toString();
	}

	/**
	 * Gets the browser width.
	 *
	 * @return the browser width
	 */
	public int getBrowserWidth() {
		return browserWidth;
	}

	/**
	 * Sets the browser width.
	 *
	 * @param browserWidth
	 *            the new browser width
	 */
	public void setBrowserWidth(final int browserWidth) {
		this.browserWidth = browserWidth;
	}


	public List<BenchMarkExecutionDetailBean> getBenchMarkExeDetailList() {
		return benchMarkExeDetailList;
	}

	public void setBenchMarkExeDetailList(final List<BenchMarkExecutionDetailBean> benchMarkExeDetailList) {
		this.benchMarkExeDetailList = benchMarkExeDetailList;
	}

	public BenchmarkExecutionBean getBenchmarkParentExecutionBean() {
		return benchmarkParentExecutionBean;
	}

	public void setBenchmarkParentExecutionBean(final BenchmarkExecutionBean benchmarkParentExecutionBean) {
		this.benchmarkParentExecutionBean = benchmarkParentExecutionBean;
	}


}
