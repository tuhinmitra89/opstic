package com.capgemini.ip.mavuno.event.handler;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Point;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class NavigateToUrlHandler implements EventHandler {

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.event.handler.EventContext)
	 */

	/** The logger. */
	private static final Logger logger = Logger.getLogger(NavigateToUrlHandler.class);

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
			final RemoteWebDriver driver = eventContext.getWebDriver();
			((JavascriptExecutor) driver).executeScript("window.open();");
			final ArrayList<String> tabs = new ArrayList<String>(driver.getWindowHandles());
			final String window = tabs.get(tabs.size() - 1);
			driver.switchTo().window(window);
			if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)
				&& eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.MAVUNOEXECUTION)) {
				final Dimension dimension = new Dimension(((MavunoWebDriver) eventContext.getWebDriver()).getWidth(),
					((MavunoWebDriver) eventContext.getWebDriver()).getHeight());
				driver.manage().window().setSize(dimension);
				driver.manage().window().setPosition(new Point(0, 0));
			}
			driver.navigate().to(eventContext.getSearchData());
			final int waitTime = eventContext.getWaitTime();
			if (waitTime == 0) {
				logger.info("Mavuno waits for a default time if user does not provide any waittime for this step");
				if (eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.MAVUNOEXECUTION)) {
					mavunoUtilities.delay(eventContext.getWaittimeConfigForm().getNavigatetourlWaittime(), TimeUnit.SECONDS);
				} else {
					mavunoUtilities.delay(KeyConstants.WAITTIME_FOR_NAVIGATETOURL_HANDLER, TimeUnit.SECONDS);
				}
			}
			if (!eventContext.getPreviousWindow().contains(window)) {
				eventContext.getPreviousWindow().add(window);
			}
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Navigated to specified URL."));
		} catch (final Exception e) {
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", "Unable to navigate to specified URL."));
			logger.error("Exception occured for url = " + eventContext.getSearchData() + ". The error is " + e.getMessage());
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
		if (eventContext.getEventEnum().equals(EventEnum.navigatetourl)) {
			return true;
		}
		return false;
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
