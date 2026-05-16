package com.capgemini.ip.mavuno.utilities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.URLDecoder;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.InvalidSelectorException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache;

/**
 * The Class MavunoUtilitiesImpl.
 */
public class MavunoUtilitiesImpl implements MavunoUtilities {
	/**
	 * The logger variable.
	 */
	private static final Logger logger = Logger.getLogger(MavunoUtilitiesImpl.class);

	/** The application context provider. */
	@Autowired
	ApplicationContextProvider applicationContextProvider;

	/** The driver instance cache. */
	@Autowired
	DriverInstanceCache driverInstanceCache;

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.utilities.MavunoUtilities#finderElementByXpath
	 * (java.lang.String, org.openqa.selenium.remote.RemoteWebDriver)
	 */

	@Override
	public WebElement findElementByXpath(final String searchValue, final RemoteWebDriver driver, final EventContext eventcontext)
		throws MavunoException {
		WebElement elementPath = null;
		final String[] searchValues = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
		for (final String value : searchValues) {
			try {
				elementPath = driver.findElement(By.xpath(value));
				break;
			} catch (final NoSuchElementException nsee) {
				logger.error("No such element found exception occured for element = " + value + ". The error is "
					+ nsee.getMessage());
			} catch (final Exception e) {
				logger.error("Exception occured for element = " + value + ". The error is " + e.getMessage());
			}
		}
		return elementPath;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.utilities.MavunoUtilities#findElementByXpath(
	 * java.lang.String, org.openqa.selenium.remote.RemoteWebDriver)
	 */
	@Override
	public WebElement findElementByXpath(final String searchValue, final RemoteWebDriver driver) throws MavunoException {
		WebElement elementPath = null;
		final String[] searchValues = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
		for (final String value : searchValues) {
			try {
				elementPath = driver.findElement(By.xpath(value));
				break;
			} catch (final InvalidSelectorException ine) {
				logger.error("Xpath expression is incorrect:" + ine.getMessage());
			} catch (final NoSuchElementException nsee) {
				logger.error("No such element found exception occured for element = " + value + ". The error is "
					+ nsee.getMessage());
			} catch (final Exception e) {
				logger.error("Exception occured for element = " + value + ". The error is " + e.getMessage());
			}
		}
		return elementPath;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.utilities.MavunoUtilities#buildXpathForIFrame
	 * (java.lang.String)
	 */
	@Override
	public String[] buildXpathForIFrame(final String searchValue) throws MavunoException {

		final int constantCount = KeyConstants.MAVUNO_IFRAME_CONSTANT.length();
		final String[] searchValues = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
		final String[] iframePaths = new String[2];
		final String[] elementPaths = new String[2];
		final String[] formattedXPath = new String[2];
		int count = 0;
		for (final String xPath : searchValues) {
			if (searchValue.contains("~")) {
				final String elementPath = xPath.substring(xPath.lastIndexOf("~") + 1, xPath.length());
				final String iframePath = xPath.substring(constantCount, xPath.lastIndexOf("~") - 1);
				elementPaths[count] = elementPath;
				iframePaths[count] = iframePath;
				count++;
			} else {
				throw new IllegalArgumentException("String " + searchValue + " does not contain ~");
			}
		}
		formattedXPath[0] = xPathDividerConstantAppender(iframePaths);
		formattedXPath[1] = xPathDividerConstantAppender(elementPaths);
		return formattedXPath;
	}

	/**
	 * X path divider constant appender.
	 *
	 * @param searchValue
	 *            the search value
	 * @return the string
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	private String xPathDividerConstantAppender(final String[] searchValue) throws MavunoException {
		final StringBuilder xPath = new StringBuilder("");
		String retXPath = "";
		for (final String path : searchValue) {
			if (path != null && path.length() > 0) {
				xPath.append(path).append(KeyConstants.MAVUNO_XPATH_DIVIDER);
			}
		}
		retXPath = xPath.substring(0, xPath.length() - KeyConstants.MAVUNO_XPATH_DIVIDER.length());
		return retXPath;
	}


	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#scrollElementForIE
	 * (org.openqa.selenium.WebElement,
	 * org.openqa.selenium.remote.RemoteWebDriver)
	 */
	@Override
	public void scrollElementForIE(final WebElement element, final RemoteWebDriver driver) throws IOException {
		if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)) {
			final StringBuffer javascript = new StringBuffer();
			String injectionScript = "";
			javascript.append("arguments[0]");
			final Resource template = applicationContextProvider.getApplicationContext().getResource(
				"classpath:com/capgemini/ip/mavuno/scripts/ieElementScroll.js");
			final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
			final StringBuilder out = new StringBuilder();
			String line;
			while ((line = reader.readLine()) != null) {
				out.append(line);
			}
			injectionScript = out.toString();
			reader.close();
			injectionScript = injectionScript + " element = arguments[0]; scrollElementForIE();";
			((JavascriptExecutor) driver).executeScript(injectionScript, element);
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#findElement(com.
	 * capgemini .ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public WebElement findElement(final EventContext eventContext) {
		final RemoteWebDriver driver = eventContext.getWebDriver();
		final String searchValue = eventContext.getSearchValue();
		WebElement element = null;
		try {
			switch (eventContext.getElementAttributeEnum()) {
			case name:
				element = driver.findElement(By.name(searchValue));
				break;
			case id:
				element = driver.findElement(By.id(searchValue));
				break;
			case xpath:
			case path:
				element = findElementByXpath(searchValue, driver, eventContext);
				break;
			default:
				logger.error("Invalid identifier");
			}
		} catch (final NoSuchElementException nsee) {
			logger.error("No such element found exception occured for element = " + searchValue + ". The error is "
				+ nsee.getMessage());
			return null;
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return null;
		}
		return element;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#
	 * handleUnhandleAlertExeption(org.openqa.selenium.UnhandledAlertException,
	 * org.openqa.selenium.WebDriver)
	 */
	@Override
	public void handleUnhandleAlertExeption(final UnhandledAlertException uae, final WebDriver driver) throws MavunoException {
		final String alertTextArray[] = KeyConstants.ALERT_TEXT_ARRAY;
		logger.error("Unhandled Alert Exception occured.");
		final String alertData = uae.getAlertText();
		logger.error("Alert Text : " + alertData);
		for (final String alertText : alertTextArray) {
			if (alertData.equalsIgnoreCase(alertText)) {
				try {
					final Alert alert = driver.switchTo().alert();
					alert.accept();
				} catch (final Exception e) {
					logger.error("Alert window not present");
					logger.error(e.getMessage());
				}
				break;
			} else {
				throw new MavunoException(uae.getMessage());
			}
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#delay(int)
	 */
	@Override
	public void delay(final int value, final TimeUnit timeUnit) {
		try {
			if (timeUnit.equals(TimeUnit.SECONDS)) {
				Thread.sleep(value * 1000);
			} else if (timeUnit.equals(TimeUnit.MILLISECONDS)) {
				Thread.sleep(value);
			}
		} catch (final InterruptedException intrptEx) {
			logger.error("Interrupted Exception occured. The exception is " + intrptEx.getMessage());
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.utilities.MavunoUtilities#getTextbyJS(org.openqa
	 * .selenium.WebElement, org.openqa.selenium.remote.RemoteWebDriver)
	 */
	@Override
	public String getTextbyJS(final WebElement element, final RemoteWebDriver driver) throws IOException {
		final Resource template = applicationContextProvider.getApplicationContext().getResource(
			"classpath:com/capgemini/ip/mavuno/scripts/getElementText.js");

		final String[] encodedCharecters = { "%E2%80%8E", "E2%80%8F" };

		String injectionScript = "";
		final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
		final StringBuilder out = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
			out.append(line);
		}
		injectionScript = out.toString();
		reader.close();
		String text = (String) ((JavascriptExecutor) driver).executeScript(injectionScript, element);

		for (final String chars : encodedCharecters) {
			text = text.replace(chars, "");
		}

		text = StringEscapeUtils.escapeHtml4(text.trim());
		final String decodedText = URLDecoder.decode(text, "UTF-8");
		return decodedText;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#killDriver(int)
	 */
	@Override
	@SuppressWarnings("finally")
	public boolean killDriver(final int executionId) {

		boolean isDriverKilled = false;
		try {
			final Map<Integer, MavunoWebDriver> driverMap = driverInstanceCache.getDriverInstanceMap();
			if (driverMap != null) {
				MavunoWebDriver driver = driverMap.get(executionId);
				if (driver != null) {
					try {
						driver.quit();
					} catch (final Exception e) {
						logger.error("Exception occured. The exception is " + e.getMessage());
					}
					driver = null;
					driverMap.remove(executionId);
					isDriverKilled = true;
				}
			}
		} catch (final Exception e) {
			logger.error("Exception occured. The exception is " + e.getMessage());
		} finally {
			return isDriverKilled;
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.utilities.MavunoUtilities#isDrivrSessionValid
	 * (org.openqa.selenium.WebDriver)
	 */
	@Override
	public boolean isDrivrSessionValid(final WebDriver driver) throws MavunoException {
		if (driver != null) {
			return true;
		}
		throw new MavunoException("Driver is killed or not found !!");
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#createErrorLog(com
	 * .capgemini.ip.mavuno.service.bean.executor.ExecutionBean,
	 * java.lang.String, java.lang.String, boolean)
	 */
	@Override
	public PrintWriter createErrorLog(final ExecutionBean executionBean, final String testCaseName, final String fileName,
		final boolean fromTestCase) throws FileNotFoundException {
		/** Dodgy - Dead store to local variable **/
		StringBuilder errorFilePath;
		if (fromTestCase) {
			errorFilePath = new StringBuilder(executionBean.getUploadPath()).append(File.separator)
				.append(executionBean.getUserName()).append(File.separator).append(executionBean.getBatchName())
				.append(File.separator).append(testCaseName);
		} else {
			errorFilePath = new StringBuilder(executionBean.getUploadPath()).append(File.separator)
				.append(executionBean.getUserName()).append(File.separator).append(executionBean.getBatchName());
		}

		final File fstream = new File(errorFilePath.toString() + File.separator + fileName);
		if (!fstream.getParentFile().exists()) {
			fstream.getParentFile().mkdirs();
		}
		final PrintWriter writer = new PrintWriter(fstream);
		return writer;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#writeErrorLog(java
	 * .util.Map, java.io.PrintWriter)
	 */
	@Override
	public void writeErrorLog(final Map<Integer, Result> resultMap, final PrintWriter writer) {
		final Iterator<Integer> itrForLog = resultMap.keySet() != null ? resultMap.keySet().iterator() : null;
		int stepNumber = 0;
		if (itrForLog != null) {
			while (itrForLog.hasNext()) {
				stepNumber++;
				final Integer i = itrForLog.next();
				final Result res = resultMap.get(i);
				writer.println("Step Number: " + stepNumber + "> Status::" + res.getStatus() + ":" + res.getMessage());
			}
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.utilities.MavunoUtilities#removeEncodedText(
	 * java.lang.String, org.openqa.selenium.WebDriver)
	 */
	@Override
	public String removeEncodedText(final String text, final WebDriver driver) throws IOException {
		final Resource template = applicationContextProvider.getApplicationContext().getResource(
			"classpath:com/capgemini/ip/mavuno/scripts/encodeText.js");
		String injectionScript = "";
		final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
		final StringBuilder out = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
			out.append(line);
		}
		injectionScript = out.toString();
		reader.close();
		final String[] encodedCharecters = { "%E2%80%8E", "E2%80%8F" };

		String encodedText = (String) ((JavascriptExecutor) driver).executeScript(injectionScript, text);

		for (final String chars : encodedCharecters) {
			encodedText = encodedText.replace(chars, "");
		}

		encodedText = StringEscapeUtils.escapeHtml4(encodedText.trim());
		final String decodedText = URLDecoder.decode(encodedText, "UTF-8");
		return decodedText;
	}

	/**
	 * Find element by xpath reverse.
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
	@SuppressWarnings("unused")
	private WebElement findElementByXpathReverse(final String searchValue, final RemoteWebDriver driver,
		final EventContext eventcontext) throws MavunoException {
		WebElement elementPath = null;
		String[] searchValues = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
		final List<String> list = Arrays.asList(searchValues);
		Collections.reverse(list);
		searchValues = (String[]) list.toArray();
		for (final String value : searchValues) {
			try {
				elementPath = driver.findElement(By.xpath(value));
				break;
			} catch (final NoSuchElementException nsee) {
				logger.error("No such element found exception occured for element = " + value + ". The error is "
					+ nsee.getMessage());
			} catch (final Exception e) {
				logger.error("Exception occured for element = " + value + ". The error is " + e.getMessage());
			}
		}
		return elementPath;
	}
}
