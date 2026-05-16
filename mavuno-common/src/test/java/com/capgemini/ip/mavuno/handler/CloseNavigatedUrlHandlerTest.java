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

import com.capgemini.ip.mavuno.event.handler.CloseNavigatedUrlHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class CloseNavigatedUrlHandlerTest {

    private RemoteWebDriver driver;
    private CloseNavigatedUrlHandler closeNavigatedUrlHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    @Before
    public void setUp() throws Exception {
        closeNavigatedUrlHandler = new CloseNavigatedUrlHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }


    @Test
    public void testHappyPathForCloseNavigatedUrlHandler() throws Exception {
        final EventContext eventContext = createHappyPathForCloseNavigatedUrlHandler();

        driver.close();
        EasyMock.expectLastCall();

        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        closeNavigatedUrlHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Focus moved to referred window.");

    }


    @Test
    public void testUnHappyPathForCloseNavigatedUrlHandler() throws Exception {
        final EventContext eventContext = createUnHappyPathForCloseNavigatedUrlHandler();

        driver.close();
        EasyMock.expectLastCall();

        EasyMock.expect(driver.switchTo()).andReturn(EasyMock.createMock(TargetLocator.class));

        EasyMock.replay(driver);

        closeNavigatedUrlHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Could not move to referred window.");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.closenavigatedurl);
        final Boolean isExecutableEvent = closeNavigatedUrlHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = closeNavigatedUrlHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }


    private EventContext createHappyPathForCloseNavigatedUrlHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.closenavigatedurl);
        eventContext.setKeyWord("closenavigatedurl");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        eventContext.getPreviousWindow().add("ParentWindow");
        eventContext.getPreviousWindow().add("NavigatedURLWindow");

        return eventContext;
    }

    private EventContext createUnHappyPathForCloseNavigatedUrlHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.closenavigatedurl);
        eventContext.setKeyWord("closenavigatedurl");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setPreviousWindow(new ArrayList<String>());
        return eventContext;
    }

}
