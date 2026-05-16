package com.capgemini.ip.mavuno.service.dom;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.BrowserType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;
import com.capgemini.ip.mavuno.utilities.XPathFinder;
import com.google.common.io.Files;

/**
 * The Class DomSanitizer.
 */
public class DomSanitizer {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(DomSanitizer.class);


	/** The xpath finder. */
	@Autowired
	private XPathFinder xpathFinder;

	/** The base url handler. */
	@Autowired
	@Qualifier("baseURLHandler")
	private BaseURLHandler baseURLHandler;

	/** The driver creator impl. */
	@Autowired
	private DriverCreator driverCreatorImpl;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The web page snap. */
	@Autowired
	private WebPageSnap webPageSnap;

	/**
	 * Gets the reference dom.
	 *
	 * @param host
	 *            the host
	 * @param browser
	 *            the browser
	 * @param testName
	 *            the test name
	 * @param url
	 *            the url
	 * @param waitTime
	 *            the wait time
	 * @param os
	 *            the os
	 * @param width
	 *            the width
	 * @param height
	 *            the height
	 * @param version
	 *            the version
	 * @param uploadPath
	 *            the upload path
	 * @param userName
	 *            the user name
	 * @param stepCount
	 *            the step count
	 * @param injectionScript
	 *            the injection script
	 * @param batch_name
	 *            the batch_name
	 * @param scroll_script
	 *            the scroll_script
	 * @param batchId
	 *            the batch id
	 * @return the reference dom
	 * @throws Throwable
	 *             the throwable
	 */
	@SuppressWarnings("unchecked")
	public JSONObject getReferenceDOM(final String host, final String browser, final String testName, final String url,
		final String waitTime, final String os, final int width, final int height, final String version, final String uploadPath,
		final String userName, final String stepCount, final String injectionScript, final String batch_name,
		final String scroll_script, final int batchId,final List<DeviceConfigForm> deviceList) throws Throwable {

		final Execution executionObject = batchExecutionBO.getBatchTestScriptDetail(batchId, true, stepCount);

		if (!checkIfExecutionIsKilled(executionObject)) {

			try {

				batchExecutionBO.updateExecutionStatus(executionObject.getExecutionId(), KeyConstants.EXECUTION_RUNNING);

				DomSanitizer.logger.info("Generating reference Dom for Host " + host + " browser " + browser + " testName "
					+ testName + " URL " + url + " version " + version);

				final List<Element> eleList1 = new ArrayList<Element>();
				final List<Element> eleList2 = new ArrayList<Element>();
				final List<String> listOfMatch = new ArrayList<String>();
				List<String> domJsonList = null;


				// First round of DOM element building
				MavunoWebDriver driver = driverCreatorImpl.getWebDriver(host, browser, os, version, width, height, batchId,
					executionObject.getExecutionId(), 0, "",deviceList);
				if (driver == null) {
					DomSanitizer.logger.error("Selenium webdriver could not be created. for first reference.");
					throw new MavunoException("Selenium webdriver could not be created. for first reference.");
				}

				int uiWaitTime = KeyConstants.WAITTIME_FOR_BASEURL_HANDLER_DEFAULT;
				if (waitTime != null && waitTime != "" && waitTime.length() > 0 && !waitTime.equals("0")) {
					uiWaitTime = Integer.parseInt(waitTime);
				}
				executeBaseUrl(url, driver, uiWaitTime);

				// AS WE ALWAYS NEED COMPLETE DOM THEN SEND ISREFERENCE
				domJsonList = xpathFinder.getFinalDom(driver, injectionScript, true, null, null, false); // NEED

				if (domJsonList != null) {
					for (final String s : domJsonList) {
						Element ele = null;
						try {
							ele = ElementBuilder.buildElement(s);
						} catch (final Exception e) {
							logger.error("Exception occured while building the element. And the exception is : " + e.getMessage());
							continue;
						}
						eleList1.add(ele);
					}
				}
				try {
					driver.quit();
				} catch (final Exception e) {
					logger.error(e);
				}

				driver = null;

				// Second round of DOM element building
				driver = driverCreatorImpl.getWebDriver(host, browser, os, version, width, height, batchId,
					executionObject.getExecutionId(), 0, "",deviceList);
				if (driver == null) {
					DomSanitizer.logger.error("Selenium webdriver could not be created for Second reference.");
					throw new MavunoException("Selenium webdriver could not be created for Second reference.");
				}

				executeBaseUrl(url, driver, uiWaitTime);

				domJsonList = xpathFinder.getFinalDom(driver, injectionScript, true, null, null, false); // NEED
				// UI.
				if (domJsonList != null) {
					for (final String s : domJsonList) {
						Element ele = null;
						try {
							ele = ElementBuilder.buildElement(s);
						} catch (final Exception e) {
							logger.error("Exception occured while building the element. And the exception is : " + e.getMessage());
							continue;
						}
						eleList2.add(ele);
					}
				}

				// Take Snapshot and save
				final String screenShotPath = uploadPath + File.separator + userName + File.separator + batch_name + File.separator
					+ "UIResults" + File.separator + stepCount + File.separator + "screenshots" + File.separator;
				final File screenShotFile = new File(screenShotPath);
				if (!screenShotFile.exists()) {
					screenShotFile.mkdirs();
				}

				DomSanitizer.logger.info(" Creating file at path " + screenShotPath + "Reference" + ".png");
				if (driver instanceof JavascriptExecutor) {
					((JavascriptExecutor) driver).executeScript(scroll_script + "return unloadScrollBars();");
				}
				final WebPageSnap wbSnap = getWebPageSnap();
				if (driver.getCapabilities() != null
					&& driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.CHROME)) {
					// final WebPageSnap wbSnap = new WebPageSnap();
					wbSnap.GetEntireScreenshot(driver, screenShotPath + "Reference" + ".png");
				} else if (driver.getCapabilities() != null
					&& driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
					wbSnap.getFullScreenShot(driver, screenShotPath + "Reference" + ".png");
				} else {
					final byte[] srcBytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
					if (srcBytes.length == 0) {
						DomSanitizer.logger
							.info("Could not fetch bytes for snapshot at path " + screenShotPath + "Reference" + ".png");
					} else {
						Files.write(srcBytes, new File(screenShotPath + "Reference" + ".png"));
					}
				}

				try {
					driver.quit();
				} catch (final Exception e) {
					logger.error(e);
				}
				driver = null;

				// Create list of matched DOM and Reference DOM
				for (final Element ele : eleList1) {
					if (eleList2.contains(ele)) {
						listOfMatch.add(ele.getPath());
					}
				}

				final JSONObject jsonObj = new JSONObject();
				jsonObj.put("LstDomMatch", listOfMatch);
				jsonObj.put("referenceList", domJsonList);

				batchExecutionBO.updateExecutionStatus(executionObject.getExecutionId(), KeyConstants.EXECUTION_COMPLETED);
				return jsonObj;
			} catch (final Exception e) {
				batchExecutionBO.updateExecutionStatus(executionObject.getExecutionId(), KeyConstants.EXECUTION_EXCEPTION);
				throw new Throwable(stackTraceToString(e));
			}
		} else {
			logger.error("Reference of UI was killed before it was executed.");
			return null;
		}
	}

	/**
	 * Execute base url.
	 *
	 * @param baseUrl
	 *            the base url
	 * @param driver
	 *            the driver
	 * @param waitTime
	 *            the wait time
	 * @throws Exception
	 *             the exception
	 */
	private void executeBaseUrl(final String baseUrl, final WebDriver driver, final int waitTime) throws Exception {
		baseURLHandler.handleEvent(baseUrl, driver, waitTime, ExecutionOriginatorEnum.MAVUNOEXECUTION);
	}

	private boolean checkIfExecutionIsKilled(final Execution execution) {
		if (execution.getExeStatus().equals(KeyConstants.EXECUTION_KILLED)) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * Stack trace to string.
	 *
	 * @param e
	 *            the e
	 * @return the string
	 */
	private String stackTraceToString(final Throwable e) {
		final StringBuilder sb = new StringBuilder();
		for (final StackTraceElement element : e.getStackTrace()) {
			sb.append(element.toString());
			sb.append("\n");
		}
		return sb.toString();
	}

	/**
	 * Sets the driver creator impl.
	 *
	 * @param driverCreatorImpl
	 *            the driverCreatorImpl to set
	 */
	public void setDriverCreatorImpl(final DriverCreator driverCreatorImpl) {
		this.driverCreatorImpl = driverCreatorImpl;
	}

	/**
	 * Sets the batch execution bo.
	 *
	 * @param batchExecutionBO
	 *            the batchExecutionBO to set
	 */
	public void setBatchExecutionBO(final BatchExecutionBO batchExecutionBO) {
		this.batchExecutionBO = batchExecutionBO;
	}

	/**
	 * Sets the base url handler.
	 *
	 * @param baseURLHandler
	 *            the baseURLHandler to set
	 */
	public void setBaseURLHandler(final BaseURLHandler baseURLHandler) {
		this.baseURLHandler = baseURLHandler;
	}

	/**
	 * Sets the xpath finder.
	 *
	 * @param xpathFinder
	 *            the xpathFinder to set
	 */
	public void setXpathFinder(final XPathFinder xpathFinder) {
		this.xpathFinder = xpathFinder;
	}

	/**
	 * Gets the web page snap.
	 *
	 * @return the webPageSnap
	 */
	public WebPageSnap getWebPageSnap() {
		return webPageSnap;
	}

	/**
	 * Sets the web page snap.
	 *
	 * @param webPageSnap
	 *            the webPageSnap to set
	 */
	public void setWebPageSnap(final WebPageSnap webPageSnap) {
		this.webPageSnap = webPageSnap;
	}
}
