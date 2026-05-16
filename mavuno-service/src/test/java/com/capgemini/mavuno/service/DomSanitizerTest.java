package com.capgemini.mavuno.service;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.easymock.EasyMock;
import org.json.JSONObject;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.BrowserType;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.dom.DomSanitizer;
import com.capgemini.ip.mavuno.service.driver.DriverCreatorImpl;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.WebPageSnap;
import com.capgemini.ip.mavuno.utilities.XPathFinder;

@Ignore
@RunWith(PowerMockRunner.class)
@PrepareForTest({ DomSanitizer.class, ElementBuilder.class, WebPageSnap.class })
public class DomSanitizerTest {

	private DriverCreatorImpl driverCreatorImpl;

	private MavunoWebDriver mavunoWebDriver;

	private WebDriver webDriver;

	private DomSanitizer domSanitizer, domSanitizerSpy;

	private BatchExecutionBO batchExecutionBO;

	private Execution executionObject;

	private BaseURLHandler baseURLHandler;

	private XPathFinder xpathFinder;

	private Element element;

	private final List<String> domJsonList = new ArrayList<String>();

	private Capabilities capabilities;

	private WebPageSnap webPageSnap;

	private File file;

	@Before
	public void setUp() throws Exception {

		driverCreatorImpl = EasyMock.createMock(DriverCreatorImpl.class);

		capabilities = EasyMock.createMock(Capabilities.class);

		mavunoWebDriver = EasyMock.createMock(MavunoWebDriver.class);

		webDriver = EasyMock.createMock(WebDriver.class);

		batchExecutionBO = EasyMock.createMock(BatchExecutionBO.class);

		baseURLHandler = EasyMock.createMock(BaseURLHandler.class);

		xpathFinder = EasyMock.createMock(XPathFinder.class);

		webPageSnap = EasyMock.createMock(WebPageSnap.class);

		file = PowerMock.createMock(File.class);

		element = new Element();

		element.setId("ele-id");

		executionObject = new Execution();

		executionObject.setExecutionId(1);

		executionObject.setExeStatus(KeyConstants.EXECUTION_COMPLETED);

		domSanitizer = new DomSanitizer();

		domSanitizer.setDriverCreatorImpl(driverCreatorImpl);

		domSanitizer.setBaseURLHandler(baseURLHandler);

		domSanitizer.setXpathFinder(xpathFinder);

		domSanitizer.setBatchExecutionBO(batchExecutionBO);

		domSanitizer.setWebPageSnap(webPageSnap);

		domJsonList.add("json1");
	}

	@After
	public void tearDown() throws Exception {

	}

	// @Ignore
	@Test
	public void testDOMSanitizer() throws Throwable {
		EasyMock.expect(batchExecutionBO.updateExecutionStatus(1, KeyConstants.EXECUTION_RUNNING)).andReturn(true);

		EasyMock.expect(batchExecutionBO.getBatchTestScriptDetail(1, true, "stepCount")).andReturn(executionObject);

		EasyMock.expect(driverCreatorImpl.getWebDriver("host", "browser", "os", "version", 10, 20, 1, 1, 0, "",null))
			.andReturn(mavunoWebDriver).times(2);

		domSanitizerSpy = PowerMockito.spy(domSanitizer);

		baseURLHandler.handleEvent("url", mavunoWebDriver, 30, ExecutionOriginatorEnum.MAVUNOEXECUTION);

		EasyMock.expectLastCall().times(2);

		PowerMockito.doNothing().when(domSanitizerSpy, "executeBaseUrl", "url", webDriver, 30);

		PowerMock.expectNew(
			File.class,
			"uploadPath" + File.separator + "userName" + File.separator + "batch_name" + File.separator + "UIResults"
				+ File.separator + "stepCount" + File.separator + "screenshots" + File.separator).andReturn(file);

		EasyMock.expect(file.exists()).andReturn(true);

		EasyMock.expect(xpathFinder.getFinalDom(mavunoWebDriver, "injectionScript", true, null, null, false))
			.andReturn(domJsonList).times(2);

		PowerMockito.mockStatic(ElementBuilder.class);

		PowerMockito.when(ElementBuilder.buildElement("json1")).thenReturn(element);

		mavunoWebDriver.quit();

		EasyMock.expectLastCall().times(1, 3);

		EasyMock.expect(mavunoWebDriver.executeScript(EasyMock.anyString())).andReturn(Object.class).times(1, 3);

		EasyMock.expect(batchExecutionBO.updateExecutionStatus(1, KeyConstants.EXECUTION_COMPLETED)).andReturn(true);

		EasyMock.expect(mavunoWebDriver.getCapabilities()).andReturn(capabilities).times(1, 3);

		EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);

		EasyMock.replay(batchExecutionBO, driverCreatorImpl, mavunoWebDriver, webDriver, baseURLHandler, xpathFinder, capabilities);

		PowerMock.replay(file, File.class);
		final JSONObject jsonObj = domSanitizer.getReferenceDOM("host", "browser", "testName", "url", "30", "os", 10, 20,
			"version", "uploadPath", "userName", "stepCount", "injectionScript", "batch_name", "scroll_script", 1,null);

		Assert.assertNotNull(jsonObj.get("referenceList"));
		// Assert.assertEquals(jsonObj.get("referenceList"), ["json1"]);

		EasyMock.verify(batchExecutionBO, driverCreatorImpl, mavunoWebDriver, webDriver, baseURLHandler, xpathFinder, capabilities);

		PowerMock.verify(file, File.class);
	}
}
