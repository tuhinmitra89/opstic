package com.capgemini.ip.mavuno.handler;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.powermock.api.easymock.PowerMock;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.core.io.Resource;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.FocusOutHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.mock.MockWebElement;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;

@RunWith(PowerMockRunner.class)
@PrepareForTest({FocusOutHandler.class, BufferedReader.class})
public class FocusOutHandlerTest {
    private RemoteWebDriver driver;
    private FocusOutHandler focusOutHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private MockWebElement webElement;
    private ApplicationContextProvider applicationContextProvider;
    private ApplicationContext applicationContext;
    private Resource resource;
    private InputStream inputStream;
    private BufferedReader reader;
    private InputStreamReader inputStreamReader;


    @Before
    public void setUp() throws Exception {
        focusOutHandler = new FocusOutHandler();
        resource = EasyMock.createMock(Resource.class);
        applicationContextProvider = EasyMock.createMock(ApplicationContextProvider.class);
        applicationContext = EasyMock.createMock(ApplicationContext.class);
        driver = EasyMock.createMock(RemoteWebDriver.class);
        webElement = new MockWebElement();
        focusOutHandler.setApplicationContextProvider(applicationContextProvider);
        inputStream = EasyMock.createMock(InputStream.class);
        reader = PowerMock.createMock(BufferedReader.class);
        inputStreamReader = PowerMock.createMock(InputStreamReader.class);
        final Result result1, result2;
        result1 = new Result("Pass", "Focus removed Successfully");
        result2 = new Result("Fail", "Unable to focus out");
        resultMap.put(1, result1);
        resultMap.put(2, result2);

    }

    @Test
    public void testHappyPathForFocusOutHandler() throws Exception {

        final EventContext eventContext = verifyFocusOutHandlerForHappyPath();

        EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext);

        EasyMock.expect(applicationContext.getResource("classpath:com/capgemini/ip/mavuno/scripts/focusOut.js"))
            .andReturn(resource);

        EasyMock.expect(resource.getInputStream()).andReturn(inputStream).anyTimes();

        PowerMock.expectNew(InputStreamReader.class, inputStream).andReturn(inputStreamReader);

        PowerMock.expectNew(BufferedReader.class, inputStreamReader).andReturn(reader);

        EasyMock.expect(reader.readLine()).andReturn("a");

        EasyMock.expect(reader.readLine()).andReturn(null);

        reader.close();

        PowerMock.expectLastCall();

        EasyMock.expect(((JavascriptExecutor) driver).executeScript("a", webElement)).andReturn(true);

        EasyMock.replay(driver, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.replay(reader, BufferedReader.class);

        PowerMock.replay(inputStreamReader, InputStreamReader.class);

        focusOutHandler.handleEvent(eventContext);

        EasyMock.verify(driver, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.verify(reader);

        PowerMock.verify(inputStreamReader);

        Assert.assertNotNull(resultMap);

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Focus removed Successfully");

    }

    @Test
    public void testNonHappyPathForFocusOutHandler() throws Exception {

        final EventContext eventContext = verifyFocusOutHandlerForHappyPath();

        EasyMock.expect(applicationContextProvider.getApplicationContext()).andReturn(applicationContext);

        EasyMock.expect(applicationContext.getResource("classpath:com/capgemini/ip/mavuno/scripts/focusOut.js"))
            .andReturn(resource);

        EasyMock.expect(resource.getInputStream()).andReturn(inputStream).anyTimes();

        PowerMock.expectNew(InputStreamReader.class, inputStream).andReturn(inputStreamReader);

        PowerMock.expectNew(BufferedReader.class, inputStreamReader).andReturn(reader);

        EasyMock.expect(reader.readLine()).andReturn("a");

        EasyMock.expect(reader.readLine()).andReturn(null);

        reader.close();

        PowerMock.expectLastCall();

        EasyMock.expect(((JavascriptExecutor) driver).executeScript("a", webElement)).andReturn(false);

        EasyMock.replay(driver, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.replay(reader, BufferedReader.class);

        PowerMock.replay(inputStreamReader, InputStreamReader.class);

        focusOutHandler.handleEvent(eventContext);

        EasyMock.verify(driver, applicationContextProvider, applicationContext, resource, inputStream);

        PowerMock.verify(reader);

        PowerMock.verify(inputStreamReader);

        Assert.assertNotNull(resultMap);

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Fail");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Unable to focus out");

    }

    @Test
    public void testHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = verifyFocusOutHandlerForHappyPath();
        final Boolean isExecutableEvent = focusOutHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, true);

    }

    @Test
    public void testNonHappyPathIsExecutableEvent() throws MavunoException {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.alert);
        final Boolean isExecutableEvent = focusOutHandler.isExecutableEvent(eventContext);
        Assert.assertNotNull(isExecutableEvent);
        Assert.assertEquals(isExecutableEvent, false);

    }

    private EventContext verifyFocusOutHandlerForHappyPath() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.focusout);
        eventContext.setKeyWord("focusout");
        eventContext.setSearchData("focusout");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        webElement.setDisplayed(true);
        eventContext.setWebElement(webElement);
        return eventContext;
    }

}
