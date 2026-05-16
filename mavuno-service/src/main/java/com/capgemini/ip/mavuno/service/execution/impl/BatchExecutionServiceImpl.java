package com.capgemini.ip.mavuno.service.execution.impl;

import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import jxl.read.biff.BiffException;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.SelectedBrowserOS;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.TestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuit;
import com.capgemini.ip.mavuno.service.bean.executor.UITestCaseSuitHolder;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionService;
import com.capgemini.ip.mavuno.service.execution.ExecutionService;
import com.capgemini.ip.mavuno.utilities.TestSuiteReader;
import com.capgemini.ip.mavuno.utilities.UIExcelUrlsReader;


/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
@Service("reRunBatch")
public class BatchExecutionServiceImpl implements BatchExecutionService {

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.service.execution.BatchExecutionService#createBatch
	 * (java.io.File,
	 * com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean,
	 * com.capgemini.ip.mavuno.service.execution.BatchExecutionBO,
	 * com.capgemini.ip.mavuno.persistence.entity.Batch, java.lang.String)
	 */

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(BatchExecutionServiceImpl.class);

	/** The functional execution service. */
	@Autowired
	@Qualifier("functionalExecutionService")
	private ExecutionService functionalExecutionService;

	@Autowired
	private UserService userService;

	/** The ui execution service. */
	@Autowired
	@Qualifier("uiExecutionService")
	private ExecutionService uiExecutionService;

	/** The ui Excel Urls Reader */
	@Autowired
	private UIExcelUrlsReader uiExcelReader;
	/** The test suite Reader */
	@Autowired
	private TestSuiteReader testSuiteReader;

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.service.execution.BatchExecutionService#createBatch
	 * (java.io.File,
	 * com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean,
	 * com.capgemini.ip.mavuno.service.execution.BatchExecutionBO,
	 * com.capgemini.ip.mavuno.persistence.entity.Batch, java.lang.String)
	 */
	@Override
	public ExecutionBean createBatch(final File sourceFolder, final ExecutionBean executionBean,
		final BatchExecutionBO batchExecutionBO, final Batch bat, final String uploadPath) throws IOException {
		// TODO Auto-generated method stub


		final File[] matchingFiles = sourceFolder.listFiles(new FilenameFilter() {
			@Override
			public boolean accept(final File dir, final String name) {
				return name.endsWith(".xls");
			}
		});

		if (matchingFiles[0].isFile()) {
			if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL.equals(bat.getBatchType())) {
				executionBean.setBatchName(batchExecutionBO.getBatchName(bat.getUserName(),
					KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL));
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
			} else if (KeyConstants.TEST_SCRIPT_TYPE_UI.equals(bat.getBatchType())) {
				executionBean.setBatchName(batchExecutionBO.getBatchName(bat.getUserName(), KeyConstants.TEST_SCRIPT_TYPE_UI));
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_UI);
			} else if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI.equals(bat.getBatchType())) {
				executionBean.setBatchName(batchExecutionBO.getBatchName(bat.getUserName(),
					KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI));
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
			} else if (KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK.equals(bat.getBatchType())) {
				executionBean
				.setBatchName(batchExecutionBO.getBatchName(bat.getUserName(), KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK));
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK);
			}
			final File dir = new File(uploadPath + File.separator + bat.getUserName() + File.separator
				+ executionBean.getBatchName());
			if (!dir.exists()) {
				dir.mkdirs();
			}
			// Create the file on specified context param location

			String fileNameCons = "";
			final List<File> excelFileList = Arrays.asList(matchingFiles);
			for (final File fileObject : excelFileList) {
				FileUtils.copyFileToDirectory(new File(sourceFolder + File.separator + fileObject.getName()), dir);
				fileNameCons = fileNameCons + fileObject.getName() + ",";
			}
			executionBean.setExcel_File_Name(fileNameCons);
		}
		return executionBean;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.service.execution.BatchExecutionService#reExecute
	 * (com.capgemini.ip.mavuno.service.execution.BatchExecutionBO,
	 * com.capgemini.ip.mavuno.persistence.entity.Batch,
	 * com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean, int)
	 */
	@Override
	public ExecutionBean reExecute(final BatchExecutionBO batchExecutionBO, final Batch bat, ExecutionBean executionBean,
		final int batchId) throws IOException, JSONException, InterruptedException, BiffException {
		// TODO Auto-generated method stub

		if (KeyConstants.TEST_SCRIPT_TYPE_UI.equals(bat.getBatchType())) {

			final Map<String, Execution> selectedTestCaseMap = new HashMap<String, Execution>();
			final List<String> excelSheetNameList = new ArrayList<String>();
			final List<String> testCaseKeyIdList = new ArrayList<String>();

			final List<String> testCaseListing = new ArrayList<String>();

			final List<Execution> testExecutionSet = batchExecutionBO.getTestScriptList(batchId);
			final Set<String> testCaseSet = new HashSet<String>();
			String testCaseList = "";
			String testCaseKey = "";
			String refbro = null;
			String frmFac = null;

			for (final Execution e : testExecutionSet) {
				testCaseSet.add(e.getTestScriptName());
				if (e.isRefExeInd()) {
					refbro = e.getBrowser();
					frmFac = e.getFormFactor();
					executionBean.setReferenceOS(e.getOs());
					selectedTestCaseMap.put(e.getTestScriptName(), e);
				}
			}

			final String broVer[] = refbro.split("-");
			executionBean.setReferenceBrowser(broVer[0]);
			executionBean.setReferenceBrowserVersion(Integer.parseInt(broVer[1]));

			final String fFactor[] = frmFac.split("x");
			executionBean.setFormFatcor(frmFac);
			executionBean.setWidth(Integer.parseInt(fFactor[0]));
			executionBean.setHeight(Integer.parseInt(fFactor[1]));

			executionBean.setExcelFileNameNew(createExcelFileNameNew(executionBean));
			final List<UITestCaseSuitHolder> uITestCaseSuitHolderList = uiExcelReader.readUrlsTestCaseSuitList(
				executionBean.getUserName(), executionBean.getUploadPath(), executionBean);


			// executionBean.setuITestCaseSuitList(uITestCaseSuitList);
			executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_UI);
			executionBean = buildExecution(testCaseSet, executionBean, batchId, batchExecutionBO);

			final Iterator iterator = selectedTestCaseMap.entrySet().iterator();
			while (iterator.hasNext()) {
				final Map.Entry mapEntry = (Map.Entry) iterator.next();
				final String testCaseString = ((Execution) mapEntry.getValue()).getExcelSheetName() + "---ENS---"
					+ (String) mapEntry.getKey();
				testCaseListing.add(testCaseString);
				excelSheetNameList.add(((Execution) mapEntry.getValue()).getExcelSheetName());
				testCaseKeyIdList.add((String) mapEntry.getKey());
			}

			for (final UITestCaseSuitHolder uiTestCaseHolder : uITestCaseSuitHolderList) {
				for (final UITestCaseSuit uiTestCaseSuitObj : uiTestCaseHolder.getUiTestCaseSuitList()) {
					final String uiTestCaseSuitId = String.valueOf(uiTestCaseSuitObj.getId());
					final String thisExcelSheetName = uiTestCaseHolder.getExcelSheetName();
					if (selectedTestCaseMap.containsKey(uiTestCaseSuitId)) {
						final Execution execution = selectedTestCaseMap.get(uiTestCaseSuitId);
						if (execution.getExcelSheetName().equals(thisExcelSheetName)) {
							final String testCaseKeyVal = thisExcelSheetName + "---ENS---" + uiTestCaseSuitId;
							final String testCaseListVal = thisExcelSheetName + "###" + uiTestCaseSuitObj.getUrl();
							testCaseList = testCaseList + testCaseListVal + ",";
							testCaseKey = testCaseKey + testCaseKeyVal + ",";
						}
					}
				}
			}

			executionBean.setSelectedURLMapValues(testCaseList);
			executionBean.setSelectedURLMapKeys(testCaseKey);
			executionBean.setTestCaseList(testCaseListing);

			final List<UITestCaseSuitHolder> uitestCaseSuitHolderList = uiExcelReader.readUrlsTestCaseSuitList(
				executionBean.getUserName(), executionBean.getUploadPath(), executionBean);
			executionBean.setUiTestCaseSuitHolderList(uitestCaseSuitHolderList);

		} else {
			final List<Execution> executionList = batchExecutionBO.getTestScriptList(batchId);
			final Set<String> testCaseSet = new HashSet<String>();
			final Set<String> excelSheetSet = new HashSet<String>();

			final List<String> testCaseList = new ArrayList<String>();
			final List<String> testCaseListMod = new ArrayList<String>();
			final Map<String, Execution> testCaseExcelMap = new HashMap<String, Execution>();

			final List<String> excelSheetList = new ArrayList<String>();

			for (final Execution e : executionList) {
				testCaseSet.add(e.getTestScriptName());
				excelSheetSet.add(e.getExcelSheetName());
				testCaseExcelMap.put(e.getTestScriptName(), e);
			}
			for (final String cases : testCaseSet) {
				testCaseList.add(cases);
			}

			for (final String excelsSheet : excelSheetSet) {
				excelSheetList.add(excelsSheet);
			}

			for (final String testCaseName : testCaseList) {
				final Execution execution = testCaseExcelMap.get(testCaseName);
				final String testCaseExcelMod = execution.getExcelSheetName() + "---ENS---" + testCaseName;
				testCaseListMod.add(testCaseExcelMod);
			}

			executionBean.setTestCaseList(testCaseListMod);

			executionBean = buildExecution(testCaseSet, executionBean, batchId, batchExecutionBO);

			executionBean = setUdidListOfDevices(executionBean, batchExecutionBO);

			final List<TestCaseSuit> mainTestCaseSuitList = new ArrayList<TestCaseSuit>();
			final List<TestCaseSuitHolder> mainTestCaseSuitHolderList = new ArrayList<TestCaseSuitHolder>();

			for (final String excelSheetName : excelSheetList) {
				final List<TestCaseSuit> testCaseSuitListForThisExcelObj = testSuiteReader.readTestSuite(
					executionBean.getUserName(), executionBean.getUploadPath(), executionBean, excelSheetName);
				final TestCaseSuitHolder testCaseHolder = getTestCaseSuitHolderList(testCaseSuitListForThisExcelObj, excelSheetName);
				mainTestCaseSuitList.addAll(testCaseSuitListForThisExcelObj);
				mainTestCaseSuitHolderList.add(testCaseHolder);
			}

			executionBean.setTestSuitsCaseList(mainTestCaseSuitList);
			executionBean.setTestCaseHolderList(mainTestCaseSuitHolderList);

			if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL.equals(bat.getBatchType())) {
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL);
			} else if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI.equals(bat.getBatchType())) {
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_FUNCTIONAL_UI);
			} else if (KeyConstants.TEST_SCRIPT_TYPE_BENCHMRK.equals(bat.getBatchType())) {
				executionBean.setExecutorTypeEnum(ExecutorTypeEnum.TEST_SCRIPT_TYPE_BENCHMRK);
			}

		}
		return executionBean;
	}

	private ExecutionBean setUdidListOfDevices(final ExecutionBean executionBean, final BatchExecutionBO batchExecutionBO) {

		for (final SelectedBrowserOS selected : executionBean.getExecutionMatrixForEachTest()) {
			final String deviceOS = selected.getOperatingSystem();
			if (selected.getOperatingSystem().contains("-MOBILEDEVICE-")) {
				final String deviceName = deviceOS.split("-MOBILEDEVICE-")[1];
				final String userName = executionBean.getUserName();
				final List<String> udidList = batchExecutionBO.getUdidList(userName, deviceName);
				selected.setUdidListOfDevice(udidList);
			}
		}
		return executionBean;
	}

	private TestCaseSuitHolder getTestCaseSuitHolderList(final List<TestCaseSuit> testCaseSuitList, final String excelSheetName) {
		final TestCaseSuitHolder testCaseSuitHolder = new TestCaseSuitHolder();
		testCaseSuitHolder.setTestCaseSuitList(testCaseSuitList);
		testCaseSuitHolder.setExcelSheet(excelSheetName);
		return testCaseSuitHolder;
	}

	private String createExcelFileNameNew(final ExecutionBean executionBean) {
		String excelFileNameNew = "";
		final String excelFileName = executionBean.getExcelFileName();
		final String excelFileNameArray[] = excelFileName.split(",");
		final List<String> excelFileNameList = Arrays.asList(excelFileNameArray);
		for (final String excelFileNameoObj : excelFileNameList) {
			excelFileNameNew = excelFileNameNew + excelFileNameoObj + ";";
		}
		return excelFileNameNew;
	}

	/**
	 * Builds the execution.
	 *
	 * @param testCaseSet
	 *            the test case set
	 * @param testExecutionSet
	 *            the test execution set
	 * @param executionBean
	 *            the execution bean
	 * @return the execution bean
	 */
	private ExecutionBean buildExecution(final Set<String> testCaseSet, final ExecutionBean executionBean, final int batchId,
		final BatchExecutionBO batchExecutionBO) {
		try {
			final List<Execution> executionList = batchExecutionBO.getCompleteExecutionList(batchId, testCaseSet.iterator().next());
			final List<SelectedBrowserOS> selectedBrowserOSList = new LinkedList<SelectedBrowserOS>();
			final List<Execution> targetExecutionList = new ArrayList<Execution>();

			for (final Execution exe : executionList) {
				if (!exe.isRefExeInd()) {
					targetExecutionList.add(exe);
				}
			}

			for (final Execution exe : targetExecutionList) {
				final SelectedBrowserOS ob = new SelectedBrowserOS();
				final String browser = exe.getBrowser().contains("-") ? exe.getBrowser() : exe.getBrowser() + "-0";
				final String browserVersionArray[] = browser.split("-");
				ob.setSelectedBroswer(browserVersionArray[0]);
				ob.setBroswerVersion(browserVersionArray[1]);
				ob.setOperatingSystem(exe.getOs());
				ob.setUdid(exe.getUdid());
				selectedBrowserOSList.add(ob);
			}
			executionBean.setExecutionMatrixForEachTest(selectedBrowserOSList);
		} catch (final Exception e) {
			logger.error(e.getMessage());
		}
		return executionBean;
	}

	public void setUiExcelReader(final UIExcelUrlsReader uiExcelReader) {
		this.uiExcelReader = uiExcelReader;
	}

	/**
	 * @param uiExecutionService
	 *            the uiExecutionService to set
	 */
	public void setUiExecutionService(final ExecutionService uiExecutionService) {
		this.uiExecutionService = uiExecutionService;
	}

	/**
	 * @param functionalExecutionService
	 *            the functionalExecutionService to set
	 */
	public void setFunctionalExecutionService(final ExecutionService functionalExecutionService) {
		this.functionalExecutionService = functionalExecutionService;
	}

	/**
	 * @param testSuiteReader
	 *            the testSuiteReader to set
	 */
	public void setTestSuiteReader(final TestSuiteReader testSuiteReader) {
		this.testSuiteReader = testSuiteReader;
	}
}
