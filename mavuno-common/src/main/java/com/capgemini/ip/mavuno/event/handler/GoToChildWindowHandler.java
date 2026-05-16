package com.capgemini.ip.mavuno.event.handler;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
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
public class GoToChildWindowHandler implements EventHandler {

	/** The logger. */
	private final Logger logger = Logger.getLogger(GoToChildWindowHandler.class);

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */
	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {

		final RemoteWebDriver driver = eventContext.getWebDriver();
		final String currWindow = driver.getWindowHandle();
		final Set<String> windows = driver.getWindowHandles();
		if (windows.size() <= 1) {
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", "Could not goto referred window."));
		} else {
			for (final String window : windows) {
				if (!window.equals(currWindow)) {
					driver.switchTo().window(window);
					if (driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.IE)
						&& eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.MAVUNOEXECUTION)) {
						final Dimension dimension = new Dimension(((MavunoWebDriver) eventContext.getWebDriver()).getWidth(),
							((MavunoWebDriver) eventContext.getWebDriver()).getHeight());
						driver.manage().window().setSize(dimension);
						driver.manage().window().setPosition(new Point(0, 0));
					}
				}
				final int waitTime = eventContext.getWaitTime();
				if (waitTime == 0) {
					logger.info("Mavuno waits for a default time if user does not provide any waittime for this step");
					if (eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.MAVUNOEXECUTION)) {
						mavunoUtilities.delay(eventContext.getWaittimeConfigForm().getChildwindowWaittime(), TimeUnit.SECONDS);
					} else {
						mavunoUtilities.delay(KeyConstants.WAITTIME_FOR_GOTOCHILDWINDOW_HANDLER, TimeUnit.SECONDS);
					}
				}
				if (!eventContext.getPreviousWindow().contains(window)) {
					eventContext.getPreviousWindow().add(window);
				}
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Focus moved to referred window."));
			}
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
		if (eventContext.getEventEnum().equals(EventEnum.gotochildwindow)) {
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
