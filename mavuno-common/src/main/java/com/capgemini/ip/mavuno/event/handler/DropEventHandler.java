package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

public class DropEventHandler implements EventHandler {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(DropEventHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Unable to drop element";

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
		try {
			eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
			boolean flag = false;
			final RemoteWebDriver driver = eventContext.getWebDriver();
			final WebElement destinationElement = eventContext.getWebElement();
			final WebElement sourceElement = eventContext.getEleClipboard().get("drag");
			if (destinationElement != null && sourceElement != null) {
				flag = executeDragAndDrop(sourceElement, destinationElement, driver);
			}
			if (flag) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Element dropped successfully"));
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
		if (eventContext.getEventEnum().equals(EventEnum.drop)) {
			return true;
		}
		return false;
	}

	/**
	 * Execute drag and drop.
	 *
	 * @param sourceElement
	 *            the source element
	 * @param destinationElement
	 *            the destination element
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 */
	public boolean executeDragAndDrop(final WebElement sourceElement, final WebElement destinationElement,
		final RemoteWebDriver driver) {
		final Actions action = new Actions(driver);
		final Point p = destinationElement.getLocation();
		try {
			mavunoUtilities.scrollElementForIE(sourceElement, driver);
			if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.SAFARI)) {
				return false;
			}
			action.clickAndHold(sourceElement).build().perform();
			action.moveToElement(destinationElement).build().perform();
			action.release(destinationElement).build().perform();
			return true;
		} catch (final Exception e) {
			logger.error("Error occurred while performing drag and drop operation in first try " + e.getMessage());
			try {
				action.dragAndDropBy(sourceElement, p.getX(), p.getY()).build().perform();
				return true;
			} catch (final Exception e1) {
				logger.error("Error occurred while performing drag and drop operation in second try " + e1.getMessage());
				return false;
			}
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
