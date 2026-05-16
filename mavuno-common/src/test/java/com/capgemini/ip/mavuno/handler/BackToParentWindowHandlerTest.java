package com.capgemini.ip.mavuno.handler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.BackToParentWindowHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class BackToParentWindowHandlerTest {

    private RemoteWebDriver driver;
    private BackToParentWindowHandler backToParentWindowHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    @Before
    public void setUp() throws Exception {
        backToParentWindowHandler = new BackToParentWindowHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }


    @Test
    public void testHappyPathForBackToParentWindow() throws Exception {
        final EventContext eventContext = createHappyPathForBackToParentWindow();

        driver.close();
        EasyMock.expectLastCall();

        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        backToParentWindowHandler.handleEvent(eventContext);

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Focus moved to referred window.");

    }


    @Test
    public void testUnHappyPathForBackToParentWindow() throws Exception {
        final EventContext eventContext = createUnHappyPathForBackToParentWindow();

        driver.close();
        EasyMock.expectLastCall();

        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        backToParentWindowHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Could not move to referred window.");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.backtoparent);
        final Boolean isExecutableEvent = backToParentWindowHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = backToParentWindowHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext createHappyPathForBackToParentWindow() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.backtoparent);
        eventContext.setKeyWord("backtoparent");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        eventContext.getPreviousWindow().add("ParentWindow");
        eventContext.getPreviousWindow().add("ChildWindow");
        return eventContext;
    }

    private EventContext createUnHappyPathForBackToParentWindow() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.backtoparent);
        eventContext.setKeyWord("backtoparent");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        return eventContext;
    }

}
