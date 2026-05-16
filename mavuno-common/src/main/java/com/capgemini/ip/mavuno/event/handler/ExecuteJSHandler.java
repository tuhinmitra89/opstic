package com.capgemini.ip.mavuno.event.handler;

import java.lang.reflect.Method;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class ExecuteJSHandler implements EventHandler {

	/** The logger. */
	private final Logger logger = Logger.getLogger(ExecuteJSHandler.class);

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.handler.EventContext)
	 */
	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {
		eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
		final String script = eventContext.getSearchValue();
		final String scriptInfo = eventContext.getSearchData().trim().length() > 0 ? eventContext.getSearchData() : "";
		final String[] scriptInfoArray = scriptInfo.split(KeyConstants.EXECUTE_JS_BY_INDEX_CONSTANT);
		final String data = scriptInfoArray[0];
		int index = 0;
		if (scriptInfoArray.length > 1) {
			index = Integer.parseInt(scriptInfoArray[1]);
		}
		final RemoteWebDriver driver = eventContext.getWebDriver();
		if (script.contains("##")) {
			try {
				final Class<?> objClass = Class.forName(script.split("##")[0]);
				final Object obj = objClass.newInstance();
				final Method method = objClass.getMethod(script.split("##")[1]);
				method.invoke(obj);
			} catch (final Exception e) {

			}
		} else {
			boolean isPass = true;
			boolean resultIsString = false;
			boolean isStringPass = true;
			String resultString = "";
			try {
				final Object resultObject = script.contains(KeyConstants.EXECUTE_JS_BY_ARGUMENTS_CONSTANT) ? ((JavascriptExecutor) driver)
					.executeScript(script, data, index) : ((JavascriptExecutor) driver).executeScript(script);
				// This logic is written to check when the javascript returns
				// true of false
				if (resultObject instanceof Boolean) {
					isPass = (Boolean) resultObject;
				} else if (resultObject instanceof String) {
					// This logic is written to check when the javascript
					// returns String value
					resultString = resultObject.toString();
					if (resultString != null && resultString.length() > 0) {
						if (resultString.contains(KeyConstants.EXECUTE_JS_RETURN_FAIL_STRING_CONSTANT)) {
							isStringPass = false;
						}
						resultIsString = true;
					}
				} else {
					// This logic is written for the case when javascript
					// doesn't return anything.
					isPass = true;
				}
			} catch (final Exception e) {
				logger.error(e.getMessage());
				logger.error("JS execution failed");
				isPass = false;
			}

			if (isPass && resultIsString && isStringPass) {
				eventContext.getResultMap().put(eventContext.getStep(),
					new Result("Pass", "Executed JS successfully. Message: '" + resultString + "'"));
			} else if (isPass && resultIsString) {
				eventContext.getResultMap().put(eventContext.getStep(),
					new Result("Fail", "Executed JS successfully. Message: '" + resultString + "'"));
			} else if (isPass) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Executed JS successfully."));
			} else {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", "JS execution failed."));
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
		if (eventContext.getEventEnum().equals(EventEnum.executejs)) {
			return true;
		}
		return false;
	}

}
