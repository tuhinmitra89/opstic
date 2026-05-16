package com.capgemini.ip.mavuno.service.bean.executor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.capgemini.ip.mavuno.service.bean.GridMachineVO;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.enums.ExecutorTypeEnum;

/**
 * The Class ExecutionBean.
 *
 * @author tumitra
 */
public class ExecutionBean implements Cloneable {

	/** The execution on perfecto. */
	private boolean executionOnPerfecto;

	/** The host. */
	private String host;

	/** The test case names. */
	private String testCaseNames;

	/** The selected broswer. */
	private String selectedBroswer;

	/** The excel sheet path. */
	private String excelSheetPath;

	/** The url. */
	private String url;

	/** The test suits case list. */
	private List<TestCaseSuit> testSuitsCaseList;

	/** The html chunk. */
	private String htmlChunk;

	/** The selected url map values. */
	private String selectedURLMapValues;

	/** The selected url map keys. */
	private String selectedURLMapKeys;

	/** The ui url map. */
	private HashMap<Integer, String> uiUrlMap;

	/** The reference browser. */
	private String referenceBrowser;

	/** The reference browser version. */
	private int referenceBrowserVersion;

	/** The combined reference browser ver. */
	private String combinedReferenceBrowserVer;

	/** The reference os. */
	private String referenceOS;

	/** The form fatcor. */
	private String formFatcor;

	/** The batch name. */
	private String batchName;

	/** The user name. */
	private String userName;

	/** The upload path. */
	private String uploadPath;

	/** The execution matrix for each test. */
	private List<SelectedBrowserOS> executionMatrixForEachTest;

	/** The test case list. */
	private List<String> testCaseList;

	/** The width. */
	private int width; // Browser width for testing

	/** The height. */
	private int height; // Browser height for testing.

	/** The executor type enum. */
	private ExecutorTypeEnum executorTypeEnum;

	/** The excel file name. */
	private String excelFileName;

	/** The waittime config form. */
	private WaittimeConfigForm waittimeConfigForm;

	/** The is reference execution required. */
	private boolean isReferenceExecutionRequired;

	/** The reference execution required. */
	private String referenceExeRequired;

	/** Alm Test Set Id. */
	private String almTestSetId;

	/** Alm Test Case Id. */
	private String almTestCaseIds;

	/** The test case holder list. */
	private List<TestCaseSuitHolder> testCaseHolderList;

	/** The ui test case suit holder list. */
	private List<UITestCaseSuitHolder> uiTestCaseSuitHolderList;

	/** The is auto execute failed testcases. */
	private boolean isAutoExecuteFailedTestcases;

	/** The str auto execute failed testcases. */
	private String strAutoExecuteFailedTestcases;

	/** The auto execute limit count. */
	private int autoExecuteLimitCount;

	/** The root batch name. */
	private String rootBatchName;

	/** The excel file name new. */
	private String excelFileNameNew;

	/** The create ui test case suit map. */
	private Map<Integer, UITestCaseSuit> createUITestCaseSuitMap;

	/** The device name. */
	private String deviceName;

	/** The reference browser version combo. */
	private String referenceBrowserVersionCombo;

	/** The reference browser version combo list. */
	private List<String> referenceBrowserVersionComboList;

	/** The master reference browser version combo. */
	private String masterReferenceBrowserVersionCombo;

	/** The grid type. */
	private String gridType;

	/** The perfecto device list. */
	private List<DeviceConfigForm> perfectoDeviceList;

	/** The bench mark reference name. */
	private String benchMarkReferenceName;

	/** The has bench mark reference. */
	private boolean hasBenchMarkReference;

	/** The is scheduled for later. */
	private boolean isScheduledForLater;

	/** The str scheduled for later. */
	private String strScheduledForLater;

	/** The scheduled date. */
	private String scheduledDate;

	/** The scheduled hour. */
	private int scheduledHour;

	/** The scheduled min. */
	private int scheduledMin;

	/** The scheduled nano sec. */
	private long scheduledNanoSec;

	/** The grid machine vo list. */
	private List<GridMachineVO> gridMachineVOList;

	/** Folder name of test case. */
	private String testCaseFolderName;

	/** The is alm synced. */
	private String isAlmSynced;

	/** The show alm. */
	private boolean showAlm;

	/** The execute separate test cases. */
	private String executeSeparateTestCases;

	/** The is execute parallel testcases. */
	private boolean isExecuteParallelTestcases;

	/** The str execute parallel testcases. */
	private String strExecuteParallelTestcases;


	/**
	 * Gets the grid type.
	 *
	 * @return the grid type
	 */
	public String getGridType() {
		return gridType;
	}

	/**
	 * Sets the grid type.
	 *
	 * @param gridType
	 *            the new grid type
	 */
	public void setGridType(final String gridType) {
		this.gridType = gridType;
	}

	/** The device list. */
	private List<DeviceConfigForm> deviceList;

	/**
	 * Gets the execution on perfecto.
	 *
	 * @return the execution on perfecto
	 */
	public boolean getExecutionOnPerfecto() {
		return executionOnPerfecto;
	}

	/**
	 * Sets the execution on perfecto.
	 *
	 * @param executionOnPerfecto
	 *            the new execution on perfecto
	 */
	public void setExecutionOnPerfecto(final boolean executionOnPerfecto) {
		this.executionOnPerfecto = executionOnPerfecto;
	}

	/**
	 * Gets the device list.
	 *
	 * @return the device list
	 */
	public List<DeviceConfigForm> getDeviceList() {
		return deviceList;
	}

	/**
	 * Sets the device list.
	 *
	 * @param deviceList
	 *            the new device list
	 */
	public void setDeviceList(final List<DeviceConfigForm> deviceList) {
		this.deviceList = deviceList;
	}

	/**
	 * Gets the creates the ui test case suit map.
	 *
	 * @return the creates the ui test case suit map
	 */
	public Map<Integer, UITestCaseSuit> getCreateUITestCaseSuitMap() {
		return createUITestCaseSuitMap;
	}

	/**
	 * Sets the create ui test case suit map.
	 *
	 * @param createUITestCaseSuitMap
	 *            the create ui test case suit map
	 */
	public void setCreateUITestCaseSuitMap(final Map<Integer, UITestCaseSuit> createUITestCaseSuitMap) {
		this.createUITestCaseSuitMap = createUITestCaseSuitMap;
	}

	/**
	 * Gets the ui test case suit holder list.
	 *
	 * @return the ui test case suit holder list
	 */
	public List<UITestCaseSuitHolder> getUiTestCaseSuitHolderList() {
		return uiTestCaseSuitHolderList;
	}

	/**
	 * Sets the ui test case suit holder list.
	 *
	 * @param uiTestCaseSuitHolderList
	 *            the new ui test case suit holder list
	 */
	public void setUiTestCaseSuitHolderList(final List<UITestCaseSuitHolder> uiTestCaseSuitHolderList) {
		this.uiTestCaseSuitHolderList = uiTestCaseSuitHolderList;
	}

	/**
	 * Gets the test case holder list.
	 *
	 * @return the test case holder list
	 */
	public List<TestCaseSuitHolder> getTestCaseHolderList() {
		return testCaseHolderList;
	}

	/**
	 * Sets the test case holder list.
	 *
	 * @param testCaseHolderList
	 *            the new test case holder list
	 */
	public void setTestCaseHolderList(final List<TestCaseSuitHolder> testCaseHolderList) {
		this.testCaseHolderList = testCaseHolderList;
	}

	/**
	 * Gets the excel file name.
	 *
	 * @return the excelFileName
	 */
	public String getExcelFileName() {
		return this.excelFileName;
	}

	/**
	 * Sets the excel file name.
	 *
	 * @param excelFileName
	 *            the excelFileName to set
	 */
	public void setExcelFileName(final String excelFileName) {
		this.excelFileName = excelFileName;
	}

	/** The batch status. */
	private String batchStatus;

	/** The u i test case suit list. */
	private List<UITestCaseSuit> uITestCaseSuitList;

	/** The o s browser bean list. */
	private List<OSBrowserBean> oSBrowserBeanList;


	/**
	 * Gets the o s browser bean list.
	 *
	 * @return the o s browser bean list
	 */
	public List<OSBrowserBean> getoSBrowserBeanList() {
		return oSBrowserBeanList;
	}

	/**
	 * Sets the o s browser bean list.
	 *
	 * @param oSBrowserBeanList
	 *            the new o s browser bean list
	 */
	public void setoSBrowserBeanList(final List<OSBrowserBean> oSBrowserBeanList) {
		this.oSBrowserBeanList = oSBrowserBeanList;
	}

	/**
	 * Gets the batch status.
	 *
	 * @return the batchStatus
	 */
	public String getBatchStatus() {
		return batchStatus;
	}

	/**
	 * Sets the batch status.
	 *
	 * @param batchStatus
	 *            the batchStatus to set
	 */
	public void setBatchStatus(final String batchStatus) {
		this.batchStatus = batchStatus;
	}

	/**
	 * Gets the reference browser version.
	 *
	 * @return the referenceBrowserVersion
	 */
	public int getReferenceBrowserVersion() {
		return referenceBrowserVersion;
	}

	/**
	 * Sets the reference browser version.
	 *
	 * @param referenceBrowserVersion
	 *            the referenceBrowserVersion to set
	 */
	public void setReferenceBrowserVersion(final int referenceBrowserVersion) {
		this.referenceBrowserVersion = referenceBrowserVersion;
	}

	/**
	 * Gets the combined reference browser ver.
	 *
	 * @return the combinedReferenceBrowserVer
	 */
	public String getCombinedReferenceBrowserVer() {
		return combinedReferenceBrowserVer;
	}

	/**
	 * Sets the combined reference browser ver.
	 *
	 * @param combinedReferenceBrowserVer
	 *            the combinedReferenceBrowserVer to set
	 */
	public void setCombinedReferenceBrowserVer(final String combinedReferenceBrowserVer) {
		this.combinedReferenceBrowserVer = combinedReferenceBrowserVer;
	}

	/**
	 * Gets the width.
	 *
	 * @return the width
	 */
	public int getWidth() {
		return width;
	}

	/**
	 * Sets the width.
	 *
	 * @param width
	 *            the width to set
	 */
	public void setWidth(final int width) {
		this.width = width;
	}

	/**
	 * Gets the height.
	 *
	 * @return the height
	 */
	public int getHeight() {
		return height;
	}

	/**
	 * Sets the height.
	 *
	 * @param height
	 *            the height to set
	 */
	public void setHeight(final int height) {
		this.height = height;
	}

	/**
	 * Gets the user name.
	 *
	 * @return the userName
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * Sets the user name.
	 *
	 * @param userName
	 *            the userName to set
	 */
	public void setUserName(final String userName) {
		this.userName = userName;
	}

	/**
	 * Gets the upload path.
	 *
	 * @return the uploadPath
	 */
	public String getUploadPath() {
		return uploadPath;
	}

	/**
	 * Sets the upload path.
	 *
	 * @param uploadPath
	 *            the uploadPath to set
	 */
	public void setUploadPath(final String uploadPath) {
		this.uploadPath = uploadPath;
	}

	/**
	 * Gets the execution matrix for each test.
	 *
	 * @return the executionMatrixForEachTest
	 */
	public List<SelectedBrowserOS> getExecutionMatrixForEachTest() {
		return executionMatrixForEachTest;
	}

	/**
	 * Sets the execution matrix for each test.
	 *
	 * @param executionMatrixForEachTest
	 *            the executionMatrixForEachTest to set
	 */
	public void setExecutionMatrixForEachTest(final List<SelectedBrowserOS> executionMatrixForEachTest) {
		this.executionMatrixForEachTest = executionMatrixForEachTest;
	}

	/**
	 * Gets the test case list.
	 *
	 * @return the testCaseList
	 */
	public List<String> getTestCaseList() {
		return testCaseList;
	}

	/**
	 * Sets the test case list.
	 *
	 * @param testCaseList
	 *            the testCaseList to set
	 */
	public void setTestCaseList(final List<String> testCaseList) {
		this.testCaseList = testCaseList;
	}

	/**
	 * Gets the batch name.
	 *
	 * @return the batchName
	 */
	public String getBatchName() {
		return batchName;
	}

	/**
	 * Sets the batch name.
	 *
	 * @param batchName
	 *            the batchName to set
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * Gets the form fatcor.
	 *
	 * @return the formFatcor
	 */
	public String getFormFatcor() {
		return formFatcor;
	}

	/**
	 * Sets the form fatcor.
	 *
	 * @param formFatcor
	 *            the formFatcor to set
	 */
	public void setFormFatcor(final String formFatcor) {
		this.formFatcor = formFatcor;
	}

	/**
	 * Gets the reference browser.
	 *
	 * @return the referenceBrowser
	 */
	public String getReferenceBrowser() {
		return referenceBrowser;
	}

	/**
	 * Sets the reference browser.
	 *
	 * @param referenceBrowser
	 *            the referenceBrowser to set
	 */
	public void setReferenceBrowser(final String referenceBrowser) {
		this.referenceBrowser = referenceBrowser;
	}

	/**
	 * Gets the reference os.
	 *
	 * @return the referenceOS
	 */
	public String getReferenceOS() {
		return referenceOS;
	}

	/**
	 * Sets the reference os.
	 *
	 * @param referenceOS
	 *            the referenceOS to set
	 */
	public void setReferenceOS(final String referenceOS) {
		this.referenceOS = referenceOS;
	}

	/**
	 * Gets the ui url map.
	 *
	 * @return the uiUrlMap
	 */
	public HashMap<Integer, String> getUiUrlMap() {
		return uiUrlMap;
	}

	/**
	 * Sets the ui url map.
	 *
	 * @param uiUrlMap
	 *            the uiUrlMap to set
	 */
	public void setUiUrlMap(final HashMap<Integer, String> uiUrlMap) {
		this.uiUrlMap = uiUrlMap;
	}

	/**
	 * Gets the selected url map values.
	 *
	 * @return the selectedURLMapValues
	 */
	public String getSelectedURLMapValues() {
		return selectedURLMapValues;
	}

	/**
	 * Sets the selected url map values.
	 *
	 * @param selectedURLMapValues
	 *            the selectedURLMapValues to set
	 */
	public void setSelectedURLMapValues(final String selectedURLMapValues) {
		this.selectedURLMapValues = selectedURLMapValues;
	}

	/**
	 * Gets the selected url map keys.
	 *
	 * @return the selectedURLMapKeys
	 */
	public String getSelectedURLMapKeys() {
		return selectedURLMapKeys;
	}

	/**
	 * Sets the selected url map keys.
	 *
	 * @param selectedURLMapKeys
	 *            the selectedURLMapKeys to set
	 */
	public void setSelectedURLMapKeys(final String selectedURLMapKeys) {
		this.selectedURLMapKeys = selectedURLMapKeys;
	}

	/**
	 * Gets the html chunk.
	 *
	 * @return the htmlChunk
	 */
	public String getHtmlChunk() {
		return htmlChunk;
	}

	/**
	 * Sets the html chunk.
	 *
	 * @param htmlChunk
	 *            the htmlChunk to set
	 */
	public void setHtmlChunk(final String htmlChunk) {
		this.htmlChunk = htmlChunk;
	}


	/**
	 * Gets the test suits case list.
	 *
	 * @return the testSuitsCaseList
	 */
	public List<TestCaseSuit> getTestSuitsCaseList() {
		return testSuitsCaseList;
	}

	/**
	 * Sets the test suits case list.
	 *
	 * @param testSuitsCaseList
	 *            the testSuitsCaseList to set
	 */
	public void setTestSuitsCaseList(final List<TestCaseSuit> testSuitsCaseList) {
		this.testSuitsCaseList = testSuitsCaseList;
	}

	/**
	 * Gets the excel sheet path.
	 *
	 * @return the excelSheetPath
	 */
	public String getExcelSheetPath() {
		return excelSheetPath;
	}

	/**
	 * Sets the excel sheet path.
	 *
	 * @param excelSheetPath
	 *            the excelSheetPath to set
	 */
	public void setExcelSheetPath(final String excelSheetPath) {
		this.excelSheetPath = excelSheetPath;
	}

	/**
	 * Gets the host.
	 *
	 * @return the host
	 */
	public String getHost() {
		return host;
	}

	/**
	 * Sets the host.
	 *
	 * @param host
	 *            the host to set
	 */
	public void setHost(final String host) {
		this.host = host;
	}

	/**
	 * Gets the test case names.
	 *
	 * @return the testCaseNames
	 */
	public String getTestCaseNames() {
		return testCaseNames;
	}

	/**
	 * Sets the test case names.
	 *
	 * @param testCaseNames
	 *            the testCaseNames to set
	 */
	public void setTestCaseNames(final String testCaseNames) {
		this.testCaseNames = testCaseNames;
	}

	/**
	 * Gets the selected broswer.
	 *
	 * @return the selectedBroswer
	 */
	public String getSelectedBroswer() {
		return selectedBroswer;
	}

	/**
	 * Sets the selected broswer.
	 *
	 * @param selectedBroswer
	 *            the selectedBroswer to set
	 */
	public void setSelectedBroswer(final String selectedBroswer) {
		this.selectedBroswer = selectedBroswer;
	}

	/**
	 * Gets the url.
	 *
	 * @return the url
	 */
	public String getUrl() {
		return url;
	}

	/**
	 * Sets the url.
	 *
	 * @param url
	 *            the url to set
	 */
	public void setUrl(final String url) {
		this.url = url;
	}

	/**
	 * Gets the executor type enum.
	 *
	 * @return the executorTypeEnum
	 */
	public ExecutorTypeEnum getExecutorTypeEnum() {
		return executorTypeEnum;
	}

	/**
	 * Sets the executor type enum.
	 *
	 * @param executorTypeEnum
	 *            the executorTypeEnum to set
	 */
	public void setExecutorTypeEnum(final ExecutorTypeEnum executorTypeEnum) {
		this.executorTypeEnum = executorTypeEnum;
	}

	/**
	 * Gets the excel_ file_ name.
	 *
	 * @return the excel_File_Name
	 */
	public String getExcel_File_Name() {
		return excelFileName;
	}

	/**
	 * Sets the excel_ file_ name.
	 *
	 * @param excelFileName
	 *            the new excel_ file_ name
	 */
	public void setExcel_File_Name(final String excelFileName) {
		this.excelFileName = excelFileName;
	}

	/**
	 * Gets the u i test case suit list.
	 *
	 * @return the uITestCaseSuitList
	 */
	public List<UITestCaseSuit> getuITestCaseSuitList() {
		return uITestCaseSuitList;
	}

	/**
	 * Sets the u i test case suit list.
	 *
	 * @param uITestCaseSuitList
	 *            the uITestCaseSuitList to set
	 */
	public void setuITestCaseSuitList(final List<UITestCaseSuit> uITestCaseSuitList) {
		this.uITestCaseSuitList = uITestCaseSuitList;
	}

	/**
	 * Gets the waittime config form.
	 *
	 * @return the waittime config form
	 */
	public WaittimeConfigForm getWaittimeConfigForm() {
		return waittimeConfigForm;
	}

	/**
	 * Sets the waittime config form.
	 *
	 * @param waittimeConfigForm
	 *            the new waittime config form
	 */
	public void setWaittimeConfigForm(final WaittimeConfigForm waittimeConfigForm) {
		this.waittimeConfigForm = waittimeConfigForm;
	}

	/**
	 * Checks if is reference execution required.
	 *
	 * @return true, if is reference execution required
	 */
	public boolean isReferenceExecutionRequired() {
		return isReferenceExecutionRequired;
	}

	/**
	 * Sets the reference execution required.
	 *
	 * @param isReferenceExecutionRequired
	 *            the new reference execution required
	 */
	public void setReferenceExecutionRequired(final boolean isReferenceExecutionRequired) {
		this.isReferenceExecutionRequired = isReferenceExecutionRequired;
	}

	/**
	 * Gets the reference exe required.
	 *
	 * @return the reference exe required
	 */
	public String getReferenceExeRequired() {
		return referenceExeRequired;
	}

	/**
	 * Sets the reference exe required.
	 *
	 * @param referenceExeRequired
	 *            the new reference exe required
	 */
	public void setReferenceExeRequired(final String referenceExeRequired) {
		this.referenceExeRequired = referenceExeRequired;
	}

	/**
	 * Gets the alm test set id.
	 *
	 * @return the almTestSetId
	 */
	public String getAlmTestSetId() {
		return almTestSetId;
	}

	/**
	 * Sets the alm test set id.
	 *
	 * @param almTestSetId
	 *            the almTestSetId to set
	 */
	public void setAlmTestSetId(final String almTestSetId) {
		this.almTestSetId = almTestSetId;
	}

	/**
	 * Gets the alm test case ids.
	 *
	 * @return the almTestCaseIds
	 */
	public String getAlmTestCaseIds() {
		return almTestCaseIds;
	}

	/**
	 * Sets the alm test case ids.
	 *
	 * @param almTestCaseIds
	 *            the almTestCaseIds to set
	 */
	public void setAlmTestCaseIds(final String almTestCaseIds) {
		this.almTestCaseIds = almTestCaseIds;
	}

	/**
	 * Gets the excel file name new.
	 *
	 * @return the excel file name new
	 */
	public String getExcelFileNameNew() {
		return excelFileNameNew;
	}

	/**
	 * Sets the excel file name new.
	 *
	 * @param excelFileNameNew
	 *            the new excel file name new
	 */
	public void setExcelFileNameNew(final String excelFileNameNew) {
		this.excelFileNameNew = excelFileNameNew;
	}

	/**
	 * Checks if is auto execute failed testcases.
	 *
	 * @return true, if is auto execute failed testcases
	 */
	public boolean isAutoExecuteFailedTestcases() {
		return isAutoExecuteFailedTestcases;
	}

	/**
	 * Sets the auto execute failed testcases.
	 *
	 * @param isAutoExecuteFailedTestcases
	 *            the new auto execute failed testcases
	 */
	public void setAutoExecuteFailedTestcases(final boolean isAutoExecuteFailedTestcases) {
		this.isAutoExecuteFailedTestcases = isAutoExecuteFailedTestcases;
	}

	/**
	 * Gets the str auto execute failed testcases.
	 *
	 * @return the str auto execute failed testcases
	 */
	public String getStrAutoExecuteFailedTestcases() {
		return strAutoExecuteFailedTestcases;
	}

	/**
	 * Sets the str auto execute failed testcases.
	 *
	 * @param strAutoExecuteFailedTestcases
	 *            the new str auto execute failed testcases
	 */
	public void setStrAutoExecuteFailedTestcases(final String strAutoExecuteFailedTestcases) {
		this.strAutoExecuteFailedTestcases = strAutoExecuteFailedTestcases;
	}

	/**
	 * Gets the auto execute limit count.
	 *
	 * @return the auto execute limit count
	 */
	public int getAutoExecuteLimitCount() {
		return autoExecuteLimitCount;
	}

	/**
	 * Sets the auto execute limit count.
	 *
	 * @param autoExecuteLimitCount
	 *            the new auto execute limit count
	 */
	public void setAutoExecuteLimitCount(final int autoExecuteLimitCount) {
		this.autoExecuteLimitCount = autoExecuteLimitCount;
	}

	/**
	 * Gets the root batch name.
	 *
	 * @return the root batch name
	 */
	public String getRootBatchName() {
		return rootBatchName;
	}

	/**
	 * Sets the root batch name.
	 *
	 * @param rootBatchName
	 *            the new root batch name
	 */
	public void setRootBatchName(final String rootBatchName) {
		this.rootBatchName = rootBatchName;
	}

	/**
	 * Gets the device name.
	 *
	 * @return the device name
	 */
	public String getDeviceName() {
		return deviceName;
	}

	/**
	 * Sets the device name.
	 *
	 * @param deviceName
	 *            the new device name
	 */
	public void setDeviceName(final String deviceName) {
		this.deviceName = deviceName;
	}

	/**
	 * Gets the reference browser version combo.
	 *
	 * @return the reference browser version combo
	 */
	public String getReferenceBrowserVersionCombo() {
		return referenceBrowserVersionCombo;
	}

	/**
	 * Sets the reference browser version combo.
	 *
	 * @param referenceBrowserVersionCombo
	 *            the new reference browser version combo
	 */
	public void setReferenceBrowserVersionCombo(final String referenceBrowserVersionCombo) {
		this.referenceBrowserVersionCombo = referenceBrowserVersionCombo;
	}

	/**
	 * Gets the reference browser version combo list.
	 *
	 * @return the reference browser version combo list
	 */
	public List<String> getReferenceBrowserVersionComboList() {
		return referenceBrowserVersionComboList;
	}

	/**
	 * Sets the reference browser version combo list.
	 *
	 * @param referenceBrowserVersionComboList
	 *            the new reference browser version combo list
	 */
	public void setReferenceBrowserVersionComboList(final List<String> referenceBrowserVersionComboList) {
		this.referenceBrowserVersionComboList = referenceBrowserVersionComboList;
	}

	/**
	 * Gets the master reference browser version combo.
	 *
	 * @return the master reference browser version combo
	 */
	public String getMasterReferenceBrowserVersionCombo() {
		return masterReferenceBrowserVersionCombo;
	}

	/**
	 * Sets the master reference browser version combo.
	 *
	 * @param masterReferenceBrowserVersionCombo
	 *            the new master reference browser version combo
	 */
	public void setMasterReferenceBrowserVersionCombo(final String masterReferenceBrowserVersionCombo) {
		this.masterReferenceBrowserVersionCombo = masterReferenceBrowserVersionCombo;
	}

	/**
	 * Gets the perfecto device list.
	 *
	 * @return the perfecto device list
	 */
	public List<DeviceConfigForm> getPerfectoDeviceList() {
		return perfectoDeviceList;
	}

	/**
	 * Sets the perfecto device list.
	 *
	 * @param perfectoDeviceList
	 *            the new perfecto device list
	 */
	public void setPerfectoDeviceList(final List<DeviceConfigForm> perfectoDeviceList) {
		this.perfectoDeviceList = perfectoDeviceList;
	}

	/**
	 * Gets the bench mark reference name.
	 *
	 * @return the bench mark reference name
	 */
	public String getBenchMarkReferenceName() {
		return benchMarkReferenceName;
	}

	/**
	 * Sets the bench mark reference name.
	 *
	 * @param benchMarkReferenceName
	 *            the new bench mark reference name
	 */
	public void setBenchMarkReferenceName(final String benchMarkReferenceName) {
		this.benchMarkReferenceName = benchMarkReferenceName;
	}

	/**
	 * Checks if is checks for bench mark reference.
	 *
	 * @return true, if is checks for bench mark reference
	 */
	public boolean isHasBenchMarkReference() {
		return hasBenchMarkReference;
	}

	/**
	 * Sets the checks for bench mark reference.
	 *
	 * @param hasBenchMarkReference
	 *            the new checks for bench mark reference
	 */
	public void setHasBenchMarkReference(final boolean hasBenchMarkReference) {
		this.hasBenchMarkReference = hasBenchMarkReference;
	}

	/**
	 * Checks if is scheduled for later.
	 *
	 * @return true, if is scheduled for later
	 */
	public boolean isScheduledForLater() {
		return isScheduledForLater;
	}

	/**
	 * Sets the scheduled for later.
	 *
	 * @param isScheduledForLater
	 *            the new scheduled for later
	 */
	public void setScheduledForLater(final boolean isScheduledForLater) {
		this.isScheduledForLater = isScheduledForLater;
	}

	/**
	 * Gets the str scheduled for later.
	 *
	 * @return the str scheduled for later
	 */
	public String getStrScheduledForLater() {
		return strScheduledForLater;
	}

	/**
	 * Sets the str scheduled for later.
	 *
	 * @param strScheduledForLater
	 *            the new str scheduled for later
	 */
	public void setStrScheduledForLater(final String strScheduledForLater) {
		this.strScheduledForLater = strScheduledForLater;
	}

	/**
	 * Gets the scheduled date.
	 *
	 * @return the scheduled date
	 */
	public String getScheduledDate() {
		return scheduledDate;
	}

	/**
	 * Sets the scheduled date.
	 *
	 * @param scheduledDate
	 *            the new scheduled date
	 */
	public void setScheduledDate(final String scheduledDate) {
		this.scheduledDate = scheduledDate;
	}

	/**
	 * Gets the scheduled hour.
	 *
	 * @return the scheduled hour
	 */
	public int getScheduledHour() {
		return scheduledHour;
	}

	/**
	 * Sets the scheduled hour.
	 *
	 * @param scheduledHour
	 *            the new scheduled hour
	 */
	public void setScheduledHour(final int scheduledHour) {
		this.scheduledHour = scheduledHour;
	}

	/**
	 * Gets the scheduled min.
	 *
	 * @return the scheduled min
	 */
	public int getScheduledMin() {
		return scheduledMin;
	}

	/**
	 * Sets the scheduled min.
	 *
	 * @param scheduledMin
	 *            the new scheduled min
	 */
	public void setScheduledMin(final int scheduledMin) {
		this.scheduledMin = scheduledMin;
	}

	/**
	 * Gets the scheduled nano sec.
	 *
	 * @return the scheduled nano sec
	 */
	public long getScheduledNanoSec() {
		return scheduledNanoSec;
	}

	/**
	 * Sets the scheduled nano sec.
	 *
	 * @param scheduledNanoSec
	 *            the new scheduled nano sec
	 */
	public void setScheduledNanoSec(final long scheduledNanoSec) {
		this.scheduledNanoSec = scheduledNanoSec;
	}

	/**
	 * Gets the grid machine vo list.
	 *
	 * @return the grid machine vo list
	 */
	public List<GridMachineVO> getGridMachineVOList() {
		return gridMachineVOList;
	}

	/**
	 * Sets the grid machine vo list.
	 *
	 * @param gridMachineVOList
	 *            the new grid machine vo list
	 */
	public void setGridMachineVOList(final List<GridMachineVO> gridMachineVOList) {
		this.gridMachineVOList = gridMachineVOList;
	}

	/**
	 * Gets the test case folder name.
	 *
	 * @return the test case folder name
	 */
	public String getTestCaseFolderName() {
		return testCaseFolderName;
	}

	/**
	 * Sets the test case folder name.
	 *
	 * @param testCaseFolderName
	 *            the new test case folder name
	 */
	public void setTestCaseFolderName(final String testCaseFolderName) {
		this.testCaseFolderName = testCaseFolderName;
	}

	/**
	 * Gets the checks if is alm synced.
	 *
	 * @return the checks if is alm synced
	 */
	public String getIsAlmSynced() {
		return isAlmSynced;
	}

	/**
	 * Sets the checks if is alm synced.
	 *
	 * @param isAlmSynced
	 *            the new checks if is alm synced
	 */
	public void setIsAlmSynced(final String isAlmSynced) {
		this.isAlmSynced = isAlmSynced;
	}

	/**
	 * Checks if is show alm.
	 *
	 * @return true, if is show alm
	 */
	public boolean isShowAlm() {
		return showAlm;
	}

	/**
	 * Sets the show alm.
	 *
	 * @param showAlm
	 *            the new show alm
	 */
	public void setShowAlm(final boolean showAlm) {
		this.showAlm = showAlm;
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#clone()
	 */
	@Override
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

	/**
	 * Gets the execute separate test cases.
	 *
	 * @return the execute separate test cases
	 */
	public String getExecuteSeparateTestCases() {
		return executeSeparateTestCases;
	}

	/**
	 * Sets the execute separate test cases.
	 *
	 * @param executeSeparateTestCases
	 *            the new execute separate test cases
	 */
	public void setExecuteSeparateTestCases(final String executeSeparateTestCases) {
		this.executeSeparateTestCases = executeSeparateTestCases;
	}

	/**
	 * Checks if is execute parallel testcases.
	 *
	 * @return true, if is execute parallel testcases
	 */
	public boolean isExecuteParallelTestcases() {
		return isExecuteParallelTestcases;
	}

	/**
	 * Sets the execute parallel testcases.
	 *
	 * @param isExecuteParallelTestcases
	 *            the new execute parallel testcases
	 */
	public void setExecuteParallelTestcases(final boolean isExecuteParallelTestcases) {
		this.isExecuteParallelTestcases = isExecuteParallelTestcases;
	}

	/**
	 * Gets the str execute parallel testcases.
	 *
	 * @return the str execute parallel testcases
	 */
	public String getStrExecuteParallelTestcases() {
		return strExecuteParallelTestcases;
	}

	/**
	 * Sets the str execute parallel testcases.
	 *
	 * @param strExecuteParallelTestcases
	 *            the new str execute parallel testcases
	 */
	public void setStrExecuteParallelTestcases(final String strExecuteParallelTestcases) {
		this.strExecuteParallelTestcases = strExecuteParallelTestcases;
	}

}
