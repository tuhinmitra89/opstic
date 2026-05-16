package com.capgemini.ip.mavuno.utilities;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Result;

/**
 * The Interface MavunoUtilities.
 */
public interface MavunoUtilities {

	/**
	 * Find element by xpath.
	 *
	 * @param searchValue
	 *            the search value
	 * @param driver
	 *            the driver
	 * @param eventcontext
	 *            the eventcontext
	 * @return the web element
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	WebElement findElementByXpath(final String searchValue, final RemoteWebDriver driver, EventContext eventcontext)
		throws MavunoException;

	/**
	 * Find element by xpath.
	 *
	 * @param searchValue
	 *            the search value
	 * @param driver
	 *            the driver
	 * @return the web element
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public WebElement findElementByXpath(final String searchValue, final RemoteWebDriver driver) throws MavunoException;

	/**
	 * Builds the xpath for i frame.
	 *
	 * @param searchValue
	 *            the search value
	 * @return the string[]
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public String[] buildXpathForIFrame(String searchValue) throws MavunoException;

	/**
	 * Scroll element for ie.
	 *
	 * @param element
	 *            the element
	 * @param driver
	 *            the driver
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void scrollElementForIE(final WebElement element, final RemoteWebDriver driver) throws IOException;

	/**
	 * Find element.
	 *
	 * @param eventContext
	 *            the event context
	 * @return the web element
	 */
	public WebElement findElement(final EventContext eventContext);

	/**
	 * Handle unhandle alert exeption.
	 *
	 * @param uae
	 *            the uae
	 * @param driver
	 *            the driver
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public void handleUnhandleAlertExeption(final UnhandledAlertException uae, final WebDriver driver) throws MavunoException;

	/**
	 * Delay.
	 *
	 * @param value
	 *            the value
	 * @param timeUnit
	 *            the time unit
	 */
	public void delay(final int value, TimeUnit timeUnit);

	/**
	 * Gets the textby js.
	 *
	 * @param element
	 *            the element
	 * @param driver
	 *            the driver
	 * @return the textby js
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public String getTextbyJS(final WebElement element, final RemoteWebDriver driver) throws IOException;

	/**
	 * Kill driver.
	 *
	 * @param executionId
	 *            the execution id
	 * @return true, if successful
	 */
	public boolean killDriver(int executionId);

	/**
	 * Checks if is drivr session valid.
	 *
	 * @param driver
	 *            the driver
	 * @return true, if is drivr session valid
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public boolean isDrivrSessionValid(WebDriver driver) throws MavunoException;

	/**
	 * Creates the error log.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param testCaseName
	 *            the test case name
	 * @param fileName
	 *            the file name
	 * @param fromTestCase
	 *            the from test case
	 * @return the prints the writer
	 * @throws FileNotFoundException
	 *             the file not found exception
	 */
	public PrintWriter createErrorLog(final ExecutionBean executionBean, final String testCaseName, final String fileName,
		boolean fromTestCase) throws FileNotFoundException;

	/**
	 * Write error log.
	 *
	 * @param resultMap
	 *            the result map
	 * @param writer
	 *            the writer
	 */
	public void writeErrorLog(final Map<Integer, Result> resultMap, final PrintWriter writer);

	/**
	 * Removes the encoded text.
	 *
	 * @param text
	 *            the text
	 * @param driver
	 *            the driver
	 * @return the string
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public String removeEncodedText(String text, final WebDriver driver) throws IOException;
}
