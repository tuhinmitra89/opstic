package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.CopyHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class CopyHandlerTest {

    private RemoteWebDriver driver;
    private CopyHandler copyHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    @Before
    public void setUp() throws Exception {
        copyHandler = new CopyHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }


    @Test
    public void testCopyHandlerForHappyPath() throws Exception {
        final EventContext eventContext = createCopyEventContextForHappyPathUsingXpath();
        webElement.setText("Copied text of element ");
        copyHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Copied text of element ");

    }

    @Test
    public void testCopyHandlerForHappyPathWithEmptyText() throws Exception {
        final EventContext eventContext = createCopyEventContextForHappyPathUsingXpath();
        webElement.setText("");
        webElement.createNewAttributeMap();
        webElement.addAttribute("value", "Copied text of element ");
        copyHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Copied text of element ");

    }


    @Test
    public void testCopyHandlerForUnHappyPath() throws Exception {
        final EventContext eventContext = createCopyEventContextForNonHappyPath();
        copyHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to copy text of element ");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.copy);
        final Boolean isExecutableEvent = copyHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = copyHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext createCopyEventContextForHappyPathUsingXpath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.copy);
        eventContext.setKeyWord("copy");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        return eventContext;
    }


    private EventContext createCopyEventContextForNonHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.copy);
        eventContext.setKeyWord("copy");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }

}
