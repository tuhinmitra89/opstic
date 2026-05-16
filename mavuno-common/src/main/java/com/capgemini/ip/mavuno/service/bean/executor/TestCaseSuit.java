package com.capgemini.ip.mavuno.service.bean.executor;

/**
 * <p>
 * <b> The Class TestCaseSuit </b>
 * </p>
 */
public class TestCaseSuit {

    /** The test case name. */
    private String testCaseName;

    /** The reference browser. */
    private String referenceBrowser;

    /** The reference os. */
    private String referenceOS;

    /** The form factor. */
    private String formFactor;

    /**
     * Gets the test case name.
     *
     * @return the testCaseName
     */
    public String getTestCaseName() {
        return testCaseName;
    }

    /**
     * Sets the test case name.
     *
     * @param testCaseName
     *            the testCaseName to set
     */
    public void setTestCaseName(final String testCaseName) {
        this.testCaseName = testCaseName;
    }

    /**
     * Gets the reference browser.
     *
     * @return the referenceBrowser
     */
    public String getReferenceBrowser() {
        return referenceBrowser;
    }

    /**
     * Sets the reference browser.
     *
     * @param referenceBrowser
     *            the referenceBrowser to set
     */
    public void setReferenceBrowser(final String referenceBrowser) {
        this.referenceBrowser = referenceBrowser;
    }

    /**
     * Gets the reference os.
     *
     * @return the referenceOS
     */
    public String getReferenceOS() {
        return referenceOS;
    }

    /**
     * Sets the reference os.
     *
     * @param referenceOS
     *            the referenceOS to set
     */
    public void setReferenceOS(final String referenceOS) {
        this.referenceOS = referenceOS;
    }

    /**
     * Gets the form factor.
     *
     * @return the formFactor
     */
    public String getFormFactor() {
        return formFactor;
    }

    /**
     * Sets the form factor.
     *
     * @param formFactor
     *            the formFactor to set
     */
    public void setFormFactor(final String formFactor) {
        this.formFactor = formFactor;
    }

}
