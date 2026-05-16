package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.ClickEventHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;


public class ClickEventHandlerTest {

    private MavunoUtilities mavunoUtilities;
    private RemoteWebDriver driver;
    private ClickEventHandler clickEventHandler;
    private WebElement webElement;
    private JavascriptExecutor javaScriptExecutor;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    @Before
    public void setUp() throws Exception {
        clickEventHandler = new ClickEventHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        javaScriptExecutor = EasyMock.createMock(JavascriptExecutor.class);
        mavunoUtilities = EasyMock.createMock(MavunoUtilities.class);
        webElement = EasyMock.createMock(WebElement.class);
        clickEventHandler.setMavunoUtilities(mavunoUtilities);

    }

    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }

    @Ignore
    @Test(expected = Exception.class)
    public void testExceptionInClickEventUsingXpath() throws Exception {
        mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));
        EasyMock.expectLastCall();
        EasyMock.expect(
            javaScriptExecutor.executeScript("try{arguments[0].click();return true;}catch(e){return false;}",
                EasyMock.anyObject(WebElement.class))).andReturn(true);
        EasyMock.replay(driver);
        clickEventHandler.executeClick(null, driver, null);
        EasyMock.verify(driver);
    }

    @Test
    public void testHappyPathClickEvent() throws Exception {
        final EventContext eventContext = createClickEventContextForHappyPathUsingXpath();
        mavunoUtilities.scrollElementForIE(EasyMock.anyObject(WebElement.class), EasyMock.anyObject(RemoteWebDriver.class));
        clickEventHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Clicked on element successfully");
    }

    @Test
    public void testNonHappyPathClickEvent() throws Exception {
        final EventContext eventContext = createClickEventContextForNonHappyPath();
        EasyMock.replay(driver);
        clickEventHandler.handleEvent(eventContext);
        EasyMock.verify(driver);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to click on element");
    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.click);
        final Boolean isExecutableEvent = clickEventHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = clickEventHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext createClickEventContextForHappyPathUsingXpath() {
        final EventContext eventContext = new EventContext();
        eventContext.setFrameFlag(true);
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


    private EventContext createClickEventContextForNonHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }
}
