package com.capgemini.ip.mavuno.alm.vo;

/**
 * The Class ALMEntityVO.
 *
 * @author marathod
 */
public class ALMEntityVO {

	/** The test instance id. */
	private String testInstanceId;

	/** The run id. */
	private String runId;

	/** The test set id. */
	private String testSetId;

	/** The defect id. */
	private String defectId;

	/** The defect link id. */
	private String defectLinkId;

	private String testConfigId;

	/**
	 * Gets the defect link id.
	 *
	 * @return the defectLinkId
	 */
	public String getDefectLinkId() {
		return defectLinkId;
	}

	/**
	 * Sets the defect link id.
	 *
	 * @param defectLinkId
	 *            the defectLinkId to set
	 */
	public void setDefectLinkId(final String defectLinkId) {
		this.defectLinkId = defectLinkId;
	}

	/**
	 * Gets the defect id.
	 *
	 * @return the defectId
	 */
	public String getDefectId() {
		return defectId;
	}

	/**
	 * Sets the defect id.
	 *
	 * @param defectId
	 *            the defectId to set
	 */
	public void setDefectId(final String defectId) {
		this.defectId = defectId;
	}

	/**
	 * Gets the test set id.
	 *
	 * @return the testSetId
	 */
	public String getTestSetId() {
		return testSetId;
	}

	/**
	 * Sets the test set id.
	 *
	 * @param testSetId
	 *            the testSetId to set
	 */
	public void setTestSetId(final String testSetId) {
		this.testSetId = testSetId;
	}

	/**
	 * Gets the test instance id.
	 *
	 * @return the testInstanceId
	 */
	public String getTestInstanceId() {
		return testInstanceId;
	}

	/**
	 * Sets the test instance id.
	 *
	 * @param testInstanceId
	 *            the testInstanceId to set
	 */
	public void setTestInstanceId(final String testInstanceId) {
		this.testInstanceId = testInstanceId;
	}

	/**
	 * Gets the run id.
	 *
	 * @return the runId
	 */
	public String getRunId() {
		return runId;
	}

	/**
	 * Sets the run id.
	 *
	 * @param runId
	 *            the runId to set
	 */
	public void setRunId(final String runId) {
		this.runId = runId;
	}

	public String getTestConfigId() {
		return testConfigId;
	}

	public void setTestConfigId(final String testConfigId) {
		this.testConfigId = testConfigId;
	}


}
