package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;


/**
 * The Class EnterTextEventHandler.
 *
 * @author marathod
 */
public class EnterTextandTabHandler implements EventHandler {

	/** The logger. */
	private final Logger logger = Logger.getLogger(EnterTextandTabHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Unable to enter text value";

	@Autowired
	FocusOutHandler focusOutHandler;


	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {
		// TODO Auto-generated method stub
		try {
			eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
			boolean isSuccess = false;
			final String data = eventContext.getSearchData();
			final WebElement webElement = eventContext.getWebElement();
			if (webElement != null) {
				enterTextValue(webElement, data, eventContext.getWebDriver(), eventContext);
				isSuccess = true;
			}
			if (isSuccess) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Entered text value Successfully"));
			} else {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
			}
		} catch (final Exception e) {
			logger.error(commonErrMessage);
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
			throw new MavunoException(e);
		}
	}


	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent(
	 * com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		if (eventContext.getEventEnum().equals(EventEnum.entertextandtab)) {
			return true;
		}
		return false;
	}

	/**
	 * Enter text value.
	 *
	 * @param element
	 *            the element
	 * @param data
	 *            the data
	 * @param driver
	 *            the driver
	 * @throws InterruptedException
	 * @throws MavunoException
	 */
	private void enterTextValue(final WebElement element, final String data, final WebDriver driver, final EventContext eventContext)
		throws InterruptedException, MavunoException {
		try {
			element.clear();
			element.sendKeys("");
		} catch (final Exception e) {
			((JavascriptExecutor) driver).executeScript("arguments[0].value = '';", element);
		}
		if (data != null && data.length() > 0) {
			element.sendKeys(data);
		}
		final String text = (String) ((JavascriptExecutor) driver).executeScript("var text = arguments[0].value; return text;",
			element);
		if (!text.equals(data)) {
			((JavascriptExecutor) driver).executeScript("arguments[0].value = ''; arguments[0].value = '" + data + "';", element);
		}
		if (((RemoteWebDriver) driver).getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
			focusOutHandler.handleEvent(eventContext);
		} else {
			element.sendKeys("\uE004");
		}
		if (eventContext.isForMobile()) {
			final WebElement html = driver.findElement(By.xpath("html/body[1]"));
			html.sendKeys(Keys.chord(Keys.CONTROL, "0"));
		}
	}


	/**
	 * Sets the focus out handler.
	 *
	 * @param focusOutHandler
	 *            the new focus out handler
	 */
	public void setFocusOutHandler(final FocusOutHandler focusOutHandler) {
		this.focusOutHandler = focusOutHandler;
	}
}
