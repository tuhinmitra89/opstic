package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EnterKeyHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class EnterKeyHandlerTest {

    private RemoteWebDriver driver;
    private EnterKeyHandler enterKeyHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();

    @Before
    public void setUp() throws Exception {
        enterKeyHandler = new EnterKeyHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }

    @Test
    public void testHandleEventHappyFlow() throws Exception {
        final EventContext eventContext = createEnterKeyEventContextForNonHappyPath1();
        enterKeyHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Enter key pressed Successfully");
    }

    @Test
    public void testHandleEventNonHappyFlow() throws Exception {
        final EventContext eventContext = createEnterKeyEventContextForNonHappyPath2();
        enterKeyHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to press enter key");
    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.pressenterkey);
        final Boolean isExecutableEvent = enterKeyHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = enterKeyHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext createEnterKeyEventContextForNonHappyPath1() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.pressenterkey);
        eventContext.setKeyWord("pressenterkey");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        return eventContext;
    }


    private EventContext createEnterKeyEventContextForNonHappyPath2() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.pressenterkey);
        eventContext.setKeyWord("pressenterkey");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }

}
