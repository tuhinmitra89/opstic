/**
 *
 */
package com.capgemini.ip.mavuno.event.executor;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.UnhandledAlertException;
import org.openqa.selenium.WebElement;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.event.handler.AuthenticationPopupHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.EventHandler;
import com.capgemini.ip.mavuno.event.processor.AlertProcessor;
import com.capgemini.ip.mavuno.event.processor.IFrameProcessor;
import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessor;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.ErrorKeywordBean;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.ExceptionConstants;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * The Class EventExecutorImpl.
 *
 * @author marathod
 */
public class EventExecutorImpl implements EventExecutor {

	/** used for logging purpose. */
	private static final Logger logger = Logger.getLogger(EventExecutorImpl.class);

	/** The application context provider. */
	@Autowired
	private ApplicationContextProvider applicationContextProvider;

	/** The event handlers. */
	@Autowired
	private List<EventHandler> eventHandlers;

	/** The iframe processor. */
	@Autowired
	private IFrameProcessor iframeProcessor;

	/** The alert processor. */
	@Autowired
	private AlertProcessor alertProcessor;

	/** The screen shot processor. */
	@Autowired
	private ScreenShotProcessor screenShotProcessor;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/** The security cert handler. */
	@Autowired
	private EventHandler securityCertHandler;

	/**
	 * Sets the screen shot processor.
	 *
	 * @param screenShotProcessor
	 *            the screenShotProcessor to set
	 */
	public void setScreenShotProcessor(final ScreenShotProcessor screenShotProcessor) {
		this.screenShotProcessor = screenShotProcessor;
	}

	/**
	 * Sets the event handlers.
	 *
	 * @param eventHandlers
	 *            the eventHandlers to set
	 */
	public void setEventHandlers(final List<EventHandler> eventHandlers) {
		this.eventHandlers = eventHandlers;
	}

	/**
	 * Sets the iframe processor.
	 *
	 * @param iframeProcessor
	 *            the iframeProcessor to set
	 */
	public void setIframeProcessor(final IFrameProcessor iframeProcessor) {
		this.iframeProcessor = iframeProcessor;
	}

	/**
	 * Sets the alert processor.
	 *
	 * @param alertProcessor
	 *            the alertProcessor to set
	 */
	public void setAlertProcessor(final AlertProcessor alertProcessor) {
		this.alertProcessor = alertProcessor;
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

	/**
	 * Sets the security cert handler.
	 *
	 * @param securityCertHandler
	 *            the securityCertHandler to set
	 */
	public void setSecurityCertHandler(final EventHandler securityCertHandler) {
		this.securityCertHandler = securityCertHandler;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.executor.EventExecutor#execute(com.capgemini.
	 * ip.mavuno.handler.EventContext)
	 */
	@Override
	public void execute(final EventContext eventContext) throws MavunoException {
		if (eventContext.getKeyWord().equalsIgnoreCase("alert")) {
			alertProcessor.process(eventContext);
		}
		try {
			executeBeforeEvent(eventContext);
		} catch (final UnhandledAlertException uae) {
			mavunoUtilities.handleUnhandleAlertExeption(uae, eventContext.getWebDriver());
		}
		// 1. Submit thread for authentication popup.
		final TestStep nextTestStep = eventContext.getNextTestStep();
		AuthenticationPopupHandler authenticationPopupHandler = null;
		EventContext nextStepEventContext = null;
		if (nextTestStep != null && nextTestStep.getKeyWord().equalsIgnoreCase(EventEnum.authcredentials.toString())) {
			logger.info("Next step consists of authcredentials keyword.");
			try {
				nextStepEventContext = eventContext.clone();
				nextStepEventContext.setSearchData(nextTestStep.getSearchData());
				authenticationPopupHandler = getAuthenticationPopupHandlerBean();
				authenticationPopupHandler.submitWaitingThreadBeforeEvent(nextStepEventContext);
			} catch (final CloneNotSupportedException cnse) {
				logger.error("An exception ocurred while cloning event context in AbstractEventHandler class. The exception is "
					+ cnse.getMessage());
				throw new MavunoException(cnse);
			} catch (final Exception e) {
				logger.error("An exception ocurred while executing Authentication Popup Handler. The exception is "
					+ e.getMessage());
				throw new MavunoException(e);
			}
		}
		// 2. Execute the handler.
		findElement(eventContext);
		executeEvents(eventContext);
		try {
			executeAfterEvent(eventContext);
		} catch (final UnhandledAlertException uae) {
			mavunoUtilities.handleUnhandleAlertExeption(uae, eventContext.getWebDriver());
		}

		// 3. get the result from authentication threads
		if (nextTestStep != null && nextTestStep.getKeyWord().equalsIgnoreCase(EventEnum.authcredentials.toString())) {
			logger.info("Next step consists of authcredentials keyword.");

			if (authenticationPopupHandler != null && nextStepEventContext != null) {
				authenticationPopupHandler.performAuthenticationAfterEvent(nextStepEventContext);
			}
		}
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.event.executor.EventExecutor#executeBeforeEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */

	@Override
	public void executeBeforeEvent(final EventContext eventContext) throws MavunoException {
		// To be used if server security issue arises

		/*
		 * try { securityCertHandler.handleEvent(eventContext); } catch (final
		 * MavunoException e) { logger.error(
		 * "A MavunoException occured while executing Security Certification Handler. The exception is "
		 * + e.getMessage()); }
		 */

		final EventEnum eventEnum = EventEnum.valueOf(eventContext.getKeyWord().replaceAll("\\s+", ""));
		eventContext.setEventEnum(eventEnum);
		if (eventContext.getSearchBy() != null && eventContext.getSearchBy().length() > 0) {
			final ElementAttributeEnum elementAttributeEnum = ElementAttributeEnum.valueOf(eventContext.getSearchBy().replaceAll(
				"\\s+", ""));
			eventContext.setElementAttributeEnum(elementAttributeEnum);
		}
		if (eventContext.getWebDriver() != null) {
			eventContext.setWindowHandlers(eventContext.getWebDriver().getWindowHandles());
		}
		iframeProcessor.switchToIFrame(eventContext);
		final String appendMetaScript = "var headContent = document.getElementsByTagName('head')[0];headContent.insertAdjacentHTML('afterbegin', '<meta id=\"myMeta\" name=\"viewport\" content=\"user-scalable=0\" />');";
		// final String removeMetaScript =
		// "var myMeta = document.getElementById('myMeta');document.head.removeChild(myMeta);";
		if (eventContext.isForMobile()) {
			((JavascriptExecutor) eventContext.getWebDriver()).executeScript(appendMetaScript);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.event.executor.EventExecutor#executeAfterEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public void executeAfterEvent(final EventContext eventContext) throws MavunoException {
		final int waitTime;
		if (eventContext.getExecutionOriginatorEnum().equals(ExecutionOriginatorEnum.MAVUNOEXECUTION)) {
			waitTime = eventContext.getWaitTime() != 0 ? eventContext.getWaitTime() : eventContext.getWaittimeConfigForm()
				.getElementRetryWaittime();
		} else {
			waitTime = eventContext.getWaitTime();
		}
		mavunoUtilities.delay(waitTime, TimeUnit.SECONDS);
		alertProcessor.process(eventContext);
		// checkForEnvironmentErrors(eventContext);
		if (eventContext.getWebDriver() != null) {
			eventContext.setCurrentWindowHandlers(eventContext.getWebDriver().getWindowHandles());
		}
		iframeProcessor.switchToDefaultContent(eventContext);
		if (!eventContext.isScroll()) {
			screenShotProcessor.captureScreenShot(eventContext);
		}
	}

	private boolean checkForEnvironmentErrors(final EventContext eventContext) {
		try {
			final List<ErrorKeywordBean> errorKeywords = eventContext.getErrorKeywords();
			boolean environmentalErrorExists = false;
			String errorKeywordAbbr = "";

			final Result result = eventContext.getResultMap().get(eventContext.getStep());

			if (result.getStatus().equals("Fail")) {
				if (errorKeywords.size() > 0) {
					for (final ErrorKeywordBean errorKeywordObj : errorKeywords) {
						final String script = "return document.body.innerHTML.toString().indexOf(\"" + errorKeywordObj.getKeyword()
							+ "\")";
						final long returnValue = (Long) ((JavascriptExecutor) eventContext.getWebDriver()).executeScript(script);
						if (returnValue == -1) {
							environmentalErrorExists = false;
						} else {
							environmentalErrorExists = true;
							errorKeywordAbbr = errorKeywordObj.getErrorKeywordAbbr();
							break;
						}

					}
					if (environmentalErrorExists) {
						eventContext.getResultMap().put(eventContext.getStep(),
							new Result(result.getStatus(), result.getMessage(), errorKeywordAbbr));
						return true;
					}
				}
			}
			return false;
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return false;
		}
	}

	/**
	 * Gets the authentication popup handler bean.
	 *
	 * @return the authentication popup handler bean
	 */
	private AuthenticationPopupHandler getAuthenticationPopupHandlerBean() {
		return applicationContextProvider.getApplicationContext().getBean(AuthenticationPopupHandler.class);
	}

	/**
	 * Find element.
	 *
	 * @param eventContext
	 *            the event context
	 */
	private void findElement(final EventContext eventContext) {
		try {
			if (eventContext.getElementAttributeEnum() != null && !eventContext.getKeyWord().equals(EventEnum.executejs.toString())) {
				final WebElement webElement = mavunoUtilities.findElement(eventContext);
				if (webElement == null) {
					logger.error("Element not found.");
				}
				eventContext.setWebElement(webElement);
			}
		} catch (final Exception e) {
			logger.error("An Exception occured during find element. The exception is " + e.getMessage());
		}

	}

	/**
	 * Execute events.
	 *
	 * @param eventContext
	 *            the event context
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	private void executeEvents(final EventContext eventContext) throws MavunoException {
		for (final EventHandler eventHandler : eventHandlers) {
			try {
				if (eventHandler.isExecutableEvent(eventContext)) {
					logger.info(eventContext.getEventEnum().toString());
					logger.info(eventContext.getSearchValue());
					eventHandler.handleEvent(eventContext);
					if (checkForEnvironmentErrors(eventContext)) {
						eventContext.setFailureCheck(true);
					}
					if (eventContext.isFailureCheck()
						&& eventContext.getResultMap().get(eventContext.getStep()).getStatus().equals("Fail")) {
						if (eventContext.getWebDriver() != null && !eventContext.isScroll()) {
							eventContext.setCurrentWindowHandlers(eventContext.getWebDriver().getWindowHandles());
							screenShotProcessor.captureScreenShot(eventContext);
						}
						throw new MavunoException(ExceptionConstants.STEP_FAILURE_EXCEPTION_CODE,
							ExceptionConstants.STEP_FAILURE_EXCEPTION_MESSAGE);
					}
					logger.info("handler successful.");
					break;
				}
			} catch (final UnhandledAlertException uae) {
				mavunoUtilities.handleUnhandleAlertExeption(uae, eventContext.getWebDriver());
			} catch (final MavunoException e) {
				if (e.getExceptionCode() == ExceptionConstants.STEP_FAILURE_EXCEPTION_CODE) {
					throw new MavunoException("Error Message: " + e.getMessage() + "\n");
				} else if (e.getExceptionCode() == ExceptionConstants.TOLL_EXCEPTION_CODE) {
					throw new MavunoException("Error Message: " + e.getMessage() + "\n");
				} else {
					logger.error("******* handler failed for below step");
					logger.error(eventContext.getEventEnum().toString());
					logger.error(eventContext.getSearchValue());
					logger.error("*****************************************");
					logger.error(e.getMessage());
				}

			}
		}
	}
}
