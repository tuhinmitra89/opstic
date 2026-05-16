package com.capgemini.ip.mavuno.event.handler;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.service.bean.ErrorKeywordBean;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;

/**
 * The Class EventContext.
 *
 * @author marathod
 */
public class EventContext implements Serializable, Cloneable {

	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1393389548298568291L;

	/** The event enum. */
	private EventEnum eventEnum;

	/** The element attribute enum. */
	private ElementAttributeEnum elementAttributeEnum;

	/** The search value. */
	private String searchValue;

	/** The web driver. */
	private RemoteWebDriver webDriver;

	/** The search data. */
	private String searchData;

	/** The step. */
	private Integer step;

	/** The wait time. */
	private int waitTime;

	/** The key word. */
	private String keyWord;

	/** The screenshotpath. */
	private String screenshotpath;

	/** The search by. */
	private String searchBy;

	/** The frame flag. */
	private boolean frameFlag;

	/** The take screen shot. */
	private boolean takeScreenShot;

	/** The result map. */
	private Map<Integer, Result> resultMap;

	/** The previous window. */
	private List<String> previousWindow;

	/** The scroll step. */
	private String scrollStep;

	/** The is scroll. */
	private boolean isScroll = false;

	/** The clipboard. */
	private Map<String, String> clipboard;

	/** The executor type enum. */
	private ExecutorTypeEnum executorTypeEnum;

	/** The alert text. */
	private String alertText;

	/** The alert type. */
	private String alertType;

	/** The execution originator enum. */
	private ExecutionOriginatorEnum executionOriginatorEnum;

	/** The next test step. */
	private TestStep nextTestStep;

	/** The web element. */
	private WebElement webElement;

	/** The waittime config form. */
	private WaittimeConfigForm waittimeConfigForm;

	/** The is screenshot required. */
	private boolean isScreenshotRequired;

	private boolean isFailureCheck;

	/** The folder path for pixel comparison fui ref. */
	private String folderPathForPixelComparisonFUIRef;

	/** The is for mobile. */
	private boolean isForMobile;

	/** The error keywords. */
	private List<ErrorKeywordBean> errorKeywords;

	/** The ele clipboard. */
	private Map<String, WebElement> eleClipboard;

	/** The is headless browser. */
	private boolean isHeadlessBrowser;

	/**
	 * Gets the next test step.
	 *
	 * @return the nextTestStep
	 */
	public TestStep getNextTestStep() {
		return nextTestStep;
	}


	/**
	 * Sets the next test step.
	 *
	 * @param nextTestStep
	 *            the nextTestStep to set
	 */
	public void setNextTestStep(final TestStep nextTestStep) {
		this.nextTestStep = nextTestStep;
	}


	/**
	 * Gets the execution originator enum.
	 *
	 * @return the executionOriginatorEnum
	 */
	public ExecutionOriginatorEnum getExecutionOriginatorEnum() {
		return executionOriginatorEnum;
	}


	/**
	 * Sets the execution originator enum.
	 *
	 * @param executionOriginatorEnum
	 *            the executionOriginatorEnum to set
	 */
	public void setExecutionOriginatorEnum(final ExecutionOriginatorEnum executionOriginatorEnum) {
		this.executionOriginatorEnum = executionOriginatorEnum;
	}


	/**
	 * Gets the alert type.
	 *
	 * @return the alert type
	 */
	public String getAlertType() {
		return alertType;
	}


	/**
	 * Sets the alert type.
	 *
	 * @param alertType
	 *            the new alert type
	 */
	public void setAlertType(final String alertType) {
		this.alertType = alertType;
	}


	/**
	 * Gets the alert text.
	 *
	 * @return the alert text
	 */
	public String getAlertText() {
		return alertText;
	}


	/**
	 * Sets the alert text.
	 *
	 * @param alertText
	 *            the new alert text
	 */
	public void setAlertText(final String alertText) {
		this.alertText = alertText;
	}


	/**
	 * Gets the executor type enum.
	 *
	 * @return the executor type enum
	 */
	public ExecutorTypeEnum getExecutorTypeEnum() {
		return executorTypeEnum;
	}


	/**
	 * Sets the executor type enum.
	 *
	 * @param executorTypeEnum
	 *            the new executor type enum
	 */
	public void setExecutorTypeEnum(final ExecutorTypeEnum executorTypeEnum) {
		this.executorTypeEnum = executorTypeEnum;
	}


	/**
	 * Gets the clipboard.
	 *
	 * @return the clipboard
	 */
	public Map<String, String> getClipboard() {
		if (clipboard == null) {
			clipboard = new HashMap<String, String>();
		}
		return clipboard;
	}


	/**
	 * Sets the clipboard.
	 *
	 * @param clipboard
	 *            the clipboard
	 */
	public void setClipboard(final Map<String, String> clipboard) {
		this.clipboard = clipboard;
	}


	/**
	 * Checks if is scroll.
	 *
	 * @return true, if is scroll
	 */
	public boolean isScroll() {
		return isScroll;
	}

	/**
	 * Sets the scroll.
	 *
	 * @param isScroll
	 *            the new scroll
	 */
	public void setScroll(final boolean isScroll) {
		this.isScroll = isScroll;
	}

	/**
	 * Gets the scroll step.
	 *
	 * @return the scroll step
	 */
	public String getScrollStep() {
		return scrollStep;
	}

	/**
	 * Sets the scroll step.
	 *
	 * @param scrollStep
	 *            the new scroll step
	 */
	public void setScrollStep(final String scrollStep) {
		this.scrollStep = scrollStep;
	}

	/**
	 * Gets the previous window.
	 *
	 * @return the previous window
	 */
	public List<String> getPreviousWindow() {
		return previousWindow;
	}

	/**
	 * Sets the previous window.
	 *
	 * @param previousWindow
	 *            the new previous window
	 */
	public void setPreviousWindow(final List<String> previousWindow) {
		this.previousWindow = previousWindow;
	}

	/**
	 * Gets the result map.
	 *
	 * @return the result map
	 */
	public Map<Integer, Result> getResultMap() {
		return resultMap;
	}

	/**
	 * Sets the result map.
	 *
	 * @param resultMap
	 *            the result map
	 */
	public void setResultMap(final Map<Integer, Result> resultMap) {
		this.resultMap = resultMap;
	}

	/**
	 * Checks if is take screen shot.
	 *
	 * @return true, if is take screen shot
	 */
	public boolean isTakeScreenShot() {
		return takeScreenShot;
	}

	/**
	 * Sets the take screen shot.
	 *
	 * @param takeScreenShot
	 *            the new take screen shot
	 */
	public void setTakeScreenShot(final boolean takeScreenShot) {
		this.takeScreenShot = takeScreenShot;
	}

	/** The window handlers. */
	private Set<String> windowHandlers;

	/**
	 * Gets the window handlers.
	 *
	 * @return the window handlers
	 */
	public Set<String> getWindowHandlers() {
		return windowHandlers;
	}

	/**
	 * Sets the window handlers.
	 *
	 * @param windowHandlers
	 *            the new window handlers
	 */
	public void setWindowHandlers(final Set<String> windowHandlers) {
		this.windowHandlers = windowHandlers;
	}

	/**
	 * Gets the current window handlers.
	 *
	 * @return the current window handlers
	 */
	public Set<String> getCurrentWindowHandlers() {
		return currentWindowHandlers;
	}

	/**
	 * Sets the current window handlers.
	 *
	 * @param currentWindowHandlers
	 *            the new current window handlers
	 */
	public void setCurrentWindowHandlers(final Set<String> currentWindowHandlers) {
		this.currentWindowHandlers = currentWindowHandlers;
	}

	/** The current window handlers. */
	private Set<String> currentWindowHandlers;

	/**
	 * Checks if is frame flag.
	 *
	 * @return true, if is frame flag
	 */
	public boolean isFrameFlag() {
		return frameFlag;
	}

	/**
	 * Sets the frame flag.
	 *
	 * @param frameFlag
	 *            the new frame flag
	 */
	public void setFrameFlag(final boolean frameFlag) {
		this.frameFlag = frameFlag;
	}

	/**
	 * Gets the search by.
	 *
	 * @return the search by
	 */
	public String getSearchBy() {
		return searchBy;
	}

	/**
	 * Sets the search by.
	 *
	 * @param searchBy
	 *            the new search by
	 */
	public void setSearchBy(final String searchBy) {
		this.searchBy = searchBy;
	}

	/**
	 * Gets the screenshotpath.
	 *
	 * @return the screenshotpath
	 */
	public String getScreenshotpath() {
		return screenshotpath;
	}

	/**
	 * Sets the screenshotpath.
	 *
	 * @param screenshotpath
	 *            the new screenshotpath
	 */
	public void setScreenshotpath(final String screenshotpath) {
		this.screenshotpath = screenshotpath;
	}

	/**
	 * Gets the testcase name.
	 *
	 * @return the testcase name
	 */
	public String getTestcaseName() {
		return testcaseName;
	}

	/**
	 * Sets the testcase name.
	 *
	 * @param testcaseName
	 *            the new testcase name
	 */
	public void setTestcaseName(final String testcaseName) {
		this.testcaseName = testcaseName;
	}

	/** The testcase name. */
	private String testcaseName;

	/**
	 * Gets the key word.
	 *
	 * @return the key word
	 */
	public String getKeyWord() {
		return keyWord;
	}

	/**
	 * Sets the key word.
	 *
	 * @param keyWord
	 *            the new key word
	 */
	public void setKeyWord(final String keyWord) {
		this.keyWord = keyWord;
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
	 * Gets the step.
	 *
	 * @return the step
	 */
	public Integer getStep() {
		return step;
	}

	/**
	 * Sets the step.
	 *
	 * @param step
	 *            the new step
	 */
	public void setStep(final Integer step) {
		this.step = step;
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
	 *            the new search data
	 */
	public void setSearchData(final String searchData) {
		this.searchData = searchData;
	}

	/**
	 * Gets the event enum.
	 *
	 * @return the event enum
	 */
	public EventEnum getEventEnum() {
		return eventEnum;
	}

	/**
	 * Sets the event enum.
	 *
	 * @param eventEnum
	 *            the new event enum
	 */
	public void setEventEnum(final EventEnum eventEnum) {
		this.eventEnum = eventEnum;
	}

	/**
	 * Gets the element attribute enum.
	 *
	 * @return the element attribute enum
	 */
	public ElementAttributeEnum getElementAttributeEnum() {
		return elementAttributeEnum;
	}

	/**
	 * Sets the element attribute enum.
	 *
	 * @param elementAttributeEnum
	 *            the new element attribute enum
	 */
	public void setElementAttributeEnum(final ElementAttributeEnum elementAttributeEnum) {
		this.elementAttributeEnum = elementAttributeEnum;
	}

	/**
	 * Gets the search value.
	 *
	 * @return the search value
	 */
	public String getSearchValue() {
		return searchValue;
	}

	/**
	 * Sets the search value.
	 *
	 * @param searchValue
	 *            the new search value
	 */
	public void setSearchValue(final String searchValue) {
		this.searchValue = searchValue;
	}

	/**
	 * Gets the web driver.
	 *
	 * @return the web driver
	 */
	public RemoteWebDriver getWebDriver() {
		return webDriver;
	}

	/**
	 * Sets the web driver.
	 *
	 * @param webDriver
	 *            the new web driver
	 */
	public void setWebDriver(final RemoteWebDriver webDriver) {
		this.webDriver = webDriver;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "EventContext [eventEnum=" + eventEnum + ", elementAttributeEnum=" + elementAttributeEnum + ", searchValue="
			+ searchValue + ", webDriver=" + webDriver + "]";
	}


	/*
	 * (non-Javadoc)
	 *
	 * @see java.lang.Object#clone()
	 */
	@Override
	public EventContext clone() throws CloneNotSupportedException {
		return (EventContext) super.clone();
	}


	/**
	 * Gets the web element.
	 *
	 * @return the webElement
	 */
	public WebElement getWebElement() {
		return webElement;
	}


	/**
	 * Sets the web element.
	 *
	 * @param webElement
	 *            the webElement to set
	 */
	public void setWebElement(final WebElement webElement) {
		this.webElement = webElement;
	}


	/**
	 * Gets the waittime config form.
	 *
	 * @return the waittime config form
	 */
	public WaittimeConfigForm getWaittimeConfigForm() {
		return waittimeConfigForm;
	}


	/**
	 * Sets the waittime config form.
	 *
	 * @param waittimeConfigForm
	 *            the new waittime config form
	 */
	public void setWaittimeConfigForm(final WaittimeConfigForm waittimeConfigForm) {
		this.waittimeConfigForm = waittimeConfigForm;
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
	 * Gets the folder path for pixel comparison fui ref.
	 *
	 * @return the folder path for pixel comparison fui ref
	 */
	public String getFolderPathForPixelComparisonFUIRef() {
		return folderPathForPixelComparisonFUIRef;
	}

	/**
	 * @param folderPathForPixelComparisonFUIRef
	 *            the folderPathForPixelComparisonFUIRef to set
	 */
	public void setFolderPathForPixelComparisonFUIRef(final String folderPathForPixelComparisonFUIRef) {
		this.folderPathForPixelComparisonFUIRef = folderPathForPixelComparisonFUIRef;
	}


	/**
	 * Checks if is for mobile.
	 *
	 * @return true, if is for mobile
	 */
	public boolean isForMobile() {
		return isForMobile;
	}


	/**
	 * Sets the for mobile.
	 *
	 * @param isForMobile
	 *            the new for mobile
	 */
	public void setForMobile(final boolean isForMobile) {
		this.isForMobile = isForMobile;
	}


	/**
	 * Gets the error keywords.
	 *
	 * @return the error keywords
	 */
	public List<ErrorKeywordBean> getErrorKeywords() {
		return errorKeywords;
	}

	/**
	 * Sets the error keywords.
	 *
	 * @param errorKeywords
	 *            the new error keywords
	 */
	public void setErrorKeywords(final List<ErrorKeywordBean> errorKeywords) {
		this.errorKeywords = errorKeywords;
	}

	/**
	 * Checks if is headless browser.
	 *
	 * @return true, if is headless browser
	 */
	public boolean isHeadlessBrowser() {
		return isHeadlessBrowser;
	}


	/**
	 * Sets the headless browser.
	 *
	 * @param isHeadlessBrowser
	 *            the new headless browser
	 */
	public void setHeadlessBrowser(final boolean isHeadlessBrowser) {
		this.isHeadlessBrowser = isHeadlessBrowser;
	}


	/**
	 * Gets the ele clipboard.
	 *
	 * @return the ele clipboard
	 */
	public Map<String, WebElement> getEleClipboard() {
		if (eleClipboard == null) {
			eleClipboard = new HashMap<String, WebElement>();
		}
		return eleClipboard;
	}


	/**
	 * Sets the ele clipboard.
	 *
	 * @param eleClipboard
	 *            the ele clipboard
	 */
	public void setEleClipboard(final Map<String, WebElement> eleClipboard) {
		this.eleClipboard = eleClipboard;
	}
}
