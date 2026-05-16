package com.capgemini.ip.mavuno.recorder.execution;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.ip.mavuno.event.executor.EventExecutorImpl;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.recorder.enums.EventEnum;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;


/**
 * The Class KeywordExecutionServiceImpl.
 */
public class KeywordExecutionServiceImpl {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(KeywordExecutionServiceImpl.class);

	/** The clipboard. */
	private Map<String, String> clipboard;

	/** The ele clipboard. */
	private Map<String, WebElement> eleClipboard;

	/** The event executor impl. */
	private final EventExecutorImpl eventExecutorImpl;

	/**
	 * Instantiates a new keyword execution service impl.
	 */
	public KeywordExecutionServiceImpl() {

		final ApplicationContext context = new ClassPathXmlApplicationContext("classpath*:**/eventHandlerBeans.xml");

		eventExecutorImpl = context.getBean(EventExecutorImpl.class);

	}

	/**
	 * Execute step.
	 *
	 * @param testStep
	 *            the test step
	 * @param nextTestStep
	 *            the next test step
	 * @param driver
	 *            the driver
	 * @param step
	 *            the step
	 * @param testCaseName
	 *            the test case name
	 * @param isTestUI
	 *            the is test ui
	 * @param referenceOS
	 *            the reference os
	 * @param referenceBrowser
	 *            the reference browser
	 * @param referenceBrowserVersion
	 *            the reference browser version
	 * @param previousWindow
	 *            the previous window
	 * @param resultMap
	 *            the result map
	 * @return the map
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	protected Map<Integer, Result> executeStep(final TestStep testStep, final TestStep nextTestStep, final WebDriver driver,
		final Integer step, final String testCaseName, final boolean isTestUI, final String referenceOS,
		final String referenceBrowser, final String referenceBrowserVersion, final List<String> previousWindow,
		Map<Integer, Result> resultMap) throws IOException, JSONException, MavunoException {

		final Map<String, String> keyMap = getStepDetails(testStep, driver);
		final String keyword = testStep.getKeyWord();
		final int waitTime = testStep.getWaitTime();
		String searchValue = "";

		if (referenceOS != null && referenceBrowser != null && referenceBrowserVersion != null && keyMap.get("by").equals("path")
			&& !keyword.equalsIgnoreCase("executejs")) {

			searchValue = keyMap.get("value");
		}

		if (searchValue == null || searchValue.length() == 0 && keyMap.get("value") != null) {
			searchValue = keyMap.get("value");
		}
		final EventContext eventContext = new EventContext();

		if (testStep.getSearchData().contains(KeyConstants.MAVUNO_ALERT_WITH_ELEMENT)) {
			final String[] searchDataStringArr = testStep.getSearchData().split("@");
			eventContext.setSearchData(searchDataStringArr[0]);
			if (searchDataStringArr[1].contains("#selectedValue")) {
				final String[] alert = searchDataStringArr[1].split("#");
				eventContext.setAlertText(alert[0]);
				alert[1] = alert[1].substring(alert[1].indexOf("[") + 1, alert[1].indexOf("]"));
				eventContext.setAlertType(alert[1]);
			}
		} else if (testStep.getSearchData().startsWith(KeyConstants.MAVUNO_ALERT)) {
			final String[] alert = testStep.getSearchData().split("#");
			eventContext.setAlertText(alert[0]);
			alert[1] = alert[1].substring(alert[1].indexOf("[") + 1, alert[1].indexOf("]"));
			eventContext.setAlertType(alert[1]);
		} else {
			eventContext.setSearchData(testStep.getSearchData());
		}

		eventContext.setKeyWord(keyword);
		eventContext.setSearchBy(keyMap.get("by"));
		eventContext.setSearchValue(searchValue);
		eventContext.setStep(step);
		eventContext.setTestcaseName(testCaseName);
		eventContext.setWebDriver((RemoteWebDriver) driver);
		eventContext.setPreviousWindow(previousWindow);
		eventContext.setResultMap(resultMap);
		eventContext.setWaitTime(waitTime);
		eventContext.setClipboard(this.clipboard);
		eventContext.setEleClipboard(this.eleClipboard);
		eventContext.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_VALIDATE);
		eventContext.setExecutionOriginatorEnum(ExecutionOriginatorEnum.VALIDATION);
		eventContext.setNextTestStep(nextTestStep);
		eventContext.setFailureCheck(testStep.isFailureCheck());
		this.eventExecutorImpl.execute(eventContext);
		this.clipboard = eventContext.getClipboard();
		this.eleClipboard = eventContext.getEleClipboard();
		// this.keyWordExecutionBean.executeStatement(keyword,
		// keyMap.get("by"), searchValue, testStep.getSearchData(), step,
		// testCaseName, driver, isTestUI, waitTime, previousWindow);
		resultMap = eventContext.getResultMap();
		return resultMap;

	}

	/**
	 * Gets the step details.
	 *
	 * @param testStep
	 *            the test step
	 * @param driver
	 *            the driver
	 * @return the step details
	 */
	protected Map<String, String> getStepDetails(final TestStep testStep, final WebDriver driver) {
		final Map<String, String> keyMap = new HashMap<String, String>();
		boolean satisfied = false;
		if (testStep.getId() != null && testStep.getId().trim().length() > 0) {
			try {
				final List<WebElement> lst = driver.findElements(By.id(testStep.getId()));
				if (lst.size() == 1) {
					keyMap.put("by", "id");
					keyMap.put("value", testStep.getId());
					satisfied = true;
				}
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
		}

		if (!satisfied && testStep.getName() != null && testStep.getName().trim().length() > 0) {
			try {
				final List<WebElement> lst = driver.findElements(By.name(testStep.getName()));
				if (lst.size() == 1) {
					keyMap.put("by", "name");
					keyMap.put("value", testStep.getName());
					satisfied = true;
				}
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
		}

		if (!satisfied && testStep.getPath() != null && testStep.getPath().length() > 0) {
			keyMap.put("by", "path");
			keyMap.put("value", testStep.getPath());
			satisfied = true;
		}

		return keyMap;

	}

	/**
	 * Execute series.
	 *
	 * @param driver
	 *            the driver
	 * @param testSteps
	 *            the test steps
	 * @param testCaseName
	 *            the test case name
	 * @param resultMap
	 *            the result map
	 * @return the map
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws JSONException
	 *             the JSON exception
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public Map<Integer, Result> executeSeries(final WebDriver driver, final Map<Integer, TestStep> testSteps,
		final String testCaseName, Map<Integer, Result> resultMap) throws IOException, JSONException, MavunoException {
		final List<String> previous_window = new ArrayList<String>();
		previous_window.add(driver.getWindowHandle());
		if (testSteps != null) {
			final Set<Integer> keySets = testSteps.keySet();
			int count = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1;
			count = count + keySets.size();
			for (int i = KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1; i < count; i++) {
				int skipNextCounts = 0;
				final String keyWord = testSteps.get(i).getKeyWord();
				if (keyWord.equals(EventEnum.startif.toString()) || keyWord.equals(EventEnum.startelse.toString())
					|| keyWord.equals(EventEnum.endif.toString())) {
					continue;
				}
				if (keyWord.equals(EventEnum.then.toString())) {
					final Result result = resultMap.get(i - 1);
					if (result.getStatus().equalsIgnoreCase("Pass")) {
						i = i + 1;
						skipNextCounts = 3;
					} else {
						i = i + 3;
					}
				}
				resultMap = executeStep(testSteps.get(i), testSteps.get(i + 1), driver, i, testCaseName, false, null, null, null,
					previous_window, resultMap);

				i = i + skipNextCounts;
			}
		}
		return resultMap;
	}
}