package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.PasteHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class PasteHandlerTest {

    private RemoteWebDriver driver;
    private PasteHandler pasteHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();


    @Before
    public void setUp() throws Exception {
        pasteHandler = new PasteHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
    }


    @Test
    public void testHappyPathForPasteHandler() throws Exception {
        final EventContext eventContext = createHappyPathForPasteHandler();
        pasteHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Paste a value to element");

    }

    @Test
    public void testHappyPathForPasteHandlerWithoutClipBoardValue() throws Exception {
        final EventContext eventContext = createUnHappyPathForPasteHandlerWithoutClipBoardValue();
        pasteHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Paste a value to element");

    }

    @Test
    public void testUnHappyPathForPasteHandler() throws Exception {
        final EventContext eventContext = createUnHappyPathForPasteHandler();
        pasteHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to paste text to element ");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.paste);
        final Boolean isExecutableEvent = pasteHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = pasteHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }

    private EventContext createHappyPathForPasteHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.paste);
        eventContext.setKeyWord("paste");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.getClipboard().put("PasteData", "This text was pasted");
        eventContext.setSearchData("PasteData");
        return eventContext;
    }

    private EventContext createUnHappyPathForPasteHandlerWithoutClipBoardValue() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.paste);
        eventContext.setKeyWord("paste");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.setSearchData("PasteData");
        return eventContext;
    }


    private EventContext createUnHappyPathForPasteHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.paste);
        eventContext.setKeyWord("paste");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }

}
