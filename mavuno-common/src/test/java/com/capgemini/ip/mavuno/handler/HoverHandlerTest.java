package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Keyboard;
import org.openqa.selenium.interactions.Mouse;
import org.openqa.selenium.interactions.internal.Coordinates;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.HoverHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

@Ignore
public class HoverHandlerTest {

	private MavunoUtilities mavunoUtilities;
	private RemoteWebDriver driver;
	private HoverHandler hoverHandler;
	private MockWebElement webElement;
	private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


	@Before
	public void setUp() throws Exception {
		hoverHandler = new HoverHandler();
		driver = EasyMock.createMock(RemoteWebDriver.class);
		mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
		webElement = new MockWebElement();
		hoverHandler.setMavunoUtilities(mavunoUtilities);

	}

	@After
	public void tearDown() throws Exception {
		// Do Nothing.
	}


	@Test
	public void testHappyPathForHoverHandler() throws Exception {
		final EventContext eventContext = createHoverEventContextForHappyPathUsingXpath();

		EasyMock.expect(driver.getKeyboard()).andReturn(EasyMock.createMock(Keyboard.class));
		EasyMock.expect(driver.getMouse()).andReturn(EasyMock.createMock(Mouse.class));
		webElement.setCoordinates(EasyMock.createMock(Coordinates.class));

		mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));

		EasyMock.expectLastCall();
		EasyMock.replay(driver, mavunoUtilities);

		hoverHandler.handleEvent(eventContext);

		EasyMock.verify(driver, mavunoUtilities);
		Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
		Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Element Hover Successfully Done");

	}


	@Test
	public void testUnHappyPathForHoverHandler() throws Exception {
		final EventContext eventContext = createHoverEventContextForNonHappyPath();
		EasyMock.replay(driver);
		hoverHandler.handleEvent(eventContext);
		EasyMock.verify(driver);
		Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
		Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Element Hover failed");

	}

	@Test
	public void testHappyPathIsExecutableEvent() throws MavunoException {
		final EventContext eventContext = new EventContext();
		eventContext.setEventEnum(EventEnum.hover);
		final Boolean isExecutableEvent = hoverHandler.isExecutableEvent(eventContext);
		Assert.assertNotNull(isExecutableEvent);
		Assert.assertEquals(isExecutableEvent, true);

	}

	@Test
	public void testNonHappyPathIsExecutableEvent() throws MavunoException {
		final EventContext eventContext = new EventContext();
		eventContext.setEventEnum(EventEnum.alert);
		final Boolean isExecutableEvent = hoverHandler.isExecutableEvent(eventContext);
		Assert.assertNotNull(isExecutableEvent);
		Assert.assertEquals(isExecutableEvent, false);

	}

	private EventContext createHoverEventContextForHappyPathUsingXpath() {
		final EventContext eventContext = new EventContext();
		eventContext.setWebDriver(driver);
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.hover);
		eventContext.setKeyWord("hover");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setStep(new Integer(1));
		eventContext.setResultMap(resultMap);
		eventContext.setWebElement(webElement);
		return eventContext;
	}


	private EventContext createHoverEventContextForNonHappyPath() {
		final EventContext eventContext = new EventContext();
		eventContext.setWebDriver(driver);
		eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
		eventContext.setEventEnum(EventEnum.hover);
		eventContext.setKeyWord("hover");
		eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
		eventContext.setSearchBy("xpath");
		eventContext.setStep(new Integer(0));
		eventContext.setResultMap(resultMap);
		eventContext.setWebElement(null);
		return eventContext;
	}


}
