package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.ExecuteJSHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class ExecuteJSHandlerTest {
    private RemoteWebDriver driver;
    private MockWebElement webElement;
    private ExecuteJSHandler executeJSHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    final String scriptJs = "window.focus();";

    @Before
    public void setUp() throws Exception {
        executeJSHandler = new ExecuteJSHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();

    }

    @Test
    public void testHappyPathForExecuteJSHandler() throws MavunoException {

        final EventContext eventContext = verifyExecuteJSHandlerForHappyPath();

        EasyMock.expect(((JavascriptExecutor) driver).executeScript(scriptJs)).andReturn(true);

        EasyMock.replay(driver);

        executeJSHandler.handleEvent(eventContext);

        EasyMock.verify(driver);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Executed JS successfully.");


    }

    @Test
    public void testNonHappyPathForExecuteJSHandler() throws MavunoException {

        final EventContext eventContext = verifyExecuteJSHandlerForHappyPath();

        EasyMock.expect(((JavascriptExecutor) driver).executeScript(scriptJs)).andReturn(false);

        EasyMock.replay(driver);

        executeJSHandler.handleEvent(eventContext);

        EasyMock.verify(driver);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "JS execution failed.");


    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.executejs);
        final Boolean isExecutableEvent = executeJSHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = executeJSHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }

    private EventContext verifyExecuteJSHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.executejs);
        eventContext.setKeyWord("executejs");
        eventContext.setSearchData("executejs");
        eventContext.setSearchValue("window.focus();");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        webElement.setDisplayed(true);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

}
