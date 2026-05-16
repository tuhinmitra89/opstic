package com.capgemini.ip.mavuno.valueobject;

import java.util.List;


/**
 * The Class BatchVO.
 */
public class BatchVO {


	/** The batch name. */
	private String batchName;

	/** The batch type. */
	private String batchType;

	/** The batch status. */
	private String batchStatus;

	/** The batch start. */
	private String batchStart;

	/** The batch end. */
	private String batchEnd;

	/** The is reference required. */
	private String referenceRequired;

	/** The test case list. */
	private List<TestCaseVO> testCaseList;

	private boolean hasParentBenchBatch;

	/**
	 * Gets the test case list.
	 *
	 * @return the testCaseList
	 */
	public List<TestCaseVO> getTestCaseList() {
		return testCaseList;
	}

	/**
	 * Sets the test case list.
	 *
	 * @param testCaseList
	 *            the testCaseList to set
	 */
	public void setTestCaseList(final List<TestCaseVO> testCaseList) {
		this.testCaseList = testCaseList;
	}

	/**
	 * Gets the batch name.
	 *
	 * @return the batchName
	 */
	public String getBatchName() {
		return batchName;
	}

	/**
	 * Sets the batch name.
	 *
	 * @param batchName
	 *            the batchName to set
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * Gets the batch type.
	 *
	 * @return the batchType
	 */
	public String getBatchType() {
		return batchType;
	}

	/**
	 * Sets the batch type.
	 *
	 * @param batchType
	 *            the batchType to set
	 */
	public void setBatchType(final String batchType) {
		this.batchType = batchType;
	}

	/**
	 * Gets the batch status.
	 *
	 * @return the batchStatus
	 */
	public String getBatchStatus() {
		return batchStatus;
	}

	/**
	 * Sets the batch status.
	 *
	 * @param batchStatus
	 *            the batchStatus to set
	 */
	public void setBatchStatus(final String batchStatus) {
		this.batchStatus = batchStatus;
	}

	/**
	 * Gets the batch start.
	 *
	 * @return the batchStart
	 */
	public String getBatchStart() {
		return batchStart;
	}

	/**
	 * Sets the batch start.
	 *
	 * @param batchStart
	 *            the batchStart to set
	 */
	public void setBatchStart(final String batchStart) {
		this.batchStart = batchStart;
	}

	/**
	 * Gets the batch end.
	 *
	 * @return the batchEnd
	 */
	public String getBatchEnd() {
		return batchEnd;
	}

	/**
	 * Sets the batch end.
	 *
	 * @param batchEnd
	 *            the batchEnd to set
	 */
	public void setBatchEnd(final String batchEnd) {
		this.batchEnd = batchEnd;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		final StringBuilder builder = new StringBuilder();
		builder.append("BatchVO [");
		if (batchName != null) {
			builder.append("batchName=");
			builder.append(batchName);
			builder.append(", ");
		}
		if (batchType != null) {
			builder.append("batchType=");
			builder.append(batchType);
			builder.append(", ");
		}
		if (batchStatus != null) {
			builder.append("batchStatus=");
			builder.append(batchStatus);
			builder.append(", ");
		}
		if (batchStart != null) {
			builder.append("batchStart=");
			builder.append(batchStart);
			builder.append(", ");
		}
		if (batchEnd != null) {
			builder.append("batchEnd=");
			builder.append(batchEnd);
			builder.append(", ");
		}
		if (testCaseList != null) {
			builder.append("testCaseList=");
			builder.append(testCaseList);
		}
		builder.append("]");
		return builder.toString();
	}

	/**
	 * Gets the reference required.
	 *
	 * @return the reference required
	 */
	public String getReferenceRequired() {
		return referenceRequired;
	}

	/**
	 * Sets the reference required.
	 *
	 * @param referenceRequired
	 *            the new reference required
	 */
	public void setReferenceRequired(final String referenceRequired) {
		this.referenceRequired = referenceRequired;
	}

	public boolean isHasParentBenchBatch() {
		return hasParentBenchBatch;
	}

	public void setHasParentBenchBatch(final boolean hasParentBenchBatch) {
		this.hasParentBenchBatch = hasParentBenchBatch;
	}


}
