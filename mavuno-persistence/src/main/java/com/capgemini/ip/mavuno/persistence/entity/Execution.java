package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;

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
import org.hibernate.annotations.Type;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
@Entity
@Table(name = "EXECUTION")
public class Execution {

	/** The execution id. */
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "EXECUTION_ID")
	private int executionId;

	/** The batch. */
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "BATCH_ID")
	@JsonBackReference
	private Batch batch;

	/** The test script name. */
	@Column(name = "TEST_NAM")
	private String testScriptName;

	/** The os. */
	@Column(name = "OS")
	private String os;

	/** The browser. */
	@Column(name = "BROWSER")
	private String browser;

	/** The form factor. */
	@Column(name = "FORM_FACTOR")
	private String formFactor;

	/** The ref exe ind. */
	@Column(name = "REF_EXE_IND")
	@Type(type = "yes_no")
	boolean refExeInd;

	/** The exe status. */
	@Column(name = "EXE_STATUS")
	private String exeStatus;

	/** The start dtm. */
	@Column(name = "START_TIMESTAMP")
	private Timestamp startDtm;

	/** The end dtm. */
	@Column(name = "END_TIMESTAMP")
	private Timestamp endDtm;

	/** The parent execution id. */
	@Column(name = "PARENT_EXECUTION_ID")
	private long parentExecutionId;

	/** The test instance id. */
	@Column(name = "ALM_TESTINSTANCE_ID")
	private long testInstanceId;

	/** The run id. */
	@Column(name = "ALM_RUN_ID")
	private long runId;

	/** The excel sheet name. */
	@Column(name = "EXCELSHEET_NAME")
	private String excelSheetName;

	/** The browser width. */
	@Column(name = "BROWSER_WIDTH")
	private int browserWidth;

	/** The browser sequence. */
	@Column(name = "BROWSER_SEQ")
	private int browserSequence;

	@Column(name = "UDID")
	private String udid;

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
	 * Gets the batch test detail.
	 *
	 * @return the batch test detail
	 */
	public Batch getBatchTestDetail() {
		return batch;
	}

	/**
	 * Sets the batch test detail.
	 *
	 * @param batch
	 *            the new batch test detail
	 */
	public void setBatchTestDetail(final Batch batch) {
		this.batch = batch;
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
	 * Gets the run id.
	 *
	 * @return the runId
	 */
	public long getRunId() {
		return runId;
	}

	/**
	 * Sets the run id.
	 *
	 * @param runId
	 *            the runId to set
	 */
	public void setRunId(final long runId) {
		this.runId = runId;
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

	/**
	 * Gets the browser sequence.
	 *
	 * @return the browser sequence
	 */
	public int getBrowserSequence() {
		return browserSequence;
	}

	/**
	 * Sets the browser sequence.
	 *
	 * @param browserSequence
	 *            the new browser sequence
	 */
	public void setBrowserSequence(final int browserSequence) {
		this.browserSequence = browserSequence;
	}

	public String getUdid() {
		return udid;
	}

	public void setUdid(final String udid) {
		this.udid = udid;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + (browser == null ? 0 : browser.hashCode());
		result = prime * result + browserWidth;
		result = prime * result + (excelSheetName == null ? 0 : excelSheetName.hashCode());
		result = prime * result + (formFactor == null ? 0 : formFactor.hashCode());
		result = prime * result + (os == null ? 0 : os.hashCode());
		result = prime * result + (int) (parentExecutionId ^ parentExecutionId >>> 32);
		result = prime * result + (refExeInd ? 1231 : 1237);
		result = prime * result + (testScriptName == null ? 0 : testScriptName.hashCode());
		return result;
	}

	@Override
	public boolean equals(final Object obj) {
		if (this == obj) {
			return true;
		}
		if (obj == null) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		final Execution other = (Execution) obj;
		if (browser == null) {
			if (other.browser != null) {
				return false;
			}
		} else if (!browser.equals(other.browser)) {
			return false;
		}
		if (browserWidth != other.browserWidth) {
			return false;
		}
		if (excelSheetName == null) {
			if (other.excelSheetName != null) {
				return false;
			}
		} else if (!excelSheetName.equals(other.excelSheetName)) {
			return false;
		}
		if (formFactor == null) {
			if (other.formFactor != null) {
				return false;
			}
		} else if (!formFactor.equals(other.formFactor)) {
			return false;
		}
		if (os == null) {
			if (other.os != null) {
				return false;
			}
		} else if (!os.equals(other.os)) {
			return false;
		}
		if (parentExecutionId != other.parentExecutionId) {
			return false;
		}
		if (refExeInd != other.refExeInd) {
			return false;
		}
		if (testScriptName == null) {
			if (other.testScriptName != null) {
				return false;
			}
		} else if (!testScriptName.equals(other.testScriptName)) {
			return false;
		}
		return true;
	}

}
