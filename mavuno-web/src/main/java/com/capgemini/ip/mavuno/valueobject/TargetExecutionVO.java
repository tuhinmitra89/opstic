package com.capgemini.ip.mavuno.valueobject;

import java.sql.Timestamp;


/**
 * The Class TargetExecutionVO.
 */
public class TargetExecutionVO {

    /** The execution id. */
    private int executionId;

    /** The batch id. */
    private int batchId;

    /** The test script name. */
    private String testScriptName;

    /** The os name. */
    private String osName;

    /** The browser name. */
    private String browserName;

    /** The form factor. */
    private String formFactor;

    /** The exe status. */
    private String exeStatus;

    /** The strt date. */
    private Timestamp strtDate;

    /** The end date. */
    private Timestamp endDate;

    /** The screenshot str. */
    private String screenshotStr;

    private String setStepNumDet;

    /**
     * @return the setStepNumDet
     */
    public String getSetStepNumDet() {
        return setStepNumDet;
    }

    /**
     * @param setStepNumDet
     *            the setStepNumDet to set
     */
    public void setSetStepNumDet(String setStepNumDet) {
        this.setStepNumDet = setStepNumDet;
    }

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
     * Gets the batch id.
     * 
     * @return the batch id
     */
    public int getBatchId() {
        return batchId;
    }

    /**
     * Sets the batch id.
     * 
     * @param batchId
     *            the new batch id
     */
    public void setBatchId(final int batchId) {
        this.batchId = batchId;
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
     * Gets the os name.
     * 
     * @return the os name
     */
    public String getOsName() {
        return osName;
    }

    /**
     * Sets the os name.
     * 
     * @param osName
     *            the new os name
     */
    public void setOsName(final String osName) {
        this.osName = osName;
    }

    /**
     * Gets the browser name.
     * 
     * @return the browser name
     */
    public String getBrowserName() {
        return browserName;
    }

    /**
     * Sets the browser name.
     * 
     * @param browserName
     *            the new browser name
     */
    public void setBrowserName(final String browserName) {
        this.browserName = browserName;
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
     * Gets the strt date.
     * 
     * @return the strt date
     */
    public Timestamp getStrtDate() {
        return strtDate;
    }

    /**
     * Sets the strt date.
     * 
     * @param strtDate
     *            the new strt date
     */
    public void setStrtDate(final Timestamp strtDate) {
        this.strtDate = strtDate;
    }

    /**
     * Gets the end date.
     * 
     * @return the end date
     */
    public Timestamp getEndDate() {
        return endDate;
    }

    /**
     * Sets the end date.
     * 
     * @param endDate
     *            the new end date
     */
    public void setEndDate(final Timestamp endDate) {
        this.endDate = endDate;
    }

    /**
     * Gets the screenshot str.
     * 
     * @return the screenshot str
     */
    public String getScreenshotStr() {
        return screenshotStr;
    }

    /**
     * Sets the screenshot str.
     * 
     * @param screenshotStr
     *            the new screenshot str
     */
    public void setScreenshotStr(final String screenshotStr) {
        this.screenshotStr = screenshotStr;
    }
}
