package com.capgemini.ip.mavuno.service.keyword;

import java.util.Map;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;

/**
 * The Interface KeywordExecutionService.
 */
public interface KeywordExecutionService {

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
	 * @param stepResult
	 *            the step result
	 * @param waittimeConfigForm
	 *            the waittime config form
	 * @return the map
	 * @throws Throwable
	 *             the throwable
	 */
	public Map<Integer, Result> executeSeries(MavunoWebDriver driver, Map<Integer, TestStep> testSteps, String screenShotPath,
		String testCaseName, String injectionScript, SingleThreadExecutionBean singleThreadExecutionBean, String referenceOS,
		String refBrowser, String refBrowserVer, boolean isTestUI, Map<Integer, Result> stepResult,
		WaittimeConfigForm waittimeConfigForm, final boolean isReferenceRequired, final String refPixelComScrnShotPath,
		final boolean isForMobile, final boolean isHeadlessBrowser) throws Throwable;
}
