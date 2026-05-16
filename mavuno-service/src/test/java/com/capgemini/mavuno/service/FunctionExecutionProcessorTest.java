package com.capgemini.mavuno.service;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.remote.BrowserType;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.impl.FunctionalExecutionProcessor;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.impl.FunctionalExecutor;
import com.capgemini.ip.mavuno.service.keyword.KeywordExecutionService;
import com.capgemini.ip.mavuno.utilities.HTMLReportWriter;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ FunctionalExecutionProcessor.class, System.class, File.class, FileOutputStream.class })
public class FunctionExecutionProcessorTest {

	private final Long t = 10L;
	Date date = new Date("22/06/1947");
	private FunctionalExecutionProcessor functionalExecutionProcessor;
	private Executor executor;
	private SingleThreadExecutionBean singleThreadExecutionBean;
	private BatchExecutionBO batchExecutionBO;
	private Execution execution;
	private DriverCreator driverCreatorImpl;
	private MavunoWebDriver driver;
	private BaseURLHandler baseURLHandler;
	private KeywordExecutionService keywordExecutionService;
	private MavunoUtilities mavunoUtilities;
	private HTMLReportWriter htmlReportWriter;
	private FileOutputStream fileOutputStream;
	private File file, htmlFile, parentDir;
	private TestStep teststep;
	private WaittimeConfigForm waittimeConfigForm;

	Map<Integer, Result> stepResult = new HashMap<Integer, Result>();
	Map<Integer, Result> stepResult1 = new HashMap<Integer, Result>();

	Map<Integer, TestStep> testStepMap = new HashMap<Integer, TestStep>();


	@Before
	public void setUp() throws Exception {
		executor = new FunctionalExecutor();
		batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
		baseURLHandler = EasyMock.createMock(BaseURLHandler.class);
		driverCreatorImpl = EasyMock.createMock(DriverCreator.class);
		keywordExecutionService = EasyMock.createMock(KeywordExecutionService.class);
		fileOutputStream = PowerMock.createMock(FileOutputStream.class);
		file = PowerMock.createMock(File.class);
		htmlFile = PowerMock.createMock(File.class);
		parentDir = PowerMock.createMock(File.class);
		waittimeConfigForm = new WaittimeConfigForm();
		waittimeConfigForm.setDriverImplicitWaittime(0);
		waittimeConfigForm.setBaseurlWaittime(0);
		driver = EasyMock.createMock(MavunoWebDriver.class);
		execution = new Execution();
		htmlReportWriter = EasyMock.createMock(HTMLReportWriter.class);
		execution.setExeStatus(KeyConstants.EXECUTION_COMPLETED);
		execution.setExecutionId(1);

		teststep = new TestStep("keyWord", "id", "name", "path", "searchData", 1, "10", "stepDesc", "excelUITest", 1, "Y", "N");
		teststep.setUITest(true);
		testStepMap.put(1, teststep);
		executor.setTestStepMap(testStepMap);
		executor.setWaittimeConfigForm(waittimeConfigForm);
		executor.setInjectionScript("injectionScript");
		executor.setReferenceOS("MAC5");
		executor.setReferenceBrowser("MOZILLA");
		executor.setReferenceVersion("32");
		executor.setResultTemplatePath("resultTemplatePath");

		singleThreadExecutionBean = new SingleThreadExecutionBean();
		singleThreadExecutionBean.setUploadPath("uploadPath");
		singleThreadExecutionBean.setUserName("userName");
		singleThreadExecutionBean.setBatchName("batchName");
		singleThreadExecutionBean.setTestName("testName");
		singleThreadExecutionBean.setOs("WINDOWS8");
		singleThreadExecutionBean.setBrowser("CHROME");
		singleThreadExecutionBean.setVersion("32");
		singleThreadExecutionBean.setExecutionId(1);
		singleThreadExecutionBean.setHost("host");
		singleThreadExecutionBean.setWidth(10);
		singleThreadExecutionBean.setHeight(20);
		singleThreadExecutionBean.setBatchId(1);
		singleThreadExecutionBean.setExecutionId(1);
		singleThreadExecutionBean.setUrl("url");
		singleThreadExecutionBean.setTestScriptType(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
		singleThreadExecutionBean.setTestName("testName");
		singleThreadExecutionBean.setFormFactor("120x100");


		executor.setSingleThreadExecutionBean(singleThreadExecutionBean);

		final Result result = new Result("Pass", "msg");
		stepResult.put(1, result);

		mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);

		functionalExecutionProcessor = new FunctionalExecutionProcessor();
		functionalExecutionProcessor.setExecutor(executor);
		functionalExecutionProcessor.setBatchExecutionBO(batchExecutionBO);
		functionalExecutionProcessor.setDriverCreatorImpl(driverCreatorImpl);
		functionalExecutionProcessor.setBaseURLHandler(baseURLHandler);
		functionalExecutionProcessor.setKeywordExecutionService(keywordExecutionService);
		functionalExecutionProcessor.setMavunoUtilities(mavunoUtilities);
		functionalExecutionProcessor.setHtmlReportWriter(htmlReportWriter);
	}

	@Test
	public void testFunctionalExecutionProcessorWithExecutionStatusError() throws Throwable {

		PowerMockito.mockStatic(System.class);

		PowerMockito.when(System.currentTimeMillis()).thenReturn(t);

		PowerMock.expectNew(Date.class).andReturn(date);

		PowerMock.replay(Date.class);
		EasyMock.expect(batchExecutionBO.getExecution(1)).andReturn(execution);

		EasyMock.expect(batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_RUNNING))
			.andReturn(true);

		driver.setReferenceBrowser("MOZILLA");

		EasyMock.expectLastCall();

		driver.setReferenceBrowserVersion("32");

		EasyMock.expectLastCall();

		driver.setReferenceOS("MAC5");

		EasyMock.expectLastCall();

		baseURLHandler.handleEvent(singleThreadExecutionBean.getUrl(), driver, ExecutionOriginatorEnum.MAVUNOEXECUTION, 0, 0);

		EasyMock.expectLastCall();

		final Capabilities capabilities = EasyMock.createMock(Capabilities.class);

		EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);

		EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);

		EasyMock.expect(
			driverCreatorImpl.getWebDriver(singleThreadExecutionBean.getHost(), singleThreadExecutionBean.getBrowser(),
				singleThreadExecutionBean.getOs(), singleThreadExecutionBean.getVersion(), singleThreadExecutionBean.getWidth(),
				singleThreadExecutionBean.getHeight(), singleThreadExecutionBean.getBatchId(),
				singleThreadExecutionBean.getExecutionId(), 0, "", null)).andReturn(driver);

		final StringBuilder screenShotPath = new StringBuilder();
		screenShotPath.append("uploadPath" + File.separator + "userName" + File.separator + "batchName" + File.separator
			+ "testName" + File.separator + "WINDOWS8_CHROME_32_1");

		EasyMock.expect(
			keywordExecutionService.executeSeries(driver, executor.getTestStepMap(), screenShotPath.toString(), executor
				.getSingleThreadExecutionBean().getTestName(), executor.getInjectionScript(), executor
				.getSingleThreadExecutionBean(), executor.getReferenceOS(), executor.getReferenceBrowser(), executor
				.getReferenceVersion(), true, stepResult1, executor.getWaittimeConfigForm(), false, null, false, false)).andReturn(
			stepResult);

		driver.quit();

		EasyMock.expectLastCall();

		PowerMock.expectNew(
			File.class,
			"uploadPath" + File.separator + "userName" + File.separator + "batchName" + File.separator + "testName"
				+ File.separator + "WINDOWS8_CHROME_32_1" + "/" + "results" + "/" + "screenshot" + File.separator
				+ "testName_step-7.png").andReturn(file);

		EasyMock.expect(file.isFile()).andReturn(true);

		PowerMock.expectNew(
			File.class,
			"uploadPath" + File.separator + "userName" + File.separator + "batchName" + File.separator + "testName"
				+ File.separator + "WINDOWS8_CHROME_32_1" + "/" + "results" + "/" + "uiHTMLs" + File.separator + "step-7.html")
			.andReturn(htmlFile);

		PowerMock.replay(file, File.class);


		EasyMock.expect(htmlFile.getParentFile()).andReturn(parentDir);
		PowerMock.replay(htmlFile, File.class);

		EasyMock.expect(parentDir.exists()).andReturn(false);
		EasyMock.expect(parentDir.mkdirs()).andReturn(true);

		PowerMock.replay(parentDir, File.class);

		PowerMock.expectNew(FileOutputStream.class, htmlFile).andReturn(fileOutputStream);

		fileOutputStream.write(EasyMock.anyObject(byte[].class));
		PowerMock.expectLastCall();

		fileOutputStream.close();
		PowerMock.expectLastCall();

		PowerMock.replay(fileOutputStream, FileOutputStream.class);

		final String htmlReportPath = "uploadPath" + File.separator + "userName" + File.separator + "batchName" + File.separator
			+ "testName" + File.separator + "WINDOWS8_CHROME_32_1" + File.separator + "results";

		htmlReportWriter.writeHTMLReport("uploadPath" + File.separator + "template", htmlReportPath, executor
			.getResultTemplatePath(), stepResult, executor.getTestStepMap(), 10L, 10L, executor.getSingleThreadExecutionBean()
			.getBrowser(), executor.getSingleThreadExecutionBean().getVersion(), executor.getSingleThreadExecutionBean().getOs(),
			"06/10/1948", executor.getSingleThreadExecutionBean().getTestName(), "uploadPath" + File.separator + "userName"
				+ File.separator + "batchName", true, executor.getSingleThreadExecutionBean().getFormFactor(), executor
				.getSingleThreadExecutionBean().getExecutionId(), singleThreadExecutionBean, "");
		EasyMock.expectLastCall();


		EasyMock.expect(
			batchExecutionBO.updateTestScriptStatus(executor.getSingleThreadExecutionBean(), KeyConstants.EXECUTION_COMPLETED))
			.andReturn(true);


		EasyMock.replay(batchExecutionBO, driverCreatorImpl, driver, baseURLHandler, capabilities, keywordExecutionService,
			htmlReportWriter);

		functionalExecutionProcessor.process();

		PowerMock.verify(Date.class);

		EasyMock.verify(batchExecutionBO, driverCreatorImpl, driver, baseURLHandler, capabilities, keywordExecutionService,
			htmlReportWriter);

		PowerMock.verify(file, File.class);
		PowerMock.verify(htmlFile, File.class);
		PowerMock.verify(parentDir, File.class);
		PowerMock.verify(fileOutputStream, FileOutputStream.class);


	}
}
