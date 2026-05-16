/**
 *
 */
package com.capgemini.ip.mavuno.event.handler;


import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * The Class BaseURLHandler.
 *
 * @author marathod
 */

public class BaseURLHandler implements EventHandler {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(BaseURLHandler.class);

	/** The authentication popup handler. */
	@Autowired
	@Qualifier("authenticationPopupHandler")
	private EventHandler authenticationPopupHandler;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/**
	 * Sets the authentication popup handler.
	 *
	 * @param authenticationPopupHandler
	 *            the authenticationPopupHandler to set
	 */
	public void setAuthenticationPopupHandler(final EventHandler authenticationPopupHandler) {
		this.authenticationPopupHandler = authenticationPopupHandler;
	}

	/**
	 * Handle event.
	 *
	 * @param baseUrl
	 *            the base url
	 * @param driver
	 *            the driver
	 * @param waitTime
	 *            the wait time
	 * @param executionOriginatorEnum
	 *            the execution originator enum
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public void handleEvent(final String baseUrl, final WebDriver driver, final int waitTime,
		final ExecutionOriginatorEnum executionOriginatorEnum) throws MavunoException {
		try {
			this.handleEvent(createEventContext(baseUrl, driver, waitTime, executionOriginatorEnum, 0));
		} catch (final Exception e) {
			logger.error("An exeption occurred while calling base url. The error is " + e.getMessage());
		}
	}

	/**
	 * Handle event.
	 *
	 * @param baseUrl
	 *            the base url
	 * @param driver
	 *            the driver
	 * @param executionOriginatorEnum
	 *            the execution originator enum
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public void handleEvent(final String baseUrl, final WebDriver driver, final ExecutionOriginatorEnum executionOriginatorEnum,
		final int baseUrlWaittime, final int browserSequence) throws MavunoException {
		try {
			this.handleEvent(createEventContext(baseUrl, driver, baseUrlWaittime, executionOriginatorEnum, browserSequence));
		} catch (final Exception e) {
			logger.error("An exeption occurred while calling base url. The error is " + e.getMessage());
		}
	}

	/**
	 * Creates the event context.
	 *
	 * @param baseUrl
	 *            the base url
	 * @param driver
	 *            the driver
	 * @param waitTime
	 *            the wait time
	 * @param executionOriginatorEnum
	 *            the execution originator enum
	 * @return the event context
	 */
	private EventContext createEventContext(String baseUrl, final WebDriver driver, final int waitTime,
		final ExecutionOriginatorEnum executionOriginatorEnum, final int browserSequence) {
		final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
		final EventContext eventContext = new EventContext();
		if (baseUrl.contains(KeyConstants.OPTIK_URL_DIVIDER)) {
			final String[] urls = baseUrl.split(KeyConstants.OPTIK_URL_DIVIDER);
			baseUrl = urls.length > browserSequence ? urls[browserSequence] : urls[0];
		}
		eventContext.setSearchData(baseUrl);
		eventContext.setWebDriver((RemoteWebDriver) driver);
		eventContext.setEventEnum(EventEnum.baseurl);
		eventContext.setExecutionOriginatorEnum(executionOriginatorEnum);
		eventContext.setWaitTime(waitTime);
		eventContext.setResultMap(resultMap);
		eventContext.setStep(0);
		return eventContext;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {

		final String searchValue = eventContext.getSearchData();
		final String[] valueArray = searchValue.split(",");
		final String baseUrl = valueArray[0];
		if (valueArray.length > 1) {
			authenticationPopupHandler.handleEvent(eventContext);
		} else {
			eventContext.getWebDriver().get(baseUrl);
		}
		logger.info("WaitTime ::: " + eventContext.getWaitTime());
		mavunoUtilities.delay(eventContext.getWaitTime(), TimeUnit.SECONDS);		
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		logger.info("BaseURLHandler isExecutableEvent not supported!!");
		return false;
	}
}
