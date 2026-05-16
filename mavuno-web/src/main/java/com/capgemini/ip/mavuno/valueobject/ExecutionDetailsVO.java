package com.capgemini.ip.mavuno.valueobject;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.DefectFields;


/**
 * The Class ExecutionDetailsVO.
 */
public class ExecutionDetailsVO {

	/** The execution id. */
	private int executionId;

	/** The step number. */
	private int stepNumber;

	/** The step desc. */
	private String stepDesc;

	/** The key word. */
	private String keyWord;

	/** The status. */
	private String status;

	/** The image list. */
	private List<String> imageList;

	/** The os. */
	private String os;

	/** The browser. */
	private String browser;

	private List<DefectFields> defectFieldValues;

	private String defectId;

	private String almSynced;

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
	 * Gets the step number.
	 *
	 * @return the stepNumber
	 */
	public Integer getStepNumber() {
		return this.stepNumber;
	}

	/**
	 * Sets the step number.
	 *
	 * @param stepNumber
	 *            the stepNumber to set
	 */
	public void setStepNumber(final Integer stepNumber) {
		this.stepNumber = stepNumber;
	}

	/**
	 * Gets the step desc.
	 *
	 * @return the stepDesc
	 */
	public String getStepDesc() {
		return this.stepDesc;
	}

	/**
	 * Sets the step desc.
	 *
	 * @param stepDesc
	 *            the stepDesc to set
	 */
	public void setStepDesc(final String stepDesc) {
		this.stepDesc = stepDesc;
	}

	/**
	 * Gets the key word.
	 *
	 * @return the keyWord
	 */
	public String getKeyWord() {
		return this.keyWord;
	}

	/**
	 * Sets the key word.
	 *
	 * @param keyWord
	 *            the keyWord to set
	 */
	public void setKeyWord(final String keyWord) {
		this.keyWord = keyWord;
	}

	/**
	 * Gets the status.
	 *
	 * @return the status
	 */
	public String getStatus() {
		return this.status;
	}

	/**
	 * Sets the status.
	 *
	 * @param status
	 *            the status to set
	 */
	public void setStatus(final String status) {
		this.status = status;
	}

	/**
	 * Gets the image list.
	 *
	 * @return imageList
	 */
	public List<String> getImageList() {
		return imageList;
	}

	/**
	 * Sets the image list.
	 *
	 * @param imageList
	 *            the imageList to set
	 */
	public void setImageList(final List<String> imageList) {
		this.imageList = imageList;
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

	public List<DefectFields> getDefectFieldValues() {
		return defectFieldValues;
	}

	public void setDefectFieldValues(final List<DefectFields> defectFieldValues) {
		this.defectFieldValues = defectFieldValues;
	}

	public String getDefectId() {
		return defectId;
	}

	public void setDefectId(final String defectId) {
		this.defectId = defectId;
	}

	public String getAlmSynced() {
		return almSynced;
	}

	public void setAlmSynced(final String almSynced) {
		this.almSynced = almSynced;
	}

}
