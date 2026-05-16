/**
 *
 */
package com.capgemini.ip.mavuno.event.handler;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * The Class ClickEventHandler.
 *
 * @author marathod
 */
public class ClickEventHandler implements EventHandler {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(ClickEventHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Unable to click on element";

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */
	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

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
			final RemoteWebDriver driver = eventContext.getWebDriver();
			boolean flag = false;
			final WebElement webElement = eventContext.getWebElement();
			if (webElement != null) {
				flag = executeClick(webElement, driver, eventContext);
			}
			if (flag) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Clicked on element successfully"));
			} else {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
				logger.error(commonErrMessage);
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
	 * @see com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		if (eventContext.getEventEnum().equals(EventEnum.click) || eventContext.getEventEnum().equals(EventEnum.clickelement)) {
			return true;
		}
		return false;
	}

	/**
	 * Click js.
	 * 
	 * @param element
	 *            the element
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 */
	private boolean clickJS(final WebElement element, final WebDriver driver) {
		final boolean flag = (Boolean) ((JavascriptExecutor) driver).executeScript(
			"try{arguments[0].click();return true;}catch(e){return false;}", element);
		return flag;
	}

	/**
	 * Execute click.
	 * 
	 * @param ele
	 *            the ele
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public boolean executeClick(final WebElement ele, final RemoteWebDriver driver, final EventContext eventContext)
		throws IOException {

		mavunoUtilities.scrollElementForIE(ele, driver);
		if (!eventContext.isFrameFlag()) {
			try {
				ele.click();
				return true;
			} catch (final Exception e) {
				return clickJS(ele, driver);
			}
		} else {
			ele.click();
			return true;
		}


	}

	/**
	 * Sets the mavuno utilities.
	 * 
	 * @param mavunoUtilities
	 *            the mavunoUtilities to set
	 */
	public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
		this.mavunoUtilities = mavunoUtilities;
	}
}
