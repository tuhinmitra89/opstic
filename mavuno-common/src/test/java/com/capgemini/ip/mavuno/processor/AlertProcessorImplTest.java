package com.capgemini.ip.mavuno.processor;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver.TargetLocator;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.processor.AlertProcessorImpl;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;

public class AlertProcessorImplTest {

    private RemoteWebDriver driver;
    private AlertProcessorImpl alertProcessorImpl;
    private TargetLocator targetLocator;
    private Alert alert;
    private Result result, resultFail;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();

    @Before
    public void setUp() throws Exception {
        driver = EasyMock.createMock(RemoteWebDriver.class);
        targetLocator = EasyMock.createMock(TargetLocator.class);
        alert = EasyMock.createMock(Alert.class);
        alertProcessorImpl = new AlertProcessorImpl();
        result = new Result("Pass", "Run Alert");
        resultFail = new Result("Fail", "Stop Alert");
        resultMap.put(1, result);
        resultMap.put(2, resultFail);

    }

    @Test
    public void testHappyPathForAlertProcessorImpl() throws MavunoException {

        final EventContext eventContext = createHappyAlertProcessorImpl();

        EasyMock.expect(driver.switchTo()).andReturn(targetLocator);

        EasyMock.expect(targetLocator.alert()).andReturn(alert);

        EasyMock.expect(alert.getText()).andReturn("Alert caught");

        alert.accept();

        EasyMock.expectLastCall();

        EasyMock.replay(driver, targetLocator, alert);

        alertProcessorImpl.process(eventContext);

        EasyMock.verify(driver, targetLocator, alert);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(1).getStatus(), "Pass");

        Assert.assertEquals(eventContext.getResultMap().get(1).getMessage(), "Run Alert, Alert Message Matched.");


    }

    @Test
    public void testNonHappyPathForAlertProcessorImpl() throws MavunoException {

        final EventContext eventContext = createNonHappyAlertProcessorImpl();

        EasyMock.expect(driver.switchTo()).andReturn(targetLocator);

        EasyMock.expect(targetLocator.alert()).andReturn(alert);

        EasyMock.expect(alert.getText()).andReturn("Alert caught wrong message");

        alert.dismiss();

        EasyMock.expectLastCall();

        EasyMock.replay(driver, targetLocator, alert);

        alertProcessorImpl.process(eventContext);

        EasyMock.verify(driver, targetLocator, alert);

        Assert.assertNotNull(eventContext.getResultMap());

        Assert.assertEquals(eventContext.getResultMap().get(2).getStatus(), "Fail");

        Assert.assertEquals(eventContext.getResultMap().get(2).getMessage(),
            "Stop Alert, Found another Message as 'Alert caught wrong message'.");


    }

    private EventContext createHappyAlertProcessorImpl() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setAlertText("MavunoAlert{Alert caught}");
        eventContext.setAlertType("accept");
        eventContext.setStep(1);
        return eventContext;
    }

    private EventContext createNonHappyAlertProcessorImpl() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setAlertText("MavunoAlert{Alert caught}");
        eventContext.setAlertType("dismiss");
        eventContext.setStep(2);
        return eventContext;
    }

}
