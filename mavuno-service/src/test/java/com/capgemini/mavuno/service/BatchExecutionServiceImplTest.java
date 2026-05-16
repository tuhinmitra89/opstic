package com.capgemini.mavuno.service;

import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

import org.apache.commons.io.FileUtils;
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
import org.springframework.scheduling.annotation.AsyncResult;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.service.execution.impl.BatchExecutionServiceImpl;
import com.capgemini.ip.mavuno.utilities.TestSuiteReader;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ BatchExecutionServiceImpl.class, FileUtils.class, File.class })
public class BatchExecutionServiceImplTest {

	private File sourceFolder;
	private BatchExecutionServiceImpl batchExecutionServiceImpl;
	private ExecutionBean executionBean;
	private Execution execution;
	private BatchExecutionBO batchExecutionBO;
	private Batch batch, batReExecute, batReExecuteFunctional;
	private UIExcelUrlsReader uiExcelUrlsReader;
	private ExecutionService uiExecutionService, functionalExecutionService;
	private TestSuiteReader testSuiteReader;
	private final List<Execution> testExecutionList = new ArrayList<Execution>();
	private final List<TestCaseSuit> testCaseSuitList = new ArrayList<TestCaseSuit>();
	private final List<UITestCaseSuit> uITestCaseSuitList = new ArrayList<UITestCaseSuit>();
	private UITestCaseSuit uiTestCaseSuit;
	private File file1, file2, file5;
	private File[] fileArr;
	private final ArrayList<File> allFiles = new ArrayList<File>();
	private final Future<String> uiReturn = new AsyncResult<String>("Complete");
	private List<UITestCaseSuitHolder> uITestCaseSuitHolderList;


	@Before
	public void setUp() throws Exception {
		sourceFolder = EasyMock.createMock(File.class);
		batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
		uiExcelUrlsReader = EasyMock.createMock(UIExcelUrlsReader.class);
		uiExecutionService = EasyMock.createMock(ExecutionService.class);
		functionalExecutionService = EasyMock.createMock(ExecutionService.class);
		testSuiteReader = EasyMock.createMock(TestSuiteReader.class);

		batchExecutionServiceImpl = new BatchExecutionServiceImpl();
		executionBean = new ExecutionBean();
		execution = new Execution();

		executionBean.setUserName("userName");
		executionBean.setExcel_File_Name("excelFileName");
		executionBean.setBatchName("batchName");
		executionBean.setUploadPath("uploadPath");
		executionBean.setSelectedURLMapKeys("1-url");

		batch = new Batch();
		batReExecute = new Batch();
		batReExecuteFunctional = new Batch();

		execution.setOs("WINDOWS8");
		execution.setBrowser("CHROME-32");
		execution.setExeStatus(KeyConstants.EXECUTION_RUNNING);
		execution.setTestScriptName("1");
		execution.setFormFactor("120x100");
		execution.setRefExeInd(true);
		testExecutionList.add(execution);


		file2 = PowerMock.createMock(File.class);
		file5 = PowerMock.createMock(File.class);

		batch.setBatchType(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);
		batch.setUserName("1");
		batch.setBatchId(1);

		batReExecute.setBatchId(2);
		batReExecute.setBatchActive(true);
		batReExecute.setBatchType(KeyConstants.TEST_SCRIPT_TYPE_UI);

		batReExecuteFunctional.setBatchId(2);
		batReExecuteFunctional.setBatchActive(true);
		batReExecuteFunctional.setBatchType(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL);


		execution.setBatchTestDetail(batReExecute);

		file1 = EasyMock.createMock(File.class);
		allFiles.add(file1);
		fileArr = allFiles.toArray(new File[allFiles.size()]);

		uiTestCaseSuit = new UITestCaseSuit();
		uiTestCaseSuit.setId(1);
		uiTestCaseSuit.setTestDescription("testDesc");
		uiTestCaseSuit.setUrl("url");
		uiTestCaseSuit.setWaitTime("10");

		uITestCaseSuitList.add(uiTestCaseSuit);

		final TestCaseSuit testCaseSuit = new TestCaseSuit();
		testCaseSuit.setTestCaseName("testcasename1");
		testCaseSuitList.add(testCaseSuit);

		batchExecutionServiceImpl.setTestSuiteReader(testSuiteReader);
		batchExecutionServiceImpl.setUiExcelReader(uiExcelUrlsReader);
		batchExecutionServiceImpl.setUiExecutionService(uiExecutionService);
		batchExecutionServiceImpl.setFunctionalExecutionService(functionalExecutionService);


	}

	@Test
	public void testcreateBatch() throws Throwable {

		EasyMock.expect(sourceFolder.listFiles(EasyMock.anyObject(FilenameFilter.class))).andReturn(fileArr);

		EasyMock.expect(file1.isFile()).andReturn(true);

		EasyMock.expect(file1.getName()).andReturn("fileName").anyTimes();

		EasyMock.expect(batchExecutionBO.getBatchName("1", KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL)).andReturn("batchName")
			.anyTimes();

		PowerMock.expectNew(File.class, "uploadPath" + File.separator + "1" + File.separator + "batchName").andReturn(file2);

		PowerMock.expectNew(File.class, "EasyMock for class java.io.File\\fileName").andReturn(file5);

		EasyMock.expect(file2.exists()).andReturn(true);

		EasyMock.replay(batchExecutionBO, sourceFolder, file1);

		PowerMock.replay(file2, File.class);

		PowerMock.replay(file5, File.class);

		PowerMockito.spy(FileUtils.class);

		PowerMockito.doNothing().when(FileUtils.class);

		FileUtils.copyFileToDirectory(file5, file2);

		batchExecutionServiceImpl.createBatch(sourceFolder, executionBean, batchExecutionBO, batch, "uploadPath");

		EasyMock.verify(batchExecutionBO, sourceFolder, file1);

		PowerMock.verify(file2, File.class);

		PowerMock.verify(file5, File.class);

		Assert.assertEquals(executionBean.getBatchName(), "batchName");

		Assert.assertEquals(executionBean.getExcel_File_Name(), "fileName");

	}

	@Test
	public void testReExecuteForUI() throws Throwable {

		EasyMock.expect(batchExecutionBO.getTestScriptList(2)).andReturn(testExecutionList);

		EasyMock.expect(uiExcelUrlsReader.readUrlsTestCaseSuitList("userName", "uploadPath", executionBean)).andReturn(
			uITestCaseSuitHolderList);

		EasyMock.expect(batchExecutionBO.getCompleteExecutionList(2, "1")).andReturn(testExecutionList);

		EasyMock.replay(batchExecutionBO, uiExcelUrlsReader, uiExecutionService);

		batchExecutionServiceImpl.reExecute(batchExecutionBO, batReExecute, executionBean, 2);

		EasyMock.verify(batchExecutionBO, uiExcelUrlsReader, uiExecutionService);

		Assert.assertEquals(executionBean.getReferenceBrowser(), "CHROME");

		Assert.assertEquals(executionBean.getReferenceBrowserVersion(), 32);


	}

	@Test
	public void testReExecuteForFunctional() throws Throwable {

		EasyMock.expect(batchExecutionBO.getTestScriptList(1)).andReturn(testExecutionList);

		EasyMock.expect(batchExecutionBO.getCompleteExecutionList(1, "1")).andReturn(testExecutionList);

		EasyMock.expect(
			testSuiteReader.readTestSuite(executionBean.getUserName(), executionBean.getUploadPath(), executionBean, ""))
			.andReturn(testCaseSuitList);

		EasyMock.replay(batchExecutionBO, testSuiteReader);

		batchExecutionServiceImpl.reExecute(batchExecutionBO, batReExecuteFunctional, executionBean, 1);

		EasyMock.verify(batchExecutionBO, testSuiteReader);

		Assert.assertEquals(executionBean.getUploadPath(), "uploadPath");

		Assert.assertEquals(executionBean.getUserName(), "userName");

	}
}
