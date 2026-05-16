package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class VerifyElementTextPresentHandler implements EventHandler {

	/** The logger. */
	private final Logger logger = Logger.getLogger(VerifyElementTextPresentHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "text doesn't match";

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */

	/** The application context provider. */
	@Autowired
	ApplicationContextProvider applicationContextProvider;

	/** The mavuno utilities. */
	@Autowired
	MavunoUtilities mavunoUtilities;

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
			final String searchData = eventContext.getSearchData();
			final String expectedText;
			if (searchData.startsWith(KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE)
				&& searchData.endsWith(KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE)) {
				expectedText = mavunoUtilities.removeEncodedText(eventContext.getClipboard().get(searchData), driver);
			} else {
				expectedText = mavunoUtilities.removeEncodedText(searchData, driver);
			}
			String actualTextByJS = "";
			String actualTextBySelenium = "";
			final WebElement webElement = eventContext.getWebElement();
			if (webElement != null) {
				actualTextByJS = mavunoUtilities.getTextbyJS(webElement, driver);
				actualTextBySelenium = webElement.getText();
				if (actualTextBySelenium.length() < 1) {
					actualTextBySelenium = webElement.getAttribute("value");
				}
			}
			if (compareText(expectedText, actualTextBySelenium)) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Text matches with  " + expectedText));
			} else if (compareText(expectedText, actualTextByJS)) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Text matches with " + expectedText));
			} else {
				logger.error(commonErrMessage);
				logger.error("texts retrieved from browser : [" + actualTextBySelenium + "](by selenium), [" + actualTextByJS
					+ "](by JS) and text coming from excel file : [" + expectedText + "]");
				eventContext.getResultMap().put(eventContext.getStep(),
					new Result("Fail", "Recorded text is: " + expectedText + " and retrived text is:" + actualTextBySelenium));
			}
		} catch (final Exception e) {
			logger.error(commonErrMessage);
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
			throw new MavunoException(e);
		}
	}

	/**
	 * Compare text.
	 *
	 * @param expectedText
	 *            the expected text
	 * @param actualText
	 *            the actual text
	 * @return true, if successful
	 */
	private boolean compareText(final String expectedText, final String actualText) {
		if (expectedText != null && expectedText.length() > 0 && actualText != null && expectedText.length() > 0) {
			if (expectedText.contains("*")) {
				return actualText.trim().contains(expectedText.trim());
			} else {
				return actualText.trim().equalsIgnoreCase(expectedText.trim());
			}
		}
		return false;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		if (eventContext.getEventEnum().equals(EventEnum.verifyelementtextpresent)) {
			return true;
		}
		return false;
	}

	/**
	 * @param mavunoUtilities
	 *            the mavunoUtilities to set
	 */
	public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
		this.mavunoUtilities = mavunoUtilities;
	}
}
