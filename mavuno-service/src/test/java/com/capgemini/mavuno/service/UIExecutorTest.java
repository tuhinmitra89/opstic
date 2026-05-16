package com.capgemini.mavuno.service;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.easymock.EasyMock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.BrowserType;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreator;
import com.capgemini.ip.mavuno.service.driver.DriverCreatorImpl;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.impl.UIExecutor;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;
import com.capgemini.ip.mavuno.utilities.XPathFinder;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ UIExecutor.class, DriverCreatorImpl.class, ElementBuilder.class })
public class UIExecutorTest {
	private SingleThreadExecutionBean singleThreadExecutionBean;
	private Executor executor, powerExecutor;
	private UIExecutor uiExecutor, uiExecutorSpy;
	private BatchExecutionBO batchExecutionBO;
	private Execution executionResult;
	private DriverCreator driverCreatorImpl;
	private MavunoWebDriver driver;
	private BaseURLHandler baseURLHandler;
	private XPathFinder xpathFinder;
	private final List<String> domJsonList = new ArrayList<String>();
	Map<String, Element> compareMap = new HashMap<String, Element>();
	Map<String, Element> compareTextMap = new HashMap<String, Element>();
	private JSONObject jo;
	private JSONArray ja;
	List<String> finalRefPaths = new ArrayList<String>();
	private WebPageSnap webPageSnap;
	private Capabilities capabilities;
	private File file;
	private FileOutputStream fileOutputStream;

	@Before
	public void setUp() throws JSONException {


		batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);
		executionResult = EasyMock.createMock(Execution.class);
		driver = EasyMock.createMock(MavunoWebDriver.class);
		driverCreatorImpl = EasyMock.createMock(DriverCreator.class);
		baseURLHandler = EasyMock.createMock(BaseURLHandler.class);
		xpathFinder = EasyMock.createMock(XPathFinder.class);
		webPageSnap = EasyMock.createMock(WebPageSnap.class);
		capabilities = EasyMock.createMock(Capabilities.class);

		file = PowerMock.createMock(File.class);
		fileOutputStream = PowerMock.createMock(FileOutputStream.class);

		singleThreadExecutionBean = new SingleThreadExecutionBean();
		singleThreadExecutionBean.setUploadPath("uploadPath");
		singleThreadExecutionBean.setUserName("userName");
		singleThreadExecutionBean.setBatchName("userName");
		singleThreadExecutionBean.setExecutionId(1);
		singleThreadExecutionBean.setHost("http://abc.com");
		singleThreadExecutionBean.setBrowser("IE");
		singleThreadExecutionBean.setOs("WINDOWS8");
		singleThreadExecutionBean.setVersion("12");
		singleThreadExecutionBean.setWidth(10);
		singleThreadExecutionBean.setHeight(20);
		singleThreadExecutionBean.setBatchId(1);
		singleThreadExecutionBean.setExecutionId(1);
		singleThreadExecutionBean.setTestName("testName");
		singleThreadExecutionBean.setOs("WINDOWS8");
		singleThreadExecutionBean.setBrowser("Chrome");
		singleThreadExecutionBean.setVersion("32");
		singleThreadExecutionBean.setWaitTime("10");
		singleThreadExecutionBean.setUrl("url");

		finalRefPaths.add("finalRef1");

		uiExecutor = new UIExecutor();
		uiExecutor.setBatchExecutionBO(batchExecutionBO);
		uiExecutor.setSingleThreadExecutionBean(singleThreadExecutionBean);
		uiExecutor.setDriverCreatorImpl(driverCreatorImpl);
		uiExecutor.setReferenceBrowser("Chrome");
		uiExecutor.setReferenceVersion("32");
		uiExecutor.setReferenceOS("WINDOWS8");
		uiExecutor.setBaseURLHandler(baseURLHandler);
		uiExecutor.setxPathFinder(xpathFinder);
		uiExecutor.setInjectionScript("injectionScript");
		uiExecutor.setFinalRefPaths(finalRefPaths);
		uiExecutor.setScrollScript("scroll_script ");
		uiExecutor.setWebPageSnap(webPageSnap);

		domJsonList.add("json1");

		final Element compMapEle = new Element();
		compMapEle.setName("compMapEle");
		compMapEle.setId("1");
		compareMap.put("1", compMapEle);

		final Element compTextMapEle = new Element();
		compTextMapEle.setName("compTextMapEle");
		compTextMapEle.setId("1");
		compareTextMap.put("1", compTextMapEle);

		jo = new JSONObject();
		jo.put("comList", "John");
		jo.put("comList", "Doe");

		ja = new JSONArray();
		ja.put(jo);


	}

	@Test
	public void testUIExecutor() throws Exception {
		EasyMock.expect(batchExecutionBO.getExecution(1)).andReturn(executionResult);
		EasyMock.expect(executionResult.getExeStatus()).andReturn(KeyConstants.EXECUTION_COMPLETED);
		EasyMock.expect(batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_RUNNING))
			.andReturn(true);
		EasyMock.expect(
			driverCreatorImpl.getWebDriver(singleThreadExecutionBean.getHost(), singleThreadExecutionBean.getBrowser(),
				singleThreadExecutionBean.getOs(), singleThreadExecutionBean.getVersion(), singleThreadExecutionBean.getWidth(),
				singleThreadExecutionBean.getHeight(), singleThreadExecutionBean.getBatchId(),
				singleThreadExecutionBean.getExecutionId(), 0, "",null)).andReturn(driver);

		EasyMock.expect(xpathFinder.getFinalDom(driver, "injectionScript", true, null, null, false)).andReturn(domJsonList);

		PowerMockito.mockStatic(ElementBuilder.class);
		PowerMockito.when(ElementBuilder.buildDOMMap(ja)).thenReturn(compareMap);
		PowerMockito.when(ElementBuilder.buildTextMap(ja)).thenReturn(compareTextMap);

		PowerMock.expectNew(
			File.class,
			"uploadPath" + File.separator + "userName" + File.separator + "userName" + File.separator + "UIResults"
				+ File.separator + "null" + File.separator + "screenshots" + File.separator + "").andReturn(file);
		EasyMock.expect(file.exists()).andReturn(true).anyTimes();

		PowerMock
			.expectNew(
				File.class,
				"uploadPath" + File.separator + "userName" + File.separator + "userName" + File.separator + "UIResults"
					+ File.separator + "null" + File.separator + "htmls" + File.separator + "Chrome32_WINDOWS8_1.html")
			.andReturn(file).anyTimes();

		uiExecutorSpy = PowerMockito.spy(uiExecutor);

		PowerMockito.doNothing().when(uiExecutorSpy, "parentDirLoc", file);
		EasyMock.expect(file.getParentFile()).andReturn(file);

		PowerMock.expectNew(FileOutputStream.class, file).andReturn(fileOutputStream).anyTimes();

		fileOutputStream.write(EasyMock.anyObject(byte[].class));
		PowerMock.expectLastCall();

		fileOutputStream.close();
		PowerMock.expectLastCall();

		final String script1 = uiExecutor.getScrollScript() + "return unloadScrollBars();";
		final String script2 = "scroll_script return unloadScrollBars();";
		EasyMock.expect(((JavascriptExecutor) driver).executeScript(script2)).andReturn(Object.class);
		EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);
		EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);
		driver.setReferenceBrowser("Chrome");
		EasyMock.expectLastCall();
		driver.setReferenceBrowserVersion("32");
		EasyMock.expectLastCall();
		driver.setReferenceOS("WINDOWS8");
		EasyMock.expectLastCall();
		driver.quit();
		EasyMock.expectLastCall();
		EasyMock.expect(batchExecutionBO.updateTestScriptStatus(singleThreadExecutionBean, KeyConstants.EXECUTION_COMPLETED))
			.andReturn(true);
		EasyMock.replay(batchExecutionBO, executionResult, driverCreatorImpl, xpathFinder, capabilities, driver);
		PowerMock.replay(file, File.class);
		PowerMock.replay(fileOutputStream, FileOutputStream.class);

		uiExecutor.run();

		EasyMock.verify(batchExecutionBO, executionResult, driverCreatorImpl, xpathFinder, capabilities, driver);
		PowerMock.verify(file, File.class);
		PowerMock.verify(fileOutputStream, FileOutputStream.class);

	}
}
