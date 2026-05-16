package com.capgemini.ip.mavuno.service.excelreaderutils;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.capgemini.ip.mavuno.service.bean.executor.BenchmarkExecutionBean;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;

/**
 * The Class ExcelUtilHomeFormBean.
 */
public class ExcelUtilHomeFormBean {

	/**
	 * Instantiates a new excel util home form bean.
	 */
	public ExcelUtilHomeFormBean() {
		this.showExcelDetails = "N";
		this.isMacroInd = "N";
		this.isInBenchmarkFlow = "N";
	}

	/** The excel file. */
	private MultipartFile excelFile;

	/** The test data file. */
	private MultipartFile testDataFile;

	/** The excel sheet obj. */
	private ExcelSheetObj excelSheetObj;

	/** The data sheet obj. */
	private ExcelSheetObj dataSheetObj;

	/** The show excel details. */
	private String showExcelDetails;

	/** The is macro ind. */
	private String isMacroInd;

	/** The excel tab obj. */
	private ExcelTabObj excelTabObj;

	/** The error indicator. */
	private String errorIndicator;

	/** The execution bean. */
	private ExecutionBean executionBean;

	/** The is in benchmark flow. */
	private String isInBenchmarkFlow;

	/** The bench batch name. */
	private String benchBatchName;

	/** The parent referencebatc name. */
	private String parentReferencebatcName;

	/** The benchmark execution bean list. */
	private List<BenchmarkExecutionBean> benchmarkExecutionBeanList;

	/**
	 * Gets the error indicator.
	 *
	 * @return the error indicator
	 */
	public String getErrorIndicator() {
		return errorIndicator;
	}

	/**
	 * Sets the error indicator.
	 *
	 * @param errorIndicator
	 *            the new error indicator
	 */
	public void setErrorIndicator(final String errorIndicator) {
		this.errorIndicator = errorIndicator;
	}

	/**
	 * Gets the checks if is macro ind.
	 *
	 * @return the checks if is macro ind
	 */
	public String getIsMacroInd() {
		return isMacroInd;
	}

	/**
	 * Sets the checks if is macro ind.
	 *
	 * @param isMacroInd
	 *            the new checks if is macro ind
	 */
	public void setIsMacroInd(final String isMacroInd) {
		this.isMacroInd = isMacroInd;
	}

	/**
	 * Gets the show excel details.
	 *
	 * @return the show excel details
	 */
	public String getShowExcelDetails() {
		return showExcelDetails;
	}

	/**
	 * Sets the show excel details.
	 *
	 * @param showExcelDetails
	 *            the new show excel details
	 */
	public void setShowExcelDetails(final String showExcelDetails) {
		this.showExcelDetails = showExcelDetails;
	}

	/**
	 * Gets the excel sheet obj.
	 *
	 * @return the excel sheet obj
	 */
	public ExcelSheetObj getExcelSheetObj() {
		return excelSheetObj;
	}

	/**
	 * Sets the excel sheet obj.
	 *
	 * @param excelSheetObj
	 *            the new excel sheet obj
	 */
	public void setExcelSheetObj(final ExcelSheetObj excelSheetObj) {
		this.excelSheetObj = excelSheetObj;
	}

	/**
	 * Gets the excel file.
	 *
	 * @return the excel file
	 */
	public MultipartFile getExcelFile() {
		return excelFile;
	}

	/**
	 * Sets the excel file.
	 *
	 * @param excelFile
	 *            the new excel file
	 */
	public void setExcelFile(final MultipartFile excelFile) {
		this.excelFile = excelFile;
	}


	/**
	 * Gets the excel tab obj.
	 *
	 * @return the excel tab obj
	 */
	public ExcelTabObj getExcelTabObj() {
		return excelTabObj;
	}

	/**
	 * Sets the excel tab obj.
	 *
	 * @param excelTabObj
	 *            the new excel tab obj
	 */
	public void setExcelTabObj(final ExcelTabObj excelTabObj) {
		this.excelTabObj = excelTabObj;
	}

	/**
	 * Gets the execution bean.
	 *
	 * @return the execution bean
	 */
	public ExecutionBean getExecutionBean() {
		return executionBean;
	}

	/**
	 * Sets the execution bean.
	 *
	 * @param executionBean
	 *            the new execution bean
	 */
	public void setExecutionBean(final ExecutionBean executionBean) {
		this.executionBean = executionBean;
	}

	/**
	 * Gets the checks if is in benchmark flow.
	 *
	 * @return the checks if is in benchmark flow
	 */
	public String getIsInBenchmarkFlow() {
		return isInBenchmarkFlow;
	}

	/**
	 * Sets the checks if is in benchmark flow.
	 *
	 * @param isInBenchmarkFlow
	 *            the new checks if is in benchmark flow
	 */
	public void setIsInBenchmarkFlow(final String isInBenchmarkFlow) {
		this.isInBenchmarkFlow = isInBenchmarkFlow;
	}

	/**
	 * Gets the bench batch name.
	 *
	 * @return the bench batch name
	 */
	public String getBenchBatchName() {
		return benchBatchName;
	}

	/**
	 * Sets the bench batch name.
	 *
	 * @param benchBatchName
	 *            the new bench batch name
	 */
	public void setBenchBatchName(final String benchBatchName) {
		this.benchBatchName = benchBatchName;
	}

	/**
	 * Gets the parent referencebatc name.
	 *
	 * @return the parent referencebatc name
	 */
	public String getParentReferencebatcName() {
		return parentReferencebatcName;
	}

	/**
	 * Sets the parent referencebatc name.
	 *
	 * @param parentReferencebatcName
	 *            the new parent referencebatc name
	 */
	public void setParentReferencebatcName(final String parentReferencebatcName) {
		this.parentReferencebatcName = parentReferencebatcName;
	}

	/**
	 * Gets the benchmark execution bean list.
	 *
	 * @return the benchmark execution bean list
	 */
	public List<BenchmarkExecutionBean> getBenchmarkExecutionBeanList() {
		return benchmarkExecutionBeanList;
	}

	/**
	 * Sets the benchmark execution bean list.
	 *
	 * @param benchmarkExecutionBeanList
	 *            the new benchmark execution bean list
	 */
	public void setBenchmarkExecutionBeanList(final List<BenchmarkExecutionBean> benchmarkExecutionBeanList) {
		this.benchmarkExecutionBeanList = benchmarkExecutionBeanList;
	}

	/**
	 * Gets the test data file.
	 *
	 * @return the test data file
	 */
	public MultipartFile getTestDataFile() {
		return testDataFile;
	}

	/**
	 * Sets the test data file.
	 *
	 * @param testDataFile
	 *            the new test data file
	 */
	public void setTestDataFile(final MultipartFile testDataFile) {
		this.testDataFile = testDataFile;
	}

	/**
	 * Gets the data sheet obj.
	 *
	 * @return the data sheet obj
	 */
	public ExcelSheetObj getDataSheetObj() {
		return dataSheetObj;
	}

	/**
	 * Sets the data sheet obj.
	 *
	 * @param dataSheetObj
	 *            the new data sheet obj
	 */
	public void setDataSheetObj(final ExcelSheetObj dataSheetObj) {
		this.dataSheetObj = dataSheetObj;
	}
}
