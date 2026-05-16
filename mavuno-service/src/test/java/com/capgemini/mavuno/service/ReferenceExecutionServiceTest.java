package com.capgemini.mavuno.service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.easymock.EasyMock;
import org.easymock.EasyMockSupport;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.driver.DriverCreatorImpl;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.impl.ReferenceExecutionService;
import com.capgemini.ip.mavuno.service.keyword.RefKeyWordExecutionService;
import com.capgemini.ip.mavuno.utilities.ExcelReader;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;

@Ignore
public class ReferenceExecutionServiceTest extends EasyMockSupport {
	private RemoteWebDriver remoteWebDriver;
	private DriverCreator driverCreator;
	private MavunoUtilities mavunoUtilities;
	private ExcelReader excelReader;
	private MavunoWebDriver mavunoWebDriver = new MavunoWebDriver();
	private BatchExecutionBO batchExecutionBO;
	private BaseURLHandler baseURLHandler;
	private ExecutionBean executionBean;
	private SingleThreadExecutionBean singleThreadExecutionBean;
	private TestStep testStep;
	private ReferenceExecutionService refExecutionService;
	private RefKeyWordExecutionService refKeyWordExecutionService;
	private Object[] returnObj = new Object[2];
	private final Map<Integer, List<String>> stepMap = new LinkedHashMap<Integer, List<String>>();
	private final List<String> stepValue = new ArrayList<String>();
	private final List<String> stepValue2 = new ArrayList<String>();

	private List<List<?>> returnObjArray = new ArrayList<List<?>>(2);
	private Execution execution;
	private Batch batch;
	private WaittimeConfigForm waittimeConfigForm;

	@Before
	public void setUp() {
		remoteWebDriver = createMock(RemoteWebDriver.class);
		batchExecutionBO = createMock(BatchExecutionBO.class);
		excelReader = createMock(ExcelReader.class);
		testStep = createMock(TestStep.class);
		driverCreator = createMock(DriverCreatorImpl.class);
		mavunoUtilities = createMock(MavunoUtilitiesImpl.class);
		mavunoWebDriver = createMock(MavunoWebDriver.class);
		baseURLHandler = createMock(BaseURLHandler.class);
		executionBean = new ExecutionBean();
		waittimeConfigForm = new WaittimeConfigForm();
		waittimeConfigForm.setBaseurlWaittime(1);
		singleThreadExecutionBean = new SingleThreadExecutionBean();
		refExecutionService = new ReferenceExecutionService();
		executionBean.setUserName("TestUser1");
		executionBean.setUploadPath("uploadPath");
		executionBean.setHeight(10);
		executionBean.setWidth(15);
		executionBean.setHost("host");
		executionBean.setReferenceBrowser("refChrome");
		executionBean.setReferenceOS("refWindows");
		executionBean.setReferenceBrowserVersion(35);
		executionBean.setUrl("url");
		executionBean.setBatchName("101-batch");
		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
		executionBean.setFormFatcor("100*200");
		executionBean.setWaittimeConfigForm(waittimeConfigForm);
		singleThreadExecutionBean.setTestName("test1");
		singleThreadExecutionBean.setBatchId(101);
		refKeyWordExecutionService = EasyMock.createMock(RefKeyWordExecutionService.class);

		execution = new Execution();
		execution.setExecutionId(1);
		execution.setExeStatus(KeyConstants.EXECUTION_RUNNING);
		batch = new Batch();
		batch.setBatchId(1);
		execution.setBatchTestDetail(batch);


		refExecutionService.setRefKeywordExecutionService(refKeyWordExecutionService);
		refExecutionService.setExcelReader(excelReader);
		refExecutionService.setBaseURLHandler(baseURLHandler);
		refExecutionService.setBatchExecutionBO(batchExecutionBO);
		refExecutionService.setDriverCreatorImpl(driverCreator);
		refExecutionService.setMavunoUtilities(mavunoUtilities);

		stepValue.add("step1");
		stepValue.add("step2");
		stepValue2.add("step2run1");
		stepValue2.add("step2run2");
		stepMap.put(1, stepValue);
		stepMap.put(2, stepValue2);
		returnObj[0] = stepMap;


	}


	@SuppressWarnings("unchecked")
	@Test
	public void testReferenceExecutionService() throws Throwable {

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1, true, "test1")).andReturn(execution);

		EasyMock.expect(batchExecutionBO.updateExecutionStatus(1, KeyConstants.EXECUTION_RUNNING)).andReturn(true);

		/*
		 * EasyMock.expect(
		 * excelReader.buildCommanObjectFromExcelSheet(executionBean
		 * .getUserName(), executionBean.getUploadPath(), "test1", 0,
		 * executionBean, testStepMap,
		 * KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1,
		 * false)).andReturn(testStepMap);
		 */

		EasyMock.expect(
			excelReader.buildExecutionBean(executionBean, executionBean.getUserName(), executionBean.getUploadPath(), "test1", ""))
			.andReturn(executionBean);

		refExecutionService.buildExecutionBean(executionBean, "test1", 1);

		EasyMock.expect(
			driverCreator.getWebDriver(executionBean.getHost(), executionBean.getReferenceBrowser(),
				executionBean.getReferenceOS(), String.valueOf(executionBean.getReferenceBrowserVersion()),
				executionBean.getWidth(), executionBean.getHeight(), execution.getBatchTestDetail().getBatchId(),
				execution.getExecutionId(), 0, "", executionBean.getDeviceList())).andReturn(mavunoWebDriver);

		baseURLHandler.handleEvent(executionBean.getUrl(), mavunoWebDriver, ExecutionOriginatorEnum.MAVUNOEXECUTION, 0, 0);

		EasyMock.expectLastCall();


		mavunoWebDriver.quit();

		EasyMock.expectLastCall();

		EasyMock.expect(
			refKeyWordExecutionService.executeSeries(EasyMock.anyObject(ExecutionBean.class),
				EasyMock.anyObject(MavunoWebDriver.class), EasyMock.anyObject(Map.class), EasyMock.anyString(),
				EasyMock.anyString(), EasyMock.anyObject(SingleThreadExecutionBean.class), EasyMock.anyString(),
				EasyMock.anyObject(Execution.class), false)).andReturn(returnObj);

		EasyMock.expect(batchExecutionBO.updateExecutionStatus(1, KeyConstants.EXECUTION_COMPLETED)).andReturn(true);

		EasyMock.expect(mavunoUtilities.isDrivrSessionValid(mavunoWebDriver)).andReturn(true);

		batchExecutionBO.saveDom(EasyMock.anyObject(StepDOM.class));

		EasyMock.expectLastCall().anyTimes();

		EasyMock.replay(refKeyWordExecutionService, excelReader, testStep, mavunoWebDriver, remoteWebDriver, batchExecutionBO,
			driverCreator, mavunoUtilities);

		returnObj = refExecutionService.referenceExecution(executionBean, "test1", "injscript1", 1, "scrollScript",
			"mavunotest.xls");

		List<String> returnObjAssert = new ArrayList<String>();

		returnObjArray = (List<List<?>>) returnObj[0];

		returnObjAssert = (List<String>) returnObjArray.get(0);

		Assert.assertNotNull(returnObjArray);

		Assert.assertNotNull(returnObjAssert);

		Assert.assertEquals(returnObjAssert.get(0), "TestUser1_101-batch_test1_refWindows_refChrome35_1");

		Assert.assertEquals(returnObjAssert.get(1), "TestUser1_101-batch_test1_refWindows_refChrome35_2");

		EasyMock.verify(refKeyWordExecutionService, excelReader, testStep, mavunoWebDriver, remoteWebDriver, batchExecutionBO,
			driverCreator, mavunoUtilities);


	}
}
