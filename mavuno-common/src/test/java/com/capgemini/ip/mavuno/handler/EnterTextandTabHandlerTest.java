package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EnterTextandTabHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */

public class EnterTextandTabHandlerTest {


    private RemoteWebDriver driver;
    private EnterTextandTabHandler enterTextandTabHandler;
    private MockWebElement webElement;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private Capabilities capabilities;


    @Before
    public void setUp() throws Exception {
        enterTextandTabHandler = new EnterTextandTabHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
        capabilities = EasyMock.createMock(Capabilities.class);
    }


    @Test
    public void testHappyPathForEnterTextEventHandler() throws Exception {
        final EventContext eventContext = createHappyPathForEnterTextHandler();
        final String script1 = "var text = arguments[0].value; return text;";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script1, eventContext.getWebElement())).andReturn(
            eventContext.getSearchData());
        final String script2 = "arguments[0].value = ''; arguments[0].value = '" + eventContext.getSearchData() + "';";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script2, eventContext.getWebElement())).andReturn(true);
        EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);
        EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);
        EasyMock.replay(driver, capabilities);
        enterTextandTabHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Entered text value Successfully");

    }


    @Test
    public void testHappyPathForEnterTextHandlerWithoutClipBoardValue() throws Exception {
        final EventContext eventContext = createUnHappyPathForEnterTextHandlerWithoutClipBoardValue();
        final String script1 = "var text = arguments[0].value; return text;";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script1, eventContext.getWebElement())).andReturn("");
        final String script2 = "arguments[0].value = ''; arguments[0].value = '" + eventContext.getSearchData() + "';";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script2, eventContext.getWebElement())).andReturn(true);
        EasyMock.expect(driver.getCapabilities()).andReturn(capabilities);
        EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);
        EasyMock.replay(driver, capabilities);
        enterTextandTabHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Pass");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Entered text value Successfully");

    }

    @Test
    public void testUnHappyPathForEnterTextHandler() throws Exception {
        final EventContext eventContext = createUnHappyPathForEnterTextHandler();
        final String script1 = "var text = arguments[0].value; return text;";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script1, eventContext.getWebElement())).andReturn(
            eventContext.getSearchData());
        final String script2 = "arguments[0].value = ''; arguments[0].value = '" + eventContext.getSearchData() + "';";
        EasyMock.expect(((JavascriptExecutor) driver).executeScript(script2, eventContext.getWebElement())).andReturn(true);
        EasyMock.replay(driver);
        enterTextandTabHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(0).getStatus(), "Fail");
        Assert.assertEquals(eventContext.getResultMap().get(0).getMessage(), "Unable to enter text value");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.entertextandtab);
        final Boolean isExecutableEvent = enterTextandTabHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = enterTextandTabHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);
    }

    private EventContext createHappyPathForEnterTextHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.entertextandtab);
        eventContext.setKeyWord("paste");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        eventContext.getClipboard().put("EnteredData", "This text was entered");
        eventContext.setSearchData("EnteredData");
        return eventContext;
    }

    private EventContext createUnHappyPathForEnterTextHandlerWithoutClipBoardValue() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.entertextandtab);
        eventContext.setKeyWord("entertext");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(webElement);
        return eventContext;
    }


    private EventContext createUnHappyPathForEnterTextHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.entertextandtab);
        eventContext.setKeyWord("entertext");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(0));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }


}
