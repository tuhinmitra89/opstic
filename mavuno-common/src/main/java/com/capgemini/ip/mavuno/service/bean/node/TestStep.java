package com.capgemini.ip.mavuno.service.bean.node;

/**
 * The Class TestStep.
 */
public class TestStep {

    /** The key word. */
    private String keyWord;

    /** The search data. */
    private String searchData;

    /** The id. */
    private String id;

    /** The name. */
    private String name;

    /** The path. */
    private String path;

    /** The wait time. */
    private int waitTime;

    /** The is ui test. */
    private boolean isUITest;

    /** The step descr. */
    private String stepDescr;

    /** The test script id. */
    private int testScriptId;

    /** The excel ui test. */
    private String excelUITest;

    /** The is screenshot required. */
    private boolean isScreenshotRequired;

    /** The is scr required. */
    private String scrRequired;

    /** The is failure check. */
    private boolean isFailureCheck;

    /** The failure check. */
    private String failureCheck;

    /**
     * Parameterize constructor for TestStep.
     *
     * @param keyWord
     *            the key word
     * @param id
     *            the id
     * @param name
     *            the name
     * @param path
     *            the path
     * @param searchData
     *            the search data
     * @param i
     *            the i
     * @param waitTime
     *            the wait time
     * @param stepDescr
     *            the step descr
     * @param excelUITest
     *            the excel ui test
     * @param testScriptId
     *            the test script id
     * @param scrRequired
     *            the scr required
     * @param failureCheck
     *            the failure check
     */
    public TestStep(final String keyWord, final String id, final String name, final String path, final String searchData,
        final int i, final String waitTime, final String stepDescr, final String excelUITest, final int testScriptId,
        final String scrRequired, final String failureCheck) {
        this(keyWord, id, name, path, searchData, i, waitTime, stepDescr, failureCheck);
        isUITest = excelUITest.equalsIgnoreCase("Y") ? true : false;
        isScreenshotRequired = scrRequired.equalsIgnoreCase("Y") ? true : false;
        if (!isScreenshotRequired) {
            isUITest = false;
        }
        setExcelUITest(excelUITest);
        setScrRequired(scrRequired);
        this.testScriptId = testScriptId;
    }

    /**
     * Parameterize constructor for TestStep.
     *
     * @param keyWord
     *            the key word
     * @param id
     *            the id
     * @param name
     *            the name
     * @param path
     *            the path
     * @param searchData
     *            the search data
     * @param i
     *            the i
     * @param waitTime
     *            the wait time
     * @param stepDescr
     *            the step descr
     * @param failureCheck
     *            the failure check
     */
    public TestStep(final String keyWord, final String id, final String name, final String path, final String searchData,
        final int i, final String waitTime, final String stepDescr, final String failureCheck) {
        super();
        isFailureCheck = failureCheck.equalsIgnoreCase("Y") ? true : false;
        setFailureCheck(failureCheck);
        this.stepDescr = stepDescr;
        this.keyWord = keyWord.trim();
        setSearchData(searchData, i);
        if (this.keyWord.equals("executejs")) {
            setSearchValue(id, name, setPath(path.trim(), i));
        } else if (path.trim().startsWith("IFRAME")) {
            setSearchValue("", "", path);
        } else {
            setSearchValue(id, name, path);
        }
        if (waitTime != null && !waitTime.trim().equals("")) {
            this.waitTime = Integer.parseInt(waitTime);
        } else {
            this.waitTime = 0;
        }
    }


    /**
     * Checks if is UI test.
     *
     * @return the isUITest
     */
    public boolean isUITest() {
        return isUITest;
    }


    /**
     * Sets the UI test.
     *
     * @param isUITest
     *            the isUITest to set
     */
    public void setUITest(final boolean isUITest) {
        this.isUITest = isUITest;
    }


    /**
     * Gets the key word.
     *
     * @return the keyWord
     */
    public String getKeyWord() {
        return keyWord;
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
     * Gets the search data.
     *
     * @return the search data
     */
    public String getSearchData() {
        return searchData;
    }

    /**
     * Sets the search data.
     *
     * @param searchData
     *            the searchData to set
     * @param i
     *            the i
     */
    public void setSearchData(final String searchData, final int i) {
        if (searchData.contains("~")) {
            final String[] searchDataStringArr = searchData.split("~");
            if (searchDataStringArr.length > i) {
                this.searchData = searchDataStringArr[i];
            } else {
                // Use the first data for all tests. This may fail. So user
                // need to add more data.
                // TODO: Add upper layer validation for this.
                this.searchData = searchDataStringArr[0];
            }
        } else {
            this.searchData = searchData;
        }
    }

    /**
     * Sets the path.
     *
     * @param path
     *            the path
     * @param i
     *            the i
     * @return the string
     */
    public String setPath(final String path, final int i) {
        final String[] pathStringArr = path.split("~");
        if (pathStringArr.length > i) {
            return pathStringArr[i];
        } else {
            // Use the first js for all tests. This may fail. So user
            // need to add more js.
            return pathStringArr[0];
        }
    }

    /**
     * Sets the search value.
     *
     * @param id
     *            the id
     * @param name
     *            the name
     * @param path
     *            the path
     */
    public void setSearchValue(final String id, final String name, final String path) {
        this.id = id.trim();
        this.name = name.trim();
        this.path = path.trim();
    }

    /**
     * Gets the id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id.
     *
     * @param id
     *            the id to set
     */
    public void setId(final String id) {
        this.id = id;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    public String getName() {
        return name;
    }

    /**
     * Sets the name.
     *
     * @param name
     *            the name to set
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * Gets the path.
     *
     * @return the path
     */
    public String getPath() {
        return path;
    }

    /**
     * Sets the path.
     *
     * @param path
     *            the path to set
     */
    public void setPath(final String path) {
        this.path = path;
    }

    /**
     * Gets the wait time.
     *
     * @return the wait time
     */
    public int getWaitTime() {
        return waitTime;
    }

    /**
     * Sets the wait time.
     *
     * @param waitTime
     *            the new wait time
     */
    public void setWaitTime(final int waitTime) {
        this.waitTime = waitTime;
    }


    /**
     * Gets the step descr.
     *
     * @return the stepDescr
     */
    public String getStepDescr() {
        return stepDescr;
    }


    /**
     * Sets the step descr.
     *
     * @param stepDescr
     *            the stepDescr to set
     */
    public void setStepDescr(final String stepDescr) {
        this.stepDescr = stepDescr;
    }


    /**
     * Gets the test script id.
     *
     * @return the test script id
     */
    public int getTestScriptId() {
        return testScriptId;
    }


    /**
     * Sets the test script id.
     *
     * @param testScriptId
     *            the new test script id
     */
    public void setTestScriptId(final int testScriptId) {
        this.testScriptId = testScriptId;
    }


    /**
     * Gets the excel ui test.
     *
     * @return the excel ui test
     */
    public String getExcelUITest() {
        return excelUITest;
    }


    /**
     * Sets the excel ui test.
     *
     * @param excelUITest
     *            the new excel ui test
     */
    public void setExcelUITest(final String excelUITest) {
        this.excelUITest = excelUITest;
    }

    /**
     * Checks if is screenshot required.
     *
     * @return true, if is screenshot required
     */
    public boolean isScreenshotRequired() {
        return isScreenshotRequired;
    }

    /**
     * Sets the screenshot required.
     *
     * @param isScreenshotRequired
     *            the new screenshot required
     */
    public void setScreenshotRequired(final boolean isScreenshotRequired) {
        this.isScreenshotRequired = isScreenshotRequired;
    }

    /**
     * Gets the scr required.
     *
     * @return the scr required
     */
    public String getScrRequired() {
        return scrRequired;
    }

    /**
     * Sets the scr required.
     *
     * @param scrRequired
     *            the new scr required
     */
    public void setScrRequired(final String scrRequired) {
        this.scrRequired = scrRequired;
    }

    /**
     * Checks if is failure check.
     *
     * @return true, if is failure check
     */
    public boolean isFailureCheck() {
        return isFailureCheck;
    }

    /**
     * Sets the failure check.
     *
     * @param isFailureCheck
     *            the new failure check
     */
    public void setFailureCheck(final boolean isFailureCheck) {
        this.isFailureCheck = isFailureCheck;
    }

    /**
     * Gets the failure check.
     *
     * @return the failure check
     */
    public String getFailureCheck() {
        return failureCheck;
    }

    /**
     * Sets the failure check.
     *
     * @param failureCheck
     *            the new failure check
     */
    public void setFailureCheck(final String failureCheck) {
        this.failureCheck = failureCheck;
    }
}
