package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.easymock.EasyMock;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.remote.CommandExecutor;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.AuthenticationPopupHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.EventHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class AuthenticationPopupHandlerTest {
    private RemoteWebDriver driver;
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();
    private AuthenticationPopupHandler authenticationPopupHandler;
    private EventHandler securityCertificateHandler;
    private CommandExecutor commandExecutor;


    @Before
    public void setUp() throws Exception {
        authenticationPopupHandler = new AuthenticationPopupHandler();
        driver = EasyMock.createMock(RemoteWebDriver.class);
        securityCertificateHandler = EasyMock.createMock(EventHandler.class);
        authenticationPopupHandler.setSecurityCertHandler(securityCertificateHandler);
        commandExecutor = EasyMock.createMock(CommandExecutor.class);

        final Result result = new Result("failed", "process failed");
        resultMap.put(1, result);

    }

    @Test
    public void testHappyPathForAuthenticationPopupHandler() throws MavunoException {

        final EventContext eventContext = createAuthenticationPopupHandler();

        EasyMock.expect(driver.getCommandExecutor()).andReturn(commandExecutor);

        securityCertificateHandler.handleEvent(eventContext);

        EasyMock.expectLastCall();

        EasyMock.replay(driver, securityCertificateHandler, commandExecutor);

        authenticationPopupHandler.handleEvent(eventContext);

        EasyMock.verify(driver, securityCertificateHandler, commandExecutor);

    }

    private EventContext createAuthenticationPopupHandler() {
        final EventContext eventContext = new EventContext();
        eventContext.setWebDriver(driver);
        eventContext.setElementAttributeEnum(ElementAttributeEnum.path);
        eventContext.setEventEnum(EventEnum.click);
        eventContext.setKeyWord("click");
        eventContext.setSearchValue("HTML/BODY[1]/DIV[1]/INPUT[1]");
        eventContext.setSearchBy("xpath");
        eventContext.setStep(new Integer(1));
        eventContext.setResultMap(resultMap);
        eventContext.setSearchData("AUTH:USERNAME:PASSWORD:1");
        return eventContext;
    }

}
