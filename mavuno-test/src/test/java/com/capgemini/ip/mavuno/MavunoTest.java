package com.capgemini.ip.mavuno;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriverService;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.recorder.execution.KeywordExecutionServiceImpl;
import com.capgemini.ip.mavuno.recorder.execution.bean.ExecutionBean;
import com.capgemini.ip.mavuno.recorder.utilities.ExcelReader;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreatorImpl;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCacheImpl;


public class MavunoTest {

	private final Logger logger = Logger.getLogger(MavunoTest.class);

	private PhantomJSDriverService service;
	private final String osName = System.getProperty("os.name").toLowerCase();
	private final KeywordExecutionServiceImpl keywordExecutionServiceImpl = new KeywordExecutionServiceImpl();
	private final ExcelReader excelReader = new ExcelReader();
	private final String uploadPath = "src/test/resources/testCases/MavunoTest.xls";
	private final String testCaseName = "test1,test2,test3,test4,test5,test7,test8,test9,test10,test11,test12";
	private String phantomJsFilePath = "";

	@Before
	public void setUp() throws Exception {

		org.junit.Assume.assumeTrue(osName.contains("windows"));

		if (osName.contains("windows")) {
			phantomJsFilePath = "src/test/resources/phantomjs/windows/phantomjs-1.9.8.exe";
		} else if (osName.contains("linux")) {
			phantomJsFilePath = "src/test/resources/phantomjs/linux/phantomjs-1.9.8-linux-x86_64.tar";
		}
		service = new PhantomJSDriverService.Builder().usingPhantomJSExecutable(new File(phantomJsFilePath)).usingAnyFreePort()
			.build();
		service.start();
	}

	@After
	public void tearDown() throws Exception {
		if (service != null) {
			service.stop();
		}
	}

	@Test
	public void testUsingPhantomeJs() throws IOException, URISyntaxException, MavunoException, JSONException {
		final String[] names = testCaseName.split(",");
		logger.info("Selected TestCases :");
		for (final String name : names) {
			logger.info("\n" + name);
		}
		for (final String name : names) {
			logger.info("Execution starts for TestCase : " + name);
			executeTestSteps(name);
			logger.info("Execution completed for TestCase : " + name);
		}
	}

	private void executeTestSteps(final String name) throws IOException, JSONException, MavunoException {

		final ExecutionBean executionBean = excelReader.buildExecutionBean(uploadPath, name);
		final Execution execution = new Execution();
		execution.setExecutionId(1);

		final Batch batch = new Batch();
		batch.setBatchId(1);
		execution.setBatchTestDetail(batch);

		logger.info("Creating Driver with Capabilities - \nBrowserName : " + executionBean.getReferenceBrowserName()
			+ "\nBrowserVersion : " + String.valueOf(executionBean.getReferenceBrowserVersion()) + "\nOS : "
			+ executionBean.getReferenceOS() + "\nFormFactor : " + executionBean.getWidth() + "x" + executionBean.getHeight());

		final DriverCreatorImpl driverCreator = new DriverCreatorImpl();
		driverCreator.setDriverInstanceCache(new DriverInstanceCacheImpl());
		final WebDriver driver = driverCreator.getWebDriver(service.getUrl().toString(), executionBean.getReferenceBrowserName(),
			executionBean.getReferenceOS(), String.valueOf(executionBean.getReferenceBrowserVersion()), executionBean.getWidth(),
			executionBean.getHeight(), execution.getBatchTestDetail().getBatchId(), execution.getExecutionId(),
			KeyConstants.DEFAULT_IMPLICIT_WAITTIME_FOR_DRIVER, "",null);

		logger.info("Driver Created with Capabilities - \nBrowserName : " + executionBean.getReferenceBrowserName()
			+ "\nBrowserVersion : " + String.valueOf(executionBean.getReferenceBrowserVersion()) + "\nOS : "
			+ executionBean.getReferenceOS() + "\nFormFactor : " + executionBean.getWidth() + "x" + executionBean.getHeight());
		final String baseUrl = executionBean.getUrl();
		logger.info("Opening " + baseUrl);
		driver.get(baseUrl);
		logger.info(baseUrl + " opened.");
		Map<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
		logger.info("Buiding TeststepMap for Testcase : " + name);
		testStepMap = excelReader.buildCommanObjectFromExcelSheet(executionBean.getUserName(), executionBean.getUploadPath(), name,
			0, executionBean, testStepMap, KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1, false);
		logger.info("TeststepMap Built for Testcase : " + name);
		logger.info("TestStep Execution starts for TestCase : " + name);
		Map<Integer, Result> stepResult = new LinkedHashMap<Integer, Result>();
		stepResult = keywordExecutionServiceImpl.executeSeries(driver, testStepMap, name, stepResult);
		logger.info("TestStep Execution completed for TestCase : " + name);
		logger.info("Printing Execution Step Results starts for TestCase : " + name);
		System.out.println("Printing Execution Step Results starts for TestCase : " + name);
		final Iterator<Integer> itr = stepResult.keySet() != null ? stepResult.keySet().iterator() : null;
		if (itr != null) {
			while (itr.hasNext()) {
				final Integer i = itr.next();
				final Result res = stepResult.get(i);
				logger.info(res.getStatus() + ":" + res.getMessage());
				System.out.println(res.getStatus() + ":" + res.getMessage());
				assertEquals("Pass", res.getStatus());
			}
		}
		logger.info("Printing Execution Step Results completed for TestCase : " + name);
		System.out.println("Printing Execution Step Results completed for TestCase : " + name);
	}

}
