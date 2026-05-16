package com.capgemini.mavuno.service;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.email.EmailNotificationService;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.impl.FunctionalExecutionService;
import com.capgemini.ip.mavuno.service.execution.impl.ReferenceExecutionService;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.ExecutorFactory;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.ExcelReader;
import com.capgemini.ip.mavuno.utilities.HTMLReportWriter;
import com.google.common.base.Charsets;
import com.google.common.io.Files;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ FunctionalExecutionService.class, Files.class })
public class FunctionalExecutionServiceTest {

	private BatchExecutionBO batchExecutionBO;
	private FunctionalExecutionService functionalExecutionService;
	private ExecutionBean executionBean;
	private ApplicationContextProvider applicationContextProvider;
	private ApplicationContext applicationContext;
	private Resource resource;
	private File file;
	private TestCaseSuit testCaseSuit;
	private ExcelReader excelReader;
	private ReferenceExecutionService referenceExecutionService;
	private ExecutorFactory executorFactory;
	private ThreadPoolTaskExecutor taskExecutor;
	private Executor executor;

	private Files files;
	private Batch batch_killed, batch_initialized;
	private Execution execution;
	List<Execution> testExecutionSet = new ArrayList<Execution>();
	private HTMLReportWriter htmlReportWriter;

	EmailNotificationService emailNotificationService;
	// private WaittimeConfigDAO waittimeConfigDAO;
	// private WaittimeConfig waittimeConfig;
	// private UserDAO userDAO;
	// private User user, adminUser;


	private AsyncResult<String> async, asyncV;
	private Result result;
	private TestStep testStep1;
	private SingleThreadExecutionBean singleThreadExecutionBean;
	private Future<Object> future;

	HashSet<Execution> executionSet = new HashSet<Execution>();
	List<TestCaseSuit> testCaseSuitList = new ArrayList<TestCaseSuit>();
	List<String> testCaseList = new ArrayList<String>();
	Map<Integer, Result> mapInObjResult = new HashMap<Integer, Result>();
	Map<Integer, TestStep> mapInObjStep = new HashMap<Integer, TestStep>();

	List<String> objString = new ArrayList<String>();
	List<List<?>> returnObjList = new ArrayList<List<?>>();
	List<SelectedBrowserOS> browsersExecutionList = new ArrayList<SelectedBrowserOS>();
	HashMap<Integer, TestStep> hashIntTest = new HashMap<Integer, TestStep>();

	Object[] objArray = new Object[3];


	@Before
	public void setUp() throws Exception {

		functionalExecutionService = new FunctionalExecutionService();
		batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
		applicationContextProvider = EasyMock.createMock(ApplicationContextProvider.class);
		applicationContext = EasyMock.createMock(ApplicationContext.class);
		resource = EasyMock.createMock(Resource.class);
		file = EasyMock.createMock(File.class);
		testCaseSuit = EasyMock.createMock(TestCaseSuit.class);
		files = PowerMockito.mock(Files.class);
		htmlReportWriter = EasyMock.createMock(HTMLReportWriter.class);
		async = PowerMock.createMock(AsyncResult.class);
		excelReader = EasyMock.createMock(ExcelReader.class);
		referenceExecutionService = EasyMock.createMock(ReferenceExecutionService.class);
		testStep1 = EasyMock.createMock(TestStep.class);
		// singleThreadExecutionBean =
		// EasyMock.createMock(SingleThreadExecutionBean.class);
		singleThreadExecutionBean = new SingleThreadExecutionBean();
		executor = EasyMock.createMock(Executor.class);
		executorFactory = EasyMock.createMock(ExecutorFactory.class);
		future = EasyMock.createMock(Future.class);
		taskExecutor = EasyMock.createMock(ThreadPoolTaskExecutor.class);
		// userDAO = EasyMock.createMock(UserDAO.class);
		// waittimeConfigDAO = EasyMock.createMock(WaittimeConfigDAO.class);
		emailNotificationService = EasyMock.createMock(EmailNotificationService.class);


		testCaseSuit.setTestCaseName("testCaseName1");
		testCaseSuitList.add(testCaseSuit);

		testCaseList.add("test1");

		execution = new Execution();
		execution.setTestScriptName("1");
		execution.setOs("WINDOWS8");
		execution.setBrowser("CHROME-32");
		execution.setExecutionId(1);
		execution.setExeStatus("NO");
		execution.setRefExeInd(false);
		execution.setTestScriptName("test1");
		testExecutionSet.add(execution);


		executionBean = new ExecutionBean();
		executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
		executionBean.setTestSuitsCaseList(testCaseSuitList);
		executionBean.setTestCaseList(testCaseList);
		executionBean.setUserName("userName");
		executionBean.setUploadPath("uploadPath");

		batch_killed = new Batch();
		batch_initialized = new Batch();

		functionalExecutionService.setBatchExecutionBO(batchExecutionBO);
		functionalExecutionService.setApplicationContextProvider(applicationContextProvider);
		functionalExecutionService.setHtmlReportWriter(htmlReportWriter);
		functionalExecutionService.setExcelReader(excelReader);
		functionalExecutionService.setReferenceExecutionService(referenceExecutionService);
		functionalExecutionService.setExecutorFactory(executorFactory);
		functionalExecutionService.setTaskExecutor(taskExecutor);
		functionalExecutionService.setEmailNotificationService(emailNotificationService);
		// functionalExecutionService.setWaittimeConfigDAO(waittimeConfigDAO);
		// functionalExecutionService.setUserDAO(userDAO);

		result = new Result("Pass", "Successfully Passed");

		/*
		 * user = new User(); adminUser = new User(); adminUser.setId(1L);
		 * waittimeConfig = new WaittimeConfig();
		 * waittimeConfig.setEmailIndicator(true);
		 */

		mapInObjStep.put(1, testStep1);
		mapInObjResult.put(1, result);
		objString.add("abhi");
		returnObjList.add(objString);

		objArray[0] = returnObjList;
		objArray[1] = mapInObjResult;
		objArray[2] = mapInObjStep;

		executionSet.add(execution);
		batch_initialized.setBatchTest(executionSet);

		asyncV = new AsyncResult<String>("Complete");

	}

	@Test
	public void testFunctionalExecutionServiceTestKilledScenario() throws Exception {

		EasyMock.expect(batchExecutionBO.insertBatchDetails(executionBean, executionBean.getExecutorTypeEnum().getValue()))
			.andReturn(1);

		EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext).anyTimes();

		EasyMock.expect(applicationContext.getResource(EasyMock.anyString())).andReturn(resource).anyTimes();

		EasyMock.expect(resource.getFile()).andReturn(file).anyTimes();

		PowerMockito.mockStatic(Files.class);

		PowerMockito.when(files.toString(file, Charsets.UTF_8)).thenReturn("injectionScript");

		EasyMock.expect(file.getAbsolutePath()).andReturn("absolutePath");

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1, true, "test1")).andReturn(execution);

		batch_killed.setBatchStatus("KILLED");

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1)).andReturn(batch_killed).anyTimes();

		EasyMock.expect(batchExecutionBO.getTestScriptList(1)).andReturn(testExecutionSet);

		// user = userDAO.getUserByUsername(executionBean.getUserName());
		// EasyMock.expect(executionBean.getUserName()).andReturn("userName");
		/*
		 * EasyMock.expect(userDAO.getUserByUsername(executionBean.getUserName()
		 * )).andReturn(user);
		 * EasyMock.expect(userDAO.getAdminUser(user)).andReturn(adminUser); //
		 * EasyMock.expect(userDAO.getAdminUser(user).getId()).andReturn(1L);
		 * EasyMock.expect(waittimeConfigDAO.getWaittimeConfig(1L)).andReturn(
		 * waittimeConfig);
		 */emailNotificationService.sendEmail(executionBean);
		EasyMock.expectLastCall();

		htmlReportWriter.buildHtmlChunk(EasyMock.anyString(), EasyMock.anyInt(), EasyMock.anyString(),
			EasyMock.anyObject(ExecutionBean.class), EasyMock.anyObject(List.class));

		EasyMock.expectLastCall();

		PowerMock.expectNew(AsyncResult.class, "Complete").andReturn(asyncV);

		// EasyMock.replay(batchExecutionBO, applicationContextProvider,
		// applicationContext, resource, file, htmlReportWriter,
		// userDAO, waittimeConfigDAO, emailNotificationService);
		EasyMock.replay(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, htmlReportWriter);

		PowerMock.replay(async, AsyncResult.class);

		functionalExecutionService.executeBatchTest(executionBean);

		// EasyMock.verify(batchExecutionBO, applicationContextProvider,
		// applicationContext, resource, file, htmlReportWriter,
		// userDAO, waittimeConfigDAO, emailNotificationService);

		EasyMock.verify(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, htmlReportWriter);

		PowerMock.verify(async, AsyncResult.class);

		Assert.assertNotNull(asyncV);

		Assert.assertEquals(asyncV.get(), "Complete");


	}

	@Test
	public void testFunctionalExecutionServiceTestInitialized() throws Throwable {

		EasyMock.expect(batchExecutionBO.insertBatchDetails(executionBean, executionBean.getExecutorTypeEnum().getValue()))
			.andReturn(1);

		EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext).anyTimes();

		EasyMock.expect(applicationContext.getResource(EasyMock.anyString())).andReturn(resource).anyTimes();

		EasyMock.expect(resource.getFile()).andReturn(file).anyTimes();

		PowerMockito.mockStatic(Files.class);

		PowerMockito.when(files.toString(file, Charsets.UTF_8)).thenReturn("injectionScript");

		EasyMock.expect(file.getAbsolutePath()).andReturn("absolutePath");

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1, true, "test1")).andReturn(execution);

		batch_initialized.setBatchStatus("INITIALIZED");

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1)).andReturn(batch_initialized).anyTimes();

		// executionList
		EasyMock.expect(batchExecutionBO.getExecutionList(1, "test1")).andReturn(testExecutionSet);

		EasyMock.expect(excelReader.buildExecutionBean(executionBean, "userName", "uploadPath", "test1", "")).andReturn(
			executionBean);

		EasyMock.expect(batchExecutionBO.updateStatusForTargetTestScript(1, "test1", "INITIALIZED")).andReturn(true);

		EasyMock.expect(
			referenceExecutionService.referenceExecution(executionBean, "test1", "injectionScript", 1, "injectionScript",
				"mavunotest.xls")).andReturn(objArray);

		EasyMock.expect(referenceExecutionService.buildExecutionBean(executionBean, "test1", 1)).andReturn(
			singleThreadExecutionBean);

		/*
		 * EasyMock.expect(
		 * excelReader.buildCommanObjectFromExcelSheet(EasyMock.anyString(),
		 * EasyMock.anyString(), EasyMock.anyString(), EasyMock.anyInt(),
		 * EasyMock.anyObject(ExecutionBean.class),
		 * EasyMock.anyObject(HashMap.class), EasyMock.anyInt(),
		 * EasyMock.anyBoolean())).andReturn(hashIntTest);
		 */

		EasyMock.expect(
			executorFactory.getExecutor(EasyMock.anyString(), EasyMock.anyObject(SingleThreadExecutionBean.class),
				EasyMock.anyString(), EasyMock.anyString())).andReturn(executor);
		EasyMock.expect(
			batchExecutionBO.updateTestScriptStatus(EasyMock.anyObject(SingleThreadExecutionBean.class), EasyMock.anyString()))
			.andReturn(true);

		EasyMock.expect((Future<Object>) taskExecutor.submit(EasyMock.anyObject(Executor.class))).andReturn(future);

		batchExecutionBO.deleteDom("abhi");
		EasyMock.expectLastCall();

		EasyMock.expect(batchExecutionBO.getTestScriptList(1)).andReturn(testExecutionSet);

		EasyMock.expect(batchExecutionBO.updateBatchTestDetailStatus(1, KeyConstants.EXECUTION_COMPLETED, false)).andReturn(
			"Success");
		htmlReportWriter.buildHtmlChunk(EasyMock.anyString(), EasyMock.anyInt(), EasyMock.anyString(),
			EasyMock.anyObject(ExecutionBean.class), EasyMock.anyObject(List.class));

		EasyMock.expectLastCall();

		/*
		 * EasyMock.expect(userDAO.getUserByUsername(executionBean.getUserName()
		 * )).andReturn(user);
		 * EasyMock.expect(userDAO.getAdminUser(user)).andReturn(adminUser);
		 * EasyMock.expect(waittimeConfigDAO.getWaittimeConfig(1L)).andReturn(
		 * waittimeConfig); // emailNotificationService.sendEmail(1);
		 * EasyMock.expectLastCall();
		 */

		PowerMock.expectNew(AsyncResult.class, "Complete").andReturn(asyncV);

		EasyMock.replay(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, htmlReportWriter,
			excelReader, referenceExecutionService, executorFactory, taskExecutor);

		PowerMock.replay(async, AsyncResult.class);

		functionalExecutionService.executeBatchTest(executionBean);

		EasyMock.verify(batchExecutionBO, applicationContextProvider, applicationContext, resource, file, htmlReportWriter,
			excelReader, referenceExecutionService, executorFactory, taskExecutor);

		PowerMock.verify(async, AsyncResult.class);

		Assert.assertNotNull(asyncV);

		Assert.assertEquals(asyncV.get(), "Complete");


	}
}
