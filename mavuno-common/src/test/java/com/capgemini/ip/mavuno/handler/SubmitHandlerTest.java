package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.SubmitHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;

public class SubmitHandlerTest {
    private MavunoUtilities mavunoUtilities;
    private RemoteWebDriver driver;
    private SubmitHandler submitHandler;
    private WebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();

    @Before
    public void setUp() throws Exception {
        submitHandler = new SubmitHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        webElement = EasyMock.createMock(WebElement.class);
        submitHandler.setMavunoUtilities(mavunoUtilities);

    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    @Test
    public void testHappyPathForSubmitHandler() throws Exception {
        final EventContext eventContext = createSubmitHandlerForHappyPath();
        mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));
        EasyMock.expectLastCall();
        EasyMock.replay(driver, mavunoUtilities);
        submitHandler.handleEvent(eventContext);
        EasyMock.verify(driver, mavunoUtilities);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Submitted action performed successfully");

    }

    @Test
    public void testUnHappyPathForSubmitHandler() throws Exception {
        final EventContext eventContext = createSubmitHandlerForUnHappyPath();
        mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));
        EasyMock.expectLastCall();
        EasyMock.replay(driver, mavunoUtilities);
        submitHandler.handleEvent(eventContext);
        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Submitted action failed");
    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.submit);
        final Boolean isExecutableEvent = submitHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = submitHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }


    private EventContext createSubmitHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

    private EventContext createSubmitHandlerForUnHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }

}
