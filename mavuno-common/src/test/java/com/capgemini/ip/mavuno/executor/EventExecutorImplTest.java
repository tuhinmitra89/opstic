package com.capgemini.ip.mavuno.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.executor.EventExecutorImpl;
import com.capgemini.ip.mavuno.event.handler.ClickEventHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.EventHandler;
import com.capgemini.ip.mavuno.event.handler.SecurityCertificateHandler;
import com.capgemini.ip.mavuno.event.processor.AlertProcessor;
import com.capgemini.ip.mavuno.event.processor.AlertProcessorImpl;
import com.capgemini.ip.mavuno.event.processor.IFrameProcessor;
import com.capgemini.ip.mavuno.event.processor.IFrameProcessorImpl;
import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessor;
import com.capgemini.ip.mavuno.event.processor.ScreenShotProcessorImpl;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;


@Ignore
public class EventExecutorImplTest {
	private EventExecutorImpl eventExecutorImpl;
	private AlertProcessor alertProcessor;
	private IFrameProcessor iframeProcessor;
	private ClickEventHandler clickEventHandler;
	private ScreenShotProcessor screenShotProcessor;
	private MavunoUtilities mavunoUtilities;
	private WebElement webElement;
	private SecurityCertificateHandler securityCertHandler;
	private RemoteWebDriver driver;

	@Before
	public void setUp() throws Exception {
		eventExecutorImpl = new EventExecutorImpl();
		alertProcessor = EasyMock.createMock(AlertProcessorImpl.class);
		iframeProcessor = EasyMock.createMock(IFrameProcessorImpl.class);
		clickEventHandler = EasyMock.createMock(ClickEventHandler.class);
		screenShotProcessor = EasyMock.createMock(ScreenShotProcessorImpl.class);
		mavunoUtilities = EasyMock.createMock(MavunoUtilitiesImpl.class);
		webElement = EasyMock.createMock(WebElement.class);
		securityCertHandler = EasyMock.createMock(SecurityCertificateHandler.class);
		driver = EasyMock.createMock(RemoteWebDriver.class);


		eventExecutorImpl.setAlertProcessor(alertProcessor);
		eventExecutorImpl.setIframeProcessor(iframeProcessor);
		eventExecutorImpl.setScreenShotProcessor(screenShotProcessor);
		final List<EventHandler> eventHandlers = new ArrayList<EventHandler>();
		eventHandlers.add(clickEventHandler);
		eventExecutorImpl.setEventHandlers(eventHandlers);
		eventExecutorImpl.setMavunoUtilities(mavunoUtilities);
		eventExecutorImpl.setSecurityCertHandler(securityCertHandler);
	}

	@After
	public void tearDown() throws Exception {
		// Do Nothing.
	}

	@Test
	public void testClickEvent() throws Exception {
		final EventContext eventContext = createClickEventContext();
		final String scriptJs = "window.focus();";

		EasyMock.expect(((JavascriptExecutor) driver).executeScript(scriptJs)).andReturn(true);

		iframeProcessor.switchToIFrame(eventContext);
		EasyMock.expectLastCall();

		EasyMock.expect(mavunoUtilities.findElement(eventContext)).andReturn(null);
		EasyMock.expect(mavunoUtilities.findElement(eventContext)).andReturn(webElement);

		EasyMock.expect(clickEventHandler.isExecutableEvent(eventContext)).andReturn(true);
		EasyMock.anyObject(KeyConstants.class);
		EasyMock.expectLastCall();

		mavunoUtilities.delay(0, TimeUnit.SECONDS);
		EasyMock.expectLastCall();

		clickEventHandler.handleEvent(eventContext);
		EasyMock.expectLastCall();

		alertProcessor.process(eventContext);
		EasyMock.expectLastCall();

		iframeProcessor.switchToDefaultContent(eventContext);
		EasyMock.expectLastCall();

		screenShotProcessor.captureScreenShot(eventContext);
		EasyMock.expectLastCall();

		EasyMock.replay(clickEventHandler, alertProcessor, screenShotProcessor, mavunoUtilities);

		eventExecutorImpl.execute(eventContext);

		EasyMock.verify(clickEventHandler, alertProcessor, screenShotProcessor);
	}

	private EventContext createClickEventContext() {
		final EventContext eventContext = new EventContext();
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.click);
		eventContext.setKeyWord("click");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setWebDriver(null);
		return eventContext;
	}

}
