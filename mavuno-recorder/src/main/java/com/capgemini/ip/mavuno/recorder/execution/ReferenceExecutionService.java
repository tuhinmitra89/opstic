package com.capgemini.ip.mavuno.recorder.execution;

import java.awt.Color;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

import javax.swing.JOptionPane;
import javax.swing.JTextPane;
import javax.swing.text.AttributeSet;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyleContext;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.capgemini.ip.mavuno.event.executor.EventExecutorImpl;
import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.recorder.driver.InstantiateDriver;
import com.capgemini.ip.mavuno.recorder.execution.bean.ExecutionBean;
import com.capgemini.ip.mavuno.recorder.utilities.ExcelReader;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;

// TODO: Auto-generated Javadoc
/**
 * The Class ReferenceExecutionService.
 */
public class ReferenceExecutionService {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ReferenceExecutionService.class);

	/** The driver. */
	private WebDriver driver;

	/** The keyword execution service impl. */
	KeywordExecutionServiceImpl keywordExecutionServiceImpl = null;

	/** The excel reader. */
	ExcelReader excelReader = new ExcelReader();

	/** The base url handler. */
	BaseURLHandler baseURLHandler;

	/**
	 * Instantiates a new reference execution service.
	 */
	@SuppressWarnings("resource")
	public ReferenceExecutionService() {
		
		try{
			final ApplicationContext context = new ClassPathXmlApplicationContext("eventHandlerBeans.xml");
			baseURLHandler = context.getBean(BaseURLHandler.class);
		}catch(Exception e){
			e.printStackTrace();
		}

	}

	/**
	 * Reference execution.
	 *
	 * @param uploadPath
	 *            the upload path
	 * @param testCaseName
	 *            the test case name
	 * @param ieDriver
	 *            the ie driver
	 * @param chromeDriver
	 *            the chrome driver
	 * @param consoleArea
	 *            the console area
	 * @throws Exception
	 *             the exception
	 */
	public void referenceExecution(final String uploadPath, final String testCaseName, final String ieDriver,
		final String chromeDriver, final JTextPane consoleArea) throws Exception {

		if (testCaseName != null) {
			final String[] names = testCaseName.split(",");

			for (final String name : names) {

				final ExecutionBean executionBean = excelReader.buildExecutionBean(uploadPath, name);
				if (executionBean != null && executionBean.getReferenceBrowser() != null && executionBean.getUrl() != null) {
					executeSteps(executionBean, name, consoleArea, ieDriver, chromeDriver);
				} else {
					logger.info(DateUtility.getSystemInfo() + " : Please check your Input Data");
					JOptionPane.showMessageDialog(null, "Please check your Input Data");
				}

			}
		} else {
			final String[] testCases = excelReader.getAllTestCases(uploadPath);
			for (final String cases : testCases) {
				final ExecutionBean executionBean = excelReader.buildExecutionBeanAll(uploadPath, cases);
				executeSteps(executionBean, cases, consoleArea, ieDriver, chromeDriver);
			}
		}
	}

	/**
	 * Append to pane.
	 *
	 * @param tp
	 *            the tp
	 * @param msg
	 *            the msg
	 * @param c
	 *            the c
	 */
	private void appendToPane(final JTextPane tp, final String msg, final Color c) {
		final StyleContext sc = StyleContext.getDefaultStyleContext();
		AttributeSet aset = sc.addAttribute(SimpleAttributeSet.EMPTY, StyleConstants.Foreground, c);

		aset = sc.addAttribute(aset, StyleConstants.FontFamily, "Lucida Console");
		aset = sc.addAttribute(aset, StyleConstants.Alignment, StyleConstants.ALIGN_JUSTIFIED);

		final int len = tp.getDocument().getLength();
		tp.setCaretPosition(len);
		tp.setCharacterAttributes(aset, false);
		tp.replaceSelection(msg);
	}

	/**
	 * Execute steps.
	 *
	 * @param executionBean
	 *            the execution bean
	 * @param name
	 *            the name
	 * @param consoleArea
	 *            the console area
	 * @param ieDriver
	 *            the ie driver
	 * @param chromeDriver
	 *            the chrome driver
	 */
	private void executeSteps(final ExecutionBean executionBean, final String name, final JTextPane consoleArea,
		final String ieDriver, final String chromeDriver) {

		logger.info(DateUtility.getSystemInfo() + " : Started execution for Browser: " + executionBean.getReferenceBrowser()
			+ ", OS: " + executionBean.getReferenceOS() + " Test Case:" + name);
		if (executionBean.getReferenceBrowser().startsWith("Chrome") || executionBean.getReferenceBrowser().startsWith("chrome")) {
			driver = InstantiateDriver.createDriver(executionBean.getReferenceBrowser(), executionBean.getUrl(),
				executionBean.getHeight(), executionBean.getWidth(), executionBean.getReferenceOS(), executionBean.getDeviceName());
		} else if (executionBean.getReferenceBrowser().startsWith("IE")
			|| executionBean.getReferenceBrowser().startsWith("InternetExplorer")) {
			driver = InstantiateDriver.createDriver(executionBean.getReferenceBrowser(), executionBean.getUrl(),
				executionBean.getHeight(), executionBean.getWidth(), executionBean.getReferenceOS(), executionBean.getDeviceName());
		} else {
			driver = InstantiateDriver.createDriver(executionBean.getReferenceBrowser(), executionBean.getUrl(),
				executionBean.getHeight(), executionBean.getWidth(), executionBean.getReferenceOS(), executionBean.getDeviceName());
		}

		final String baseUrl = executionBean.getUrl();
		try {
			baseURLHandler.handleEvent(baseUrl, driver, ExecutionOriginatorEnum.VALIDATION,
				KeyConstants.WAITTIME_FOR_BASEURL_HANDLER_DEFAULT, 0);
		} catch (final Exception exp) {
			logger.error(" Error in Instatiating Driver for " + executionBean.getReferenceBrowser() + " And " + baseUrl
				+ "showing message: Please check your network connection");
			JOptionPane.showMessageDialog(null, "Please check your network connection");
		}
		boolean exceptioFlag = false;
		String exception = "";
		Map<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
		testStepMap = excelReader.buildCommanObjectFromExcelSheet(executionBean.getUserName(), executionBean.getUploadPath(), name,
			0, executionBean, testStepMap, KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + 1, false);
		Map<Integer, Result> stepResult = new LinkedHashMap<Integer, Result>();
		try {
			keywordExecutionServiceImpl = new KeywordExecutionServiceImpl();
			stepResult = keywordExecutionServiceImpl.executeSeries(driver, testStepMap, name, stepResult);
		} catch (final Exception e) {
			exceptioFlag = true;
			exception = e.getMessage() + "\n";
			logger.error(e.getMessage(), e);
		} finally {
			try {
				driver.quit();
				final Iterator<Integer> itr = stepResult.keySet() != null ? stepResult.keySet().iterator() : null;
				appendToPane(consoleArea, "TestCase Name:" + name + "\n", Color.decode("#0000FF"));
				logger.info(DateUtility.getSystemInfo() + " : TestCase Name:" + name);
				if (itr != null) {
					while (itr.hasNext()) {
						final Integer i = itr.next();
						final Result res = stepResult.get(i);
						if ("".equals(testStepMap.get(i).getStepDescr())) {
							writeConsoleMessage(res, consoleArea, testStepMap.get(i).getKeyWord(), i);
						} else {
							writeConsoleMessage(res, consoleArea, testStepMap.get(i).getStepDescr(), i);
						}
					}
				}
				if (exceptioFlag) {
					appendToPane(consoleArea, exception, Color.black);
				}
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
			logger.info(DateUtility.getSystemInfo() + " : Test Case validation process completed");
		}

	}

	/**
	 * Write console message.
	 *
	 * @param res
	 *            the res
	 * @param consoleArea
	 *            the console area
	 * @param stpDesc
	 *            the stp desc
	 * @param i
	 *            the i
	 */
	private void writeConsoleMessage(final Result res, final JTextPane consoleArea, final String stpDesc, final int i) {
		if (res.getStatus().equalsIgnoreCase("Pass")) {
			appendToPane(consoleArea, i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + " | " + res.getStatus() + " | " + stpDesc
				+ " | " + res.getMessage() + "\n", Color.decode("#009933"));
			logger.info(DateUtility.getSystemInfo() + " : " + (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + " | "
				+ res.getStatus() + " | " + stpDesc + " | " + res.getMessage());
		} else {
			appendToPane(consoleArea, i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS + " | " + res.getStatus() + " | " + stpDesc
				+ " | " + res.getMessage() + "\n", Color.RED);
			logger.info(DateUtility.getSystemInfo() + " : " + (i - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + " | "
				+ res.getStatus() + " | " + stpDesc + " | " + res.getMessage());
		}
	}
}
