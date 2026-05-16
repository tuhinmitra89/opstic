package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.VerifyElementPresentHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class VerifyElementPresentHandlerTest {
    private RemoteWebDriver driver;
    private VerifyElementPresentHandler verifyElementPresentHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private MockWebElement webElement;

    @Before
    public void setUp() throws Exception {
        verifyElementPresentHandler = new VerifyElementPresentHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }


    @Test
    public void testHappyPathForVerifyElementPresent() throws Exception {
        final EventContext eventContext = verifyElementPresentHandlerForHappyPath();
        verifyElementPresentHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "element present");

    }

    @Test
    public void testUnHappyPathForVerifyElementPresent() throws Exception {
        final EventContext eventContext = verifyElementPresentHandlerForUnHappyPath();
        verifyElementPresentHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "element not present");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.verifyelementpresent);
        final Boolean isExecutableEvent = verifyElementPresentHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = verifyElementPresentHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext verifyElementPresentHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        webElement.setDisplayed(true);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

    private EventContext verifyElementPresentHandlerForUnHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        webElement.setDisplayed(false);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

}
