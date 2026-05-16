package com.capgemini.ip.mavuno.service.keyword;

import java.util.Map;

import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;

/**
 * The Interface RefKeyWordExecutionService.
 */
public interface RefKeyWordExecutionService {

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
	public Object[] executeSeries(ExecutionBean executionBean, MavunoWebDriver driver, Map<Integer, TestStep> testSteps,
		String testCaseName, String injectionScript, SingleThreadExecutionBean singleTestExecutionBean,
		final String screenShotPath, final Execution execution, final boolean isHeadlessBrowser) throws Throwable;
}
