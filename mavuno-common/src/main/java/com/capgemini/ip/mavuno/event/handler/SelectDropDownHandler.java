package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class SelectDropDownHandler implements EventHandler {

	/** The logger. */
	private final Logger logger = Logger.getLogger(SelectDropDownHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Unable to select";

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */

	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {
		// TODO Auto-generated method stub
		try {
			eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
			boolean isSuccess = false;
			final RemoteWebDriver driver = eventContext.getWebDriver();
			final String data = eventContext.getSearchData();
			final WebElement webElement = eventContext.getWebElement();
			if (webElement != null) {
				isSuccess = performSelect(webElement, data, driver);
			}
			if (isSuccess) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Selected element successfully."));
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
		if (eventContext.getEventEnum().equals(EventEnum.select)
			|| eventContext.getEventEnum().equals(EventEnum.selectfromdropdown)) {
			return true;
		}
		return false;
	}

	/**
	 * Perform select.
	 *
	 * @param element
	 *            the element
	 * @param data
	 *            the data
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 */
	public boolean performSelect(final WebElement element, final String data, final RemoteWebDriver driver) {

		final Select select = new Select(element);
		boolean flag = true;
		if (data.contains(KeyConstants.MAVUNO_SELECT_DIVIDER) && data.length() > 0) {
			final String[] values = data.split(KeyConstants.MAVUNO_SELECT_DIVIDER);
			final int index = Integer.parseInt(values[1]);
			try {
				try {
					if (select.isMultiple()) {
						select.deselectAll();
					}
				} catch (final Exception UOE) {
					logger.error("Element doesn't support multiple selection. Exception is - " + UOE.getMessage());
				}
				select.selectByVisibleText(values[0]);
			} catch (final Exception e) {
				logger.error("Exception occured for value = " + values[0] + ". The error is " + e.getMessage());
				try {
					flag = performSelectByValueJs(element, values[0], driver);
				} catch (final Exception e1) {
					logger.error("Exception occured for value = " + values[0] + ".");
					flag = false;
				}
				if (!flag) {
					logger.error("Exception occured for value = " + values[0] + ".");
					try {
						select.selectByIndex(index);
						flag = true;
					} catch (final Exception e2) {
						logger.error("Exception occured for value = " + index + ". The error is " + e2.getMessage());
						try {
							flag = performSelectByIndexJs(element, index, driver);
						} catch (final Exception e3) {
							logger.error("Exception occured for value = " + index + ". The error is " + e2.getMessage());
							flag = false;
						}
						if (!flag) {
							logger.error("Exception occured for value = " + values[0] + ".");
							flag = performRawselect(element, index);
						}
					}
				}
			}
		} else {
			try {
				select.selectByVisibleText(data);
			} catch (final Exception e) {
				logger.error("Exception occured for value = " + data + ". The error is " + e.getMessage());
				flag = performSelectByValueJs(element, data, driver);
			}
		}
		return flag;
	}

	/**
	 * Perform select by value js.
	 *
	 * @param element
	 *            the element
	 * @param value
	 *            the value
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 */
	private boolean performSelectByValueJs(final WebElement element, final String value, final RemoteWebDriver driver) {
		final boolean flag = (Boolean) ((JavascriptExecutor) driver)
			.executeScript(
				"try{for(var i=0; i<arguments[0].options.length; i++){if ( arguments[0].options[i].text == '"
					+ value
					+ "') {arguments[0].selectedIndex = i;if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}else{arguments[0].fireEvent('onchange');}}}if(arguments[0].options[arguments[0].selectedIndex].text == '"
					+ value + "'){return true;} else{return false;}}catch(e){return false;}", element);
		return flag;
	}

	/**
	 * Perform select by index js.
	 *
	 * @param element
	 *            the element
	 * @param index
	 *            the index
	 * @param driver
	 *            the driver
	 * @return true, if successful
	 */
	private boolean performSelectByIndexJs(final WebElement element, final Integer index, final RemoteWebDriver driver) {
		final boolean flag = (Boolean) ((JavascriptExecutor) driver)
			.executeScript(
				"try{el.selectedIndex="
					+ index
					+ ";if ('createEvent' in document) {var evt = document.createEvent('HTMLEvents');evt.initEvent('change', false, true);arguments[0].dispatchEvent(evt);}else{arguments[0].fireEvent('onchange');}if(el.selectedIndex == "
					+ index + "){return true;} else{return false;}}catch(e){return false;}", element);
		return flag;
	}

	/**
	 * Perform rawselect.
	 *
	 * @param element
	 *            the element
	 * @param index
	 *            the index
	 * @return true, if successful
	 */
	private boolean performRawselect(final WebElement element, final int index) {
		try {
			element.click();
			for (int i = 0; i <= index; i++) {
				element.sendKeys(Keys.ARROW_DOWN);
			}
			element.sendKeys(Keys.ENTER);
			return true;
		} catch (final Exception e) {
			logger.error("Exception occured in raw select. The error is " + e.getMessage());
			return false;
		}
	}
}
