package com.capgemini.ip.mavuno.service.keyword.impl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.event.executor.EventExecutor;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.persistence.entity.ErrorKeywords;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.ErrorKeywordService;
import com.capgemini.ip.mavuno.service.bean.ErrorKeywordBean;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.comparator.UIComparator;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.keyword.KeywordExecutionService;
import com.capgemini.ip.mavuno.service.keyword.RefKeyWordExecutionService;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.ObjectUtility;
import com.capgemini.ip.mavuno.utilities.XPathFinder;

/**
 * The Class KeywordExecutionServiceImpl.
 */
@Service("keyWordExecutionService")
public class KeywordExecutionServiceImpl implements RefKeyWordExecutionService, KeywordExecutionService {

	/** The logger. */
	private static Logger logger = Logger.getLogger(KeywordExecutionService.class);

	/** The xpath finder. */
	@Autowired
	private XPathFinder xpathFinder;

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	/** The event executor impl. */
	@Autowired
	@Qualifier("eventExecutorImpl")
	private EventExecutor eventExecutorImpl;

	/** The application context provider. */
	@Autowired
	private ApplicationContextProvider applicationContextProvider;

	/** The mavuno utilities. */
	@Autowired
	private MavunoUtilities mavunoUtilities;

	/** The clipboard. */
	private Map<String, String> clipboard;

	/** The ele clipboard. */
	private Map<String, WebElement> eleClipboard;

	@Autowired
	private ErrorKeywordService errorKeywordService;

	@Autowired
	private UserDAO userDAO;

	/**
	 * Execute step.
	 *
	 * @param testStep
	 *            the test step
	 * @param nextTestStep
	 *            the next test step
	 * @param driver
	 *            the driver
	 * @param resultMap
	 *            the result map
	 * @param step
	 *            the step
	 * @param testCaseName
	 *            the test case name
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 * @param injectionScript
	 *            the injection script
	 * @param screenShotPath
	 *            the screen shot path
	 * @param previous_window
	 *            the previous_window
	 * @param targetOS
	 *            the target os
	 * @param targetBrowser
	 *            the target browser
	 * @param targetBrowserVersion
	 *            the target browser version
	 * @param isTestUI
	 *            the is test ui
	 * @return the map
	 * @throws Throwable
	 *             the throwable
	 */
	@SuppressWarnings("unchecked")
	protected Map<Integer, Result> executeStep(final TestStep testStep, final TestStep nextTestStep, final MavunoWebDriver driver,
		final Map<Integer, Result> resultMap, final Integer step, final String testCaseName,
		final SingleThreadExecutionBean singleThreadExecutionBean, final String injectionScript, final String screenShotPath,
		final List<String> previous_window, final String targetOS, final String targetBrowser, final String targetBrowserVersion,
		boolean isTestUI, final boolean isForTargetExecution, final WaittimeConfigForm waittimeConfigForm, final int totalSteps,
		final boolean isReferenceRequired, final String refPixelComScrnShotPath, final boolean isForMobile,
		final boolean isHeadlessBrowser) throws Throwable {

		final Map<String, String> keyMap = getStepDetails(testStep, driver);
		final String keyword = testStep.getKeyWord();
		final int waitTime = testStep.getWaitTime();
		String searchValue = "";
		final Object[] returnObjArray = new Object[2];
		List<String> domJsonList = null;
		boolean isCompleteDOMRequired = false;

		if (isTestUI && testStep.isUITest()) {
			isCompleteDOMRequired = true;
		}

		/*
		 * if (isReferenceRequired && targetOS != null && targetBrowser != null
		 * && targetBrowserVersion != null && keyMap.get("by") != null &&
		 * keyMap.get("by").equals("path") &&
		 * !keyword.equalsIgnoreCase("executejs")) { final String key =
		 * singleThreadExecutionBean.getUserName() + "_" +
		 * singleThreadExecutionBean.getBatchName() + "_" + testCaseName + "_" +
		 * targetOS + "_" + targetBrowser + targetBrowserVersion + "_" +
		 * step.toString();
		 * 
		 * returnObjArray = xpathFinder.getXPath(driver, keyMap.get("value"),
		 * injectionScript, key, false); if (returnObjArray[1] != null) {
		 * searchValue = (String) returnObjArray[1]; } }
		 */


		if ((searchValue == null || searchValue.length() == 0) && keyMap.get("value") != null) {
			searchValue = keyMap.get("value");
		}

		// final Set<String> windowHandlers = driver.getWindowHandles();

		final String userName = singleThreadExecutionBean.getUserName();
		final User user = userDAO.getUserByUsername(userName);
		final long subOrganizationId = user.getSubOrganization().getId();

		final List<ErrorKeywords> errorKeywordObjList = errorKeywordService.getErrorKeywordListBySuborId(subOrganizationId);
		final List<ErrorKeywordBean> errorKeywords = new ArrayList<ErrorKeywordBean>();

		for (final ErrorKeywords errorKeywordObj : errorKeywordObjList) {
			final ErrorKeywordBean errorKeywordBean = new ErrorKeywordBean();
			errorKeywordBean.setErrorKeywordAbbr(errorKeywordObj.getErrorKeywordAbbr());
			errorKeywordBean.setKeyword(errorKeywordObj.getKeyword());
			errorKeywords.add(errorKeywordBean);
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
		eventContext.setScreenshotpath(screenShotPath);
		eventContext.setTestcaseName(testCaseName);
		eventContext.setWebDriver(driver);
		eventContext.setResultMap(resultMap);
		eventContext.setPreviousWindow(previous_window);
		eventContext.setWaitTime(waitTime);
		eventContext.setClipboard(clipboard);
		eventContext.setEleClipboard(this.eleClipboard);
		eventContext.setExecutionOriginatorEnum(ExecutionOriginatorEnum.MAVUNOEXECUTION);
		eventContext.setNextTestStep(nextTestStep);
		eventContext.setWaittimeConfigForm(waittimeConfigForm);
		eventContext.setFailureCheck(testStep.isFailureCheck());
		eventContext.setScreenshotRequired(testStep.isScreenshotRequired());
		eventContext.setFolderPathForPixelComparisonFUIRef(refPixelComScrnShotPath);
		eventContext.setForMobile(isForMobile);
		eventContext.setErrorKeywords(errorKeywords);
		eventContext.setHeadlessBrowser(isHeadlessBrowser);
		eventExecutorImpl.execute(eventContext);
		clipboard = eventContext.getClipboard();
		eleClipboard = eventContext.getEleClipboard();
		insertExecutionDetails(isForTargetExecution, eventContext, screenShotPath, singleThreadExecutionBean, testStep, totalSteps);

		// singleThreadExecutionBean.setHasBenchMarkReference(true);

		// final Set<String> currentWindowHandlers = driver.getWindowHandles();

		// isTestUI is used for checking execution flow(functional or
		// functionalUI)

		if (singleThreadExecutionBean.getTestScriptType().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())
			&& !singleThreadExecutionBean.isHasBenchMarkReference()) {
			isTestUI = false;
		}
		if (searchValue != null && searchValue.length() > 0 && targetOS != null && targetBrowser != null
			&& targetBrowserVersion != null && isTestUI && testStep.isUITest()) {
			if (returnObjArray[1] != null) {
				domJsonList = (List<String>) returnObjArray[0];
			} else {
				if (driver instanceof JavascriptExecutor) {
					if (isCompleteDOMRequired && !testStep.getKeyWord().equals("executejs")) {
						domJsonList = xpathFinder.getFinalDom(driver, injectionScript, isCompleteDOMRequired,
							ElementAttributeEnum.valueOf(keyMap.get("by").replaceAll("\\s+", "")), searchValue, false);
					}
				}
			}

			// if (targetOS != null && targetBrowser != null &&
			// targetBrowserVersion != null && isTestUI) {

			final StringBuilder referenceDomKey = new StringBuilder().append(singleThreadExecutionBean.getUserName()).append("_");
			referenceDomKey.append(singleThreadExecutionBean.getBatchName()).append("_")
				.append(singleThreadExecutionBean.getTestName());
			referenceDomKey.append("_").append(driver.getReferenceOS()).append("_").append(driver.getReferenceBrowser());
			referenceDomKey.append(driver.getReferenceBrowserVersion()).append("_").append(step);

			List<String> referenceDomList = null;
			if (singleThreadExecutionBean.isHasBenchMarkReference()) {
				final StringBuilder newReferenceDomKey = new StringBuilder().append(singleThreadExecutionBean.getUserName())
					.append("_");
				newReferenceDomKey.append(singleThreadExecutionBean.getBenchMarkReferenceName()).append("_")
					.append(singleThreadExecutionBean.getTestName());
				newReferenceDomKey.append("_").append(driver.getDriverOS()).append("_").append(driver.getDriverBrowser());
				newReferenceDomKey.append(driver.getDriverBrowserVersion()).append("_").append(step);

				final StepDOM referenceDom = batchExecutionBO.getDom(newReferenceDomKey.toString());
				if (referenceDom != null) {
					referenceDomList = (List<String>) ObjectUtility.getJavaObject(referenceDom.getDomList());
				}
			} else {
				final StepDOM referenceDom = batchExecutionBO.getDom(referenceDomKey.toString());
				if (referenceDom != null) {
					referenceDomList = (List<String>) ObjectUtility.getJavaObject(referenceDom.getDomList());
				}
			}

			final UIComparator comaprator = applicationContextProvider.getApplicationContext().getBean(UIComparator.class);
			final Thread comparbleThread = new Thread(comaprator);
			comaprator.setEventContext(eventContext);
			comaprator.setReferenceDomList(referenceDomList);
			comaprator.setTargetDomList(domJsonList);
			comaprator.setSingleThreadExecutionBean(singleThreadExecutionBean);
			comparbleThread.start();

			// }
		} else if (singleThreadExecutionBean.getTestScriptType().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {

			if (returnObjArray[1] != null) {
				domJsonList = (List<String>) returnObjArray[0];
			} else {
				if (driver instanceof JavascriptExecutor) {
					if (!testStep.getKeyWord().equals("executejs")) {
						domJsonList = xpathFinder.getFinalDom(driver, injectionScript, true,
							ElementAttributeEnum.valueOf(keyMap.get("by").replaceAll("\\s+", "")), searchValue, false);
					}
				}
			}

			final String key = singleThreadExecutionBean.getUserName() + "_" + singleThreadExecutionBean.getBatchName() + "_"
				+ testCaseName + "_" + singleThreadExecutionBean.getOs() + "_" + singleThreadExecutionBean.getBrowser()
				+ singleThreadExecutionBean.getVersion() + "_" + eventContext.getStep();
			final StepDOM stepDom = new StepDOM();
			stepDom.setId(key);
			stepDom.setDomList(ObjectUtility.getByteArrayObject(domJsonList));
			batchExecutionBO.saveDom(stepDom);
		}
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
				// Do Nothing for further execution.
				KeywordExecutionServiceImpl.logger.error(e);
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
				// Do Nothing for further execution.
				KeywordExecutionServiceImpl.logger.error(e);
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
	 * @param executionBean
	 *            the execution bean
	 * @param driver
	 *            the driver
	 * @param testSteps
	 *            the test steps
	 * @param testCaseName
	 *            the test case name
	 * @param injectionScript
	 *            the injection script
	 * @param singleTestExecutionBean
	 *            the single test execution bean
	 * @param screenShotPath
	 *            the screen shot path
	 * @return the object[]
	 * @throws Throwable
	 *             the throwable
	 */
	@Override
	public Object[] executeSeries(final ExecutionBean executionBean, MavunoWebDriver driver,
		final Map<Integer, TestStep> testSteps, final String testCaseName, final String injectionScript,
		final SingleThreadExecutionBean singleTestExecutionBean, final String screenShotPath, final Execution execution,
		final boolean isHeadlessBrowser) throws Throwable {
		// Used for reference execution

		boolean isForTargetExecution = false;

		// CODE TWEAK FOR BENCHMARK EXECUTION
		if (executionBean.getExecutorTypeEnum().getValue().equals(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK.getValue())) {
			isForTargetExecution = true;
			singleTestExecutionBean.setExecutionId(execution.getExecutionId());
		}

		boolean isForMobile = false;
		if (executionBean.getDeviceName() != null && executionBean.getDeviceName().length() > 0) {
			isForMobile = true;
		}
		final Map<Integer, List<String>> refMapList = new HashMap<Integer, List<String>>();
		String screenShotPathForTestCommand = screenShotPath;
		Map<Integer, Result> resultMap = new LinkedHashMap<Integer, Result>();
		final Object[] returnObjArray = new Object[2];
		try {

			if (mavunoUtilities.isDrivrSessionValid(driver)) {
				final Set<String> handlesBeforeStep = driver.getWindowHandles();

				final List<String> previous_window = new ArrayList<String>();
				previous_window.add(driver.getWindowHandle());

				// Integer i = 0;
				boolean isCompleteDOMRequired = false;

				if (testSteps != null) {
					List<String> domJsonList = null;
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
						if (singleTestExecutionBean.getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI)
							|| singleTestExecutionBean.getTestScriptType().equals(KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK)) {
							screenShotPathForTestCommand = null;
							isCompleteDOMRequired = false;
							if (testSteps.get(i).isUITest()) {
								screenShotPathForTestCommand = screenShotPath;
								isCompleteDOMRequired = true;
							}
						}

						final int totalSteps = count - 9;
						if (mavunoUtilities.isDrivrSessionValid(driver)) {
							resultMap = executeStep(testSteps.get(i), testSteps.get(i + 1), driver, resultMap, i, testCaseName,
								singleTestExecutionBean, injectionScript, screenShotPathForTestCommand, previous_window, null,
								null, null, false, isForTargetExecution, executionBean.getWaittimeConfigForm(), totalSteps, false,
								null, isForMobile, isHeadlessBrowser);
						}

						final Set<String> handlesAfterStep = driver.getWindowHandles();

						final Map<String, String> keyMap = getStepDetails(testSteps.get(i), driver);
						if (!keyMap.isEmpty() && handlesBeforeStep.size() == handlesAfterStep.size()) {
							if (driver instanceof JavascriptExecutor && isCompleteDOMRequired
								&& !testSteps.get(i).getKeyWord().equals("executejs")) {
								domJsonList = xpathFinder.getFinalDom(driver, injectionScript, isCompleteDOMRequired,
									ElementAttributeEnum.valueOf(keyMap.get("by").replaceAll("\\s+", "")), keyMap.get("value"),
									true);
								if (domJsonList != null) {
									refMapList.put(i, domJsonList);
								}
							}
						}
						i = i + skipNextCounts;
					}
				}
			}
		} catch (final Exception e) {
			int stepNumber = 0;
			final StringBuilder result = new StringBuilder();
			final Iterator<Integer> itrForLog = resultMap.keySet() != null ? resultMap.keySet().iterator() : null;
			if (itrForLog != null) {
				while (itrForLog.hasNext()) {
					stepNumber++;
					final Integer i = itrForLog.next();
					final Result res = resultMap.get(i);
					// result = result + "Step Number: " + stepNumber +
					// "> Status::" + res.getStatus() + ":" + res.getMessage()
					// + "\n";
					result.append("Step Number: ").append(stepNumber).append("> Status::").append(res.getStatus()).append(":")
					.append(res.getMessage()).append("\n");
				}
			}
			try {
				if (driver != null) {
					try {
						driver.quit();
					} catch (final Exception e1) {
						logger.error("Exception occured. The exception is " + e1.getMessage());
					}
					driver = null;
				}
			} catch (final Exception exp) {
				logger.error(exp.getMessage(), exp);
			}
			throw new Throwable(result + "\n" + e.getMessage() + stackTraceToString(e));
		}

		returnObjArray[0] = refMapList;
		returnObjArray[1] = resultMap;
		return returnObjArray;
	}

	/**
	 * Execute series.
	 *
	 * @param driver
	 *            the driver
	 * @param testSteps
	 *            the test steps
	 * @param screenShotPath
	 *            the screen shot path
	 * @param testCaseName
	 *            the test case name
	 * @param injectionScript
	 *            the injection script
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 * @param referenceOS
	 *            the reference os
	 * @param refBrowser
	 *            the ref browser
	 * @param refBrowserVer
	 *            the ref browser ver
	 * @param isTestUI
	 *            the is test ui
	 * @param resultMap
	 *            the result map
	 * @return the map
	 * @throws Throwable
	 *             the throwable
	 */
	@Override
	public Map<Integer, Result> executeSeries(final MavunoWebDriver driver, final Map<Integer, TestStep> testSteps,
		final String screenShotPath, final String testCaseName, final String injectionScript,
		final SingleThreadExecutionBean singleThreadExecutionBean, final String referenceOS, final String refBrowser,
		final String refBrowserVer, final boolean isTestUI, Map<Integer, Result> resultMap,
		final WaittimeConfigForm waittimeConfigForm, final boolean isReferenceRequired, final String refPixelComScrnShotPath,
		final boolean isForMobile, final boolean isHeadlessBrowser) throws Throwable {
		// Use for Target Execution

		final boolean isForTargetExecution = true;
		if (mavunoUtilities.isDrivrSessionValid(driver)) {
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
							// If the condition for "if" passes,execute "then"
							// step,
							// otherwise execute else step .So ,increasing
							// counter
							// by 3.
							skipNextCounts = 3;
						} else {
							i = i + 3;
						}
					}

					final int totalSteps = count - 9;
					if (mavunoUtilities.isDrivrSessionValid(driver)) {
						resultMap = executeStep(testSteps.get(i), testSteps.get(i + 1), driver, resultMap, i, testCaseName,
							singleThreadExecutionBean, injectionScript, screenShotPath, previous_window, referenceOS, refBrowser,
							refBrowserVer, isTestUI, isForTargetExecution, waittimeConfigForm, totalSteps, isReferenceRequired,
							refPixelComScrnShotPath, isForMobile, isHeadlessBrowser);
					}
					i = i + skipNextCounts;

				}
			}
		}
		return resultMap;
	}

	/**
	 * Stack trace to string.
	 *
	 * @param e
	 *            the e
	 * @return the string
	 */
	private String stackTraceToString(final Throwable e) {
		final StringBuilder sb = new StringBuilder();
		for (final StackTraceElement element : e.getStackTrace()) {
			sb.append(element.toString());
			sb.append("\n");
		}
		return sb.toString();
	}

	private void insertExecutionDetails(final boolean isForTargetExecution, final EventContext eventContext,
		final String screenShotPath, final SingleThreadExecutionBean singleThreadExecutionBean, final TestStep testStep,
		final int totalSteps) {
		if (isForTargetExecution) {
			String stepName;
			String qualifiedScreenShotPath = "";
			if (!eventContext.isScroll()) {
				stepName = ((Integer) (eventContext.getStep() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS)).toString();
				qualifiedScreenShotPath = screenShotPath + "/results/screenshot/" + eventContext.getTestcaseName() + "_step"
					+ stepName + ".png";
			} else {
				stepName = eventContext.getScrollStep();
				final int size = Integer.parseInt(stepName.split(KeyConstants.SCROLL_CONSTANT)[1]);
				for (int i = 0; i <= size; i++) {
					stepName = stepName.split(KeyConstants.SCROLL_CONSTANT)[0] + KeyConstants.SCROLL_CONSTANT + i;
					qualifiedScreenShotPath = qualifiedScreenShotPath + screenShotPath + "/results/screenshot/"
						+ eventContext.getTestcaseName() + "_step" + stepName + ".png,";
				}
				// removing last unused comma
				qualifiedScreenShotPath = qualifiedScreenShotPath.substring(0, qualifiedScreenShotPath.length() - 1);
			}
			executionDetailsBO.insertExecutionDetails(eventContext, testStep.getStepDescr(),
				singleThreadExecutionBean.getExecutionId(), qualifiedScreenShotPath, totalSteps);
		}
	}
}
