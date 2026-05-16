package com.capgemini.ip.mavuno.recorder.utilities;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.recorder.enums.BrowserNameEnum;
import com.capgemini.ip.mavuno.recorder.execution.bean.ExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.TestStep;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;
import com.sun.codemodel.JClass;
import com.sun.codemodel.JClassAlreadyExistsException;
import com.sun.codemodel.JCodeModel;
import com.sun.codemodel.JConditional;
import com.sun.codemodel.JDefinedClass;
import com.sun.codemodel.JExpr;
import com.sun.codemodel.JExpression;
import com.sun.codemodel.JFieldVar;
import com.sun.codemodel.JInvocation;
import com.sun.codemodel.JMethod;
import com.sun.codemodel.JMod;
import com.sun.codemodel.JStatement;
import com.sun.codemodel.JTryBlock;

/**
 * The Class CreateUnitTestCase.
 */
public class CreateUnitTestCase {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(CreateUnitTestCase.class);

	/**
	 * Generate test.
	 *
	 * @param excelPath
	 *            the excel path
	 * @param testcaseName
	 *            the testcase name
	 * @param saveLocation
	 *            the save location
	 */
	public void generateTest(final String excelPath, final String testcaseName, final String saveLocation) {
		final JCodeModel codeModel = new JCodeModel();
		final ExcelReader er = new ExcelReader();
		Map<Integer, TestStep> testStepMap = new LinkedHashMap<Integer, TestStep>();
		testStepMap = er.buildCommanObjectFromExcelSheet(null, excelPath, testcaseName, 0, null, testStepMap, 9, false);

		final ExecutionBean exeBean = er.buildExecutionBean(excelPath, testcaseName);
		JDefinedClass classToBeCreated = null;

		try {
			classToBeCreated = codeModel._class("comoptik.capgemini.ip.mavuno.testfiles.Test");
		} catch (final JClassAlreadyExistsException e) {
			logger.error(e.getMessage(), e);
		}
		final JClass genericT1 = codeModel.ref(String.class);
		final JClass genericT2 = codeModel.ref(String.class);
		final JClass rawLLclazz = codeModel.ref(HashMap.class);
		final JClass fieldClazz = rawLLclazz.narrow(genericT1, genericT2);
		final JFieldVar driverField = classToBeCreated.field(4, WebDriver.class, "driver");
		final JFieldVar actionField = classToBeCreated.field(4, Actions.class, "action");
		final JFieldVar urlField = classToBeCreated.field(4, String.class, "baseUrl");
		final JFieldVar copyField = classToBeCreated.field(4, fieldClazz, "valueMap");

		generateSetUp(codeModel, classToBeCreated, driverField, urlField, exeBean);
		generateTest(codeModel, classToBeCreated, driverField, urlField, testStepMap, actionField, copyField);
		generateTearDown(codeModel, classToBeCreated, driverField);

		executeMethod(codeModel, classToBeCreated);
		try {
			codeModel.build(new File(saveLocation.substring(0, 1).toUpperCase() + ":"));
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		final File f = new File(saveLocation.substring(0, 1).toUpperCase() + ":"
			+ "//comoptik//capgemini//ip//mavuno//testfiles//Test.java");
		final File f1 = new File(saveLocation + File.separator + testcaseName);
		try {
			FileUtils.copyFile(f, f1);
			delete(new File(saveLocation.substring(0, 1).toUpperCase() + ":" + "//comoptik"));
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}
	}

	/**
	 * Generate test.
	 *
	 * @param codeModel
	 *            the code model
	 * @param classToBeCreated
	 *            the class to be created
	 * @param driverField
	 *            the driver field
	 * @param urlField
	 *            the url field
	 * @param testStepMap
	 *            the test step map
	 * @param actionField
	 *            the action field
	 */
	private void generateTest(final JCodeModel codeModel, final JDefinedClass classToBeCreated, final JFieldVar driverField,
		final JFieldVar urlField, final Map<Integer, TestStep> testStepMap, final JFieldVar actionField, final JFieldVar copyField) {
		boolean iframeFlag = false;
		String xpath = null;
		String framePath = null;
		final JMethod testMethod = classToBeCreated.method(JMod.PRIVATE, codeModel.VOID, "test");
		testMethod._throws(Exception.class);

		final JStatement driverGetAssignment = driverField.invoke("get").arg(urlField);
		testMethod.body().add(driverGetAssignment);
		for (final Map.Entry<Integer, TestStep> entry : testStepMap.entrySet()) {
			final TestStep testStep = entry.getValue();
			if (testStep.getPath().startsWith("IFRAME")) {

				iframeFlag = true;
				final MavunoUtilitiesImpl utl = new MavunoUtilitiesImpl();

				try {
					final String[] formattedXpath = utl.buildXpathForIFrame(testStep.getPath());
					final String[] framePaths = formattedXpath[0].split("mavunoxpathdivider");
					framePath = framePaths[0];
					final String[] xpaths = formattedXpath[1].split("mavunoxpathdivider");
					xpath = xpaths[0];
				} catch (final MavunoException e) {
					logger.error(e.getMessage(), e);
				}
			} else {

				final String[] xpaths = testStep.getPath().split("mavunoxpathdivider");
				xpath = xpaths[0];
			}

			JInvocation elementInvoke;
			JStatement driverActionAssignment;

			final EventEnum eventEnum = Enum.valueOf(EventEnum.class, testStep.getKeyWord().replaceAll("\\s+", ""));
			if (iframeFlag) {
				iframeAttachHandler(codeModel, driverField, testMethod, framePath);
			}

			switch (eventEnum) {
			case entertext:
			case entertextandtab:
			case browse:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke).invoke("sendKeys")
					.arg(testStep.getSearchData());
				testMethod.body().add(driverActionAssignment);
				break;

			case verifytitle:
				final JExpression conditionExpression3 = driverField.invoke("getTitle").invoke("trim");

				final JConditional condition3 = testMethod.body()._if(
					conditionExpression3.invoke("equals").arg(testStep.getSearchData()));
				condition3._then().add(
					codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Title matches")));
				condition3._else().add(
					codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Title does not match")));
				break;

			case click:
			case clickelement:
			case checkbox:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke).invoke("click");
				testMethod.body().add(driverActionAssignment);
				break;

			case select:
			case selectfromdropdown:
				if (testStep.getSearchData().contains("-mavunoselectdivider-") && testStep.getSearchData().length() > 0) {
					elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
					final String[] values = testStep.getSearchData().split("-mavunoselectdivider-");
					final JClass select = codeModel.ref(Select.class);
					driverActionAssignment = JExpr._new(select).arg(driverField.invoke("findElement").arg(elementInvoke))
						.invoke("selectByVisibleText").arg(values[0]);
					testMethod.body().add(driverActionAssignment);
				}
				break;

			case gotochildwindow:
				driverActionAssignment = driverField.invoke("switchTo").invoke("window").arg(driverField.invoke("getWindowHandle"));
				testMethod.body().add(driverActionAssignment);
				break;

			case backtoparent:
				driverActionAssignment = driverField.invoke("switchTo").invoke("close");
				testMethod.body().add(driverActionAssignment);
				driverActionAssignment = driverField.invoke("switchTo").invoke("window").arg(driverField.invoke("getWindowHandle"));
				testMethod.body().add(driverActionAssignment);
				break;

			case executejs:
				final JClass typeCastToThisClass = codeModel.directClass("JavascriptExecutor");
				final JExpression castResult = JExpr.cast(typeCastToThisClass, driverField);
				testMethod.body().add(castResult.invoke("executeScript").arg(testStep.getPath()));
				break;

			case verifyelementpresent:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke);
				final JTryBlock tryBlock = testMethod.body()._try();
				tryBlock.body().add(driverActionAssignment);
				tryBlock.body().add(
					codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Element present")));
				tryBlock._catch(codeModel.ref(Exception.class)).body()
				.add(codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Element not present")));
				break;

			case verifyelementtextpresent:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				final JExpression conditionExpression = driverField.invoke("findElement").arg(elementInvoke).invoke("getText");

				final JConditional condition = testStep.getSearchData().startsWith(KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE)
					&& testStep.getSearchData().endsWith(KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE) ? testMethod.body()._if(
						conditionExpression.invoke("equals").arg(copyField.invoke("get").arg(testStep.getSearchData()))) : testMethod
						.body()._if(conditionExpression.invoke("equals").arg(JExpr.lit(testStep.getSearchData())));
						condition._then()
						.add(codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Text matches")));
						condition._else().add(
							codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Text does not match")));
				break;

			case verifyelementtextcontain:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				final JExpression conditionExpression2 = driverField.invoke("findElement").arg(elementInvoke).invoke("getText");

				final JConditional condition2 = testStep.getSearchData().startsWith(KeyConstants.STARTING_REGEX_FOR_COPIED_VALUE)
					&& testStep.getSearchData().endsWith(KeyConstants.ENDING_REGEX_FOR_COPIED_VALUE) ? testMethod.body()._if(
						conditionExpression2.invoke("contains").arg(copyField.invoke("get").arg(testStep.getSearchData())))
						: testMethod.body()._if(conditionExpression2.invoke("contains").arg(JExpr.lit(testStep.getSearchData())));
						condition2._then().add(
							codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Text contains")));
						condition2._else().add(
							codeModel.ref(System.class).staticRef("out").invoke("println").arg(JExpr.lit("Text does not contain")));
				break;

			case presstabkey:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke).invoke("sendKeys").arg("\uE004");
				testMethod.body().add(driverActionAssignment);
				break;

			case pressenterkey:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke).invoke("sendKeys")
					.arg(JExpr.direct("org.openqa.selenium.Keys.ENTER"));
				testMethod.body().add(driverActionAssignment);
				break;

			case back:
				driverActionAssignment = driverField.invoke("navigate").invoke("back").arg(testStep.getSearchData());
				testMethod.body().add(driverActionAssignment);
				break;

			case hover:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				final JClass action = codeModel.ref(Actions.class);
				driverActionAssignment = JExpr._new(action).arg(driverField);
				testMethod.body().assign(actionField, (JExpression) driverActionAssignment);
				testMethod.body().add(
					actionField.invoke("moveToElement").arg(driverField.invoke("findElement").arg(elementInvoke)).invoke("build")
					.invoke("perform"));
				break;

			case copy:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = copyField.invoke("put").arg(testStep.getSearchData())
					.arg(driverField.invoke("findElement").arg(elementInvoke).invoke("getText"));
				testMethod.body().add(driverActionAssignment);
				break;

			case paste:
				elementInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(xpath);
				driverActionAssignment = driverField.invoke("findElement").arg(elementInvoke).invoke("sendKeys")
					.arg(copyField.invoke("get").arg(testStep.getSearchData()));
				testMethod.body().add(driverActionAssignment);
				break;


			default:
				break;
			}
			if (testStep.getSearchData().contains(KeyConstants.MAVUNO_ALERT_WITH_ELEMENT)) {
				driverActionAssignment = driverField.invoke("switchTo").invoke("alert").invoke("accept");
				testMethod.body().add(driverActionAssignment);
			}
			if (iframeFlag) {
				iframeRemoveHandler(driverField, testMethod);
			}
			if (testStep.getWaitTime() > 0) {
				driverActionAssignment = JExpr.direct("Thread").invoke("sleep").arg(JExpr.lit(testStep.getWaitTime() * 1000));
				testMethod.body().add(driverActionAssignment);
			}
		}
	}

	/**
	 * Generate tear down.
	 *
	 * @param codeModel
	 *            the code model
	 * @param classToBeCreated
	 *            the class to be created
	 * @param driverField
	 *            the driver field
	 */
	private void generateTearDown(final JCodeModel codeModel, final JDefinedClass classToBeCreated, final JFieldVar driverField) {
		final JMethod tearDownMethod = classToBeCreated.method(JMod.PRIVATE, codeModel.VOID, "tearDown");
		final JStatement driverQuitAssignment = driverField.invoke("quit");
		tearDownMethod._throws(Exception.class);
		tearDownMethod.body().add(driverQuitAssignment);
	}

	/**
	 * Generate set up.
	 *
	 * @param codeModel
	 *            the code model
	 * @param classToBeCreated
	 *            the class to be created
	 * @param driverField
	 *            the driver field
	 * @param urlField
	 *            the url field
	 * @param exeBean
	 *            the exe bean
	 */
	private void generateSetUp(final JCodeModel codeModel, final JDefinedClass classToBeCreated, final JFieldVar driverField,
		final JFieldVar urlField, final ExecutionBean exeBean) {
		final JMethod setupMethod = classToBeCreated.method(JMod.PRIVATE, codeModel.VOID, "setUp");

		JExpression driverAssignmentExpression = null;
		JInvocation systemPathInvoke = null;

		final BrowserNameEnum browserNameEnum = BrowserNameEnum.valueOf(exeBean.getReferenceBrowserName().replaceAll("\\s+", ""));
		JClass seleniumDriver;
		switch (browserNameEnum) {
		case IE:
		case InternetExplorer:
			systemPathInvoke = codeModel.ref(System.class).staticInvoke("setProperty").arg("webdriver.ie.driver")
			.arg("enter ie-driver path");
			seleniumDriver = codeModel.ref(InternetExplorerDriver.class);
			driverAssignmentExpression = JExpr._new(seleniumDriver);

			break;
		case Chrome:
		case chrome:
			systemPathInvoke = codeModel.ref(System.class).staticInvoke("setProperty").arg("webdriver.chrome.driver")
			.arg("enter chrome-driver path");
			seleniumDriver = codeModel.ref(ChromeDriver.class);
			driverAssignmentExpression = JExpr._new(seleniumDriver);

			break;
		case Firefox:
		case firefox:
		case FF:
			seleniumDriver = codeModel.ref(FirefoxDriver.class);
			driverAssignmentExpression = JExpr._new(seleniumDriver);

			break;
		default:
			break;
		}
		final JExpression urlAssignmentExpression = JExpr.lit(exeBean.getUrl());
		final JStatement driverTimeAssignment = driverField.invoke("manage").invoke("timeouts").invoke("implicitlyWait")
			.arg(JExpr.lit(30)).arg(JExpr.direct("java.util.concurrent.TimeUnit.SECONDS"));

		if (systemPathInvoke != null) {
			setupMethod.body().add(systemPathInvoke);
		}
		setupMethod._throws(Exception.class);
		setupMethod.body().assign(driverField, driverAssignmentExpression);
		setupMethod.body().assign(urlField, urlAssignmentExpression);
		setupMethod.body().add(driverTimeAssignment);
	}

	/**
	 * Iframe attach handler.
	 *
	 * @param codeModel
	 *            the code model
	 * @param driverField
	 *            the driver field
	 * @param testMethod
	 *            the test method
	 * @param framePath
	 *            the frame path
	 */
	private void iframeAttachHandler(final JCodeModel codeModel, final JFieldVar driverField, final JMethod testMethod,
		final String framePath) {
		final JInvocation iframeInvoke = codeModel.ref(By.class).staticInvoke("xpath").arg(framePath);
		final JInvocation driverIframeActionInvoke = driverField.invoke("findElement").arg(iframeInvoke);
		final JStatement driverIframeSwitchActionAssignment = driverField.invoke("switchTo").invoke("frame")
			.arg(driverIframeActionInvoke);
		testMethod.body().add(driverIframeSwitchActionAssignment);
	}

	/**
	 * Iframe remove handler.
	 *
	 * @param driverField
	 *            the driver field
	 * @param testMethod
	 *            the test method
	 */
	private void iframeRemoveHandler(final JFieldVar driverField, final JMethod testMethod) {
		final JStatement driverIframeSwitchActionAssignment = driverField.invoke("switchTo").invoke("defaultContent");
		testMethod.body().add(driverIframeSwitchActionAssignment);
	}

	/**
	 * Execute method.
	 *
	 * @param codeModel
	 *            the code model
	 * @param classToBeCreated
	 *            the class to be created
	 */
	private void executeMethod(final JCodeModel codeModel, final JDefinedClass classToBeCreated) {
		final JMethod executeMethod = classToBeCreated.method(JMod.PUBLIC, codeModel.VOID, "executeTest");
		executeMethod._throws(Exception.class);
		executeMethod.body().directStatement("setUp();");
		executeMethod.body().directStatement("test();");
		executeMethod.body().directStatement("tearDown();");
	}

	/**
	 * Delete.
	 *
	 * @param file
	 *            the file
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	private void delete(final File file) throws IOException {
		if (file.isDirectory()) {
			if (file.list().length == 0) {
				file.delete();
			} else {
				final String files[] = file.list();
				for (final String temp : files) {
					final File fileDelete = new File(file, temp);
					delete(fileDelete);
				}
				if (file.list().length == 0) {
					file.delete();
				}
			}
		} else {
			file.delete();
		}
	}
}