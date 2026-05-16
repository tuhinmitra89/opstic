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
import com.capgemini.ip.mavuno.event.handler.VerifyTitleHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class VerifyTitleHandlerTest {
    private RemoteWebDriver driver;
    private VerifyTitleHandler verifyTitleHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private String title;

    @Before
    public void setUp() throws Exception {
        verifyTitleHandler = new VerifyTitleHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        title = new String("ABC");
    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    @Test
    public void testHappyPathverifyTitle() throws Exception {
        final EventContext eventContext = createVerifyTitleForHappyPath();

        EasyMock.expect(driver.getTitle()).andReturn(title);
        EasyMock.replay(driver);
        verifyTitleHandler.handleEvent(eventContext);
        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Actual title is same as expected title.");
    }

    @Test
    public void testUnHappyPathverifyTitle() throws Exception {
        final EventContext eventContext = createVerifyTitleForUnHappyPath();

        EasyMock.expect(driver.getTitle()).andReturn(title);
        EasyMock.replay(driver);
        verifyTitleHandler.handleEvent(eventContext);
        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Actual title is not as expected title.");
    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.verifytitle);
        final Boolean isExecutableEvent = verifyTitleHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = verifyTitleHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }


    private EventContext createVerifyTitleForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setSearchData("ABC");
        return eventContext;
    }

    private EventContext createVerifyTitleForUnHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setSearchData("DEF");
        return eventContext;
    }
}
