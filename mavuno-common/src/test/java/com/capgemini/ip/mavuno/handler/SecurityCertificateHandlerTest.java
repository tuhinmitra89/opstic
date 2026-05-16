package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver.Navigation;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.SecurityCertificateHandler;
import com.capgemini.ip.mavuno.service.bean.node.Result;


public class SecurityCertificateHandlerTest {

    private RemoteWebDriver driverOne;
    private SecurityCertificateHandler securityCertHandler;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private Capabilities capabilitiesOne, capabilitiesTwo;
    private Navigation navigation;


    @Before
    public void setUp() throws Exception {
        securityCertHandler = new SecurityCertificateHandler();
        driverOne = EasyMock.createMock(RemoteWebDriver.class);
        capabilitiesOne = EasyMock.createMock(Capabilities.class);
        capabilitiesTwo = EasyMock.createMock(Capabilities.class);
        navigation = EasyMock.createMock(Navigation.class);

    }

    @Test
    public void testSecurityHandlerHappyFlow() throws Exception {

        final EventContext eventContext = createSecurityEventContext();

        EasyMock.expect(driverOne.getCapabilities()).andReturn(capabilitiesOne);

        EasyMock.expect(capabilitiesOne.getBrowserName()).andReturn(BrowserType.IE);

        EasyMock.expect(driverOne.getTitle()).andReturn("Certificate Error: Navigation Blocked");

        EasyMock.expect(driverOne.navigate()).andReturn(navigation);

        navigation.to("javascript:document.getElementById('overridelink').click();");

        EasyMock.expectLastCall();

        EasyMock.expect(driverOne.getCapabilities()).andReturn(capabilitiesTwo);

        EasyMock.expect(capabilitiesTwo.getBrowserName()).andReturn(BrowserType.CHROME);

        EasyMock.replay(driverOne, capabilitiesOne, capabilitiesTwo, navigation);

        securityCertHandler.handleEvent(eventContext);

        EasyMock.verify(driverOne, capabilitiesOne, capabilitiesTwo, navigation);

    }

    private EventContext createSecurityEventContext() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driverOne);
        eventContext.setResultMap(resultMap);
        return eventContext;
    }
}
