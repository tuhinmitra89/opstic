package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;

import org.junit.After;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.capgemini.ip.mavuno.event.handler.AuthenticationPopupHandler;
import com.capgemini.ip.mavuno.event.handler.BaseURLHandler;
import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.BrowserNameEnum;
import com.capgemini.ip.mavuno.service.enums.EventEnum;
import com.capgemini.ip.mavuno.service.enums.ExecutionOriginatorEnum;

/**
 * @author marathod
 *
 */
@Ignore
public class BaseURLHandlerTest {

	private EventContext eventContext;
	private AuthenticationPopupHandler authenticationPopupHandler;
	RemoteWebDriver driver;

	@Before
	public void setUp() {
		eventContext = new EventContext();
		final String baseUrl = "http://www.cddas376-ph.p2g.netd2.hsbc.com.hk/gpib,AUTH:cddas376:Pr0tectcd376:10,AUTH:hkgv2ls0033:Pr0tecthkgv2ls0033:5";
		eventContext.setSearchData(baseUrl);
		driver = getRemoteWebDriver(BrowserNameEnum.chrome);
		eventContext.setWebDriver(driver);
		eventContext.setEventEnum(EventEnum.baseurl);
		eventContext.setExecutionOriginatorEnum(ExecutionOriginatorEnum.VALIDATION);
		eventContext.setResultMap(new HashMap<Integer, Result>());
		eventContext.setStep(1);
		eventContext.setWaitTime(20);
		authenticationPopupHandler = new AuthenticationPopupHandler();
	}

	private RemoteWebDriver getRemoteWebDriver(final BrowserNameEnum browserNameEnum) {
		RemoteWebDriver driver;
		if (browserNameEnum.equals(BrowserNameEnum.chrome)) {
			System.setProperty("webdriver.chrome.driver", "D:\\tmp\\webdriver\\chromedriver\\chromedriver_2.10_32bit.exe");
			driver = new ChromeDriver();
		} else if (browserNameEnum.equals(BrowserNameEnum.IE)) {
			System.setProperty("webdriver.ie.driver", "D:\\tmp\\webdriver\\iedriver\\iedriver_2.43.0_Win32bit.exe");
			final DesiredCapabilities capab = DesiredCapabilities.internetExplorer();
			capab.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
			capab.setCapability(InternetExplorerDriver.IGNORE_ZOOM_SETTING, true);
			driver = new InternetExplorerDriver(capab);
		} else {
			driver = new FirefoxDriver();
		}

		return driver;
	}

	@Test
	public void testDoubleAuthentication() throws Exception {
		try {
			final BaseURLHandler baseURLHandler = new BaseURLHandler();
			baseURLHandler.setAuthenticationPopupHandler(authenticationPopupHandler);
			baseURLHandler.handleEvent(eventContext);
		} catch (final Exception e) {
			e.printStackTrace();
		}

	}

	@After
	public void finish() {
		if (driver != null) {
			driver.quit();
		}
	}
}
