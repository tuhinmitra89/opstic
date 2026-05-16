package com.capgemini.ip.mavuno.event.handler;

import java.io.IOException;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class HoverHandler implements EventHandler {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(HoverHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Element Hover failed";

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
		eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
		final RemoteWebDriver driver = eventContext.getWebDriver();
		try {
			boolean flag = false;
			final WebElement webElement = eventContext.getWebElement();
			if (webElement != null) {
				hoverOver(webElement, driver);
				flag = true;
			}
			if (flag) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Element Hover Successfully Done"));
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
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#isExecutableEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		if (eventContext.getEventEnum().equals(EventEnum.hover)) {
			return true;
		}
		return false;
	}

	/**
	 * Hover over.
	 *
	 * @param element
	 *            the element
	 * @param driver
	 *            the driver
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private void hoverOver(final WebElement element, final RemoteWebDriver driver) throws IOException {
		final Actions action = new Actions(driver);
		mavunoUtilities.scrollElementForIE(element, driver);
		if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
			final String mouseOverScript = "try{if(document.createEvent){var evObj = document.createEvent('MouseEvents');evObj.initEvent('mouseover', true, false); arguments[0].dispatchEvent(evObj);} else if(document.createEventObject) { arguments[0].fireEvent('onmouseover');}}catch(e){}";
			final JavascriptExecutor js = driver;
			js.executeScript(mouseOverScript, element);
		} else {
			action.moveToElement(element).build().perform();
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
