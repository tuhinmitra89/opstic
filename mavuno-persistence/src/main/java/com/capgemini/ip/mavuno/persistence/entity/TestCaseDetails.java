package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonBackReference;


/**
 * The Class ExecutionDetails.
 */
@Entity
@Table(name = "TESTCASE_DETAILS")
public class TestCaseDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "TESTCASE_DETAILS_ID")
	int testCaseDetailsId;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "BATCH_ID")
	@JsonBackReference
	Batch batch;

	@Column(name = "TESTCASE_NAME")
	String testCaseName;

	@Column(name = "TESTCASE_STATUS")
	String testCaseStatus;

	@Column(name = "START_TIMESTAMP")
	Timestamp startDtm;

	@Column(name = "END_TIMESTAMP")
	Timestamp endDtm;

	@Column(name = "ALM_TESTCASE_ID")
	private long testCaseId;

	@Column(name = "EXCELSHEET_NAME")
	private String excelSheetName;

	@Column(name = "ALM_TESTINSTANCE_ID")
	private long testInstanceId;

	@Column(name = "ALM_TEST_CONFIGURATION_ID")
	private long testConfigurationId;

	@Column(name = "TESTCASE_FOLDER_NAME")
	private String testCaseFolder;

	public String getExcelSheetName() {
		return excelSheetName;
	}

	public void setExcelSheetName(final String excelSheetName) {
		this.excelSheetName = excelSheetName;
	}

	/**
	 * @return the testCaseDetailsId
	 */
	public int getTestCaseDetailsId() {
		return testCaseDetailsId;
	}

	/**
	 * @param testCaseDetailsId
	 *            the testCaseDetailsId to set
	 */
	public void setTestCaseDetailsId(final int testCaseDetailsId) {
		this.testCaseDetailsId = testCaseDetailsId;
	}

	/**
	 * @return the batch
	 */
	public Batch getBatch() {
		return batch;
	}

	/**
	 * @param batch
	 *            the batch to set
	 */
	public void setBatch(final Batch batch) {
		this.batch = batch;
	}

	/**
	 * @return the testCaseName
	 */
	public String getTestCaseName() {
		return testCaseName;
	}

	/**
	 * @param testCaseName
	 *            the testCaseName to set
	 */
	public void setTestCaseName(final String testCaseName) {
		this.testCaseName = testCaseName;
	}

	/**
	 * @return the testCaseStatus
	 */
	public String getTestCaseStatus() {
		return testCaseStatus;
	}

	/**
	 * @param testCaseStatus
	 *            the testCaseStatus to set
	 */
	public void setTestCaseStatus(final String testCaseStatus) {
		this.testCaseStatus = testCaseStatus;
	}

	/**
	 * @return the startDtm
	 */
	public Timestamp getStartDtm() {
		return startDtm;
	}

	/**
	 * @param startDtm
	 *            the startDtm to set
	 */
	public void setStartDtm(final Timestamp startDtm) {
		this.startDtm = startDtm;
	}

	/**
	 * @return the endDtm
	 */
	public Timestamp getEndDtm() {
		return endDtm;
	}

	/**
	 * @param endDtm
	 *            the endDtm to set
	 */
	public void setEndDtm(final Timestamp endDtm) {
		this.endDtm = endDtm;
	}

	/**
	 * @return the testCaseId
	 */
	public long getTestCaseId() {
		return testCaseId;
	}

	/**
	 * @param testCaseId
	 *            the testCaseId to set
	 */
	public void setTestCaseId(final long testCaseId) {
		this.testCaseId = testCaseId;
	}

	public long getTestInstanceId() {
		return testInstanceId;
	}

	public void setTestInstanceId(final long testInstanceId) {
		this.testInstanceId = testInstanceId;
	}

	public long getTestConfigurationId() {
		return testConfigurationId;
	}

	public void setTestConfigurationId(final long testConfigurationId) {
		this.testConfigurationId = testConfigurationId;
	}

	public String getTestCaseFolder() {
		return testCaseFolder;
	}

	public void setTestCaseFolder(final String testCaseFolder) {
		this.testCaseFolder = testCaseFolder;
	}
}
