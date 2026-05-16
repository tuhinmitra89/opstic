package com.capgemini.ip.mavuno.service.bean.executor;

/**
 * The Class UITestCaseSuit.
 */
public class UITestCaseSuit {

    /** The id. */
    private int id;

    /** The test description. */
    private String testDescription;

    /** The url. */
    private String url;

    /** The wait time. */
    private String waitTime;

    /**
     * Gets the test description.
     *
     * @return the testDescription
     */
    public String getTestDescription() {
        return testDescription;
    }

    /**
     * Sets the test description.
     *
     * @param testDescription
     *            the testDescription to set
     */
    public void setTestDescription(final String testDescription) {
        this.testDescription = testDescription;
    }

    /**
     * Gets the url.
     *
     * @return the url
     */
    public String getUrl() {
        return url;
    }

    /**
     * Sets the url.
     *
     * @param url
     *            the url to set
     */
    public void setUrl(final String url) {
        this.url = url;
    }

    /**
     * Gets the wait time.
     *
     * @return the waitTime
     */
    public String getWaitTime() {
        return waitTime;
    }

    /**
     * Sets the wait time.
     *
     * @param waitTime
     *            the waitTime to set
     */
    public void setWaitTime(final String waitTime) {
        this.waitTime = waitTime;
    }


    /**
     * Gets the id.
     *
     * @return the id
     */
    public int getId() {
        return id;
    }

    /**
     * Sets the id.
     *
     * @param id
     *            the id to set
     */
    public void setId(final int id) {
        this.id = id;
    }

}
