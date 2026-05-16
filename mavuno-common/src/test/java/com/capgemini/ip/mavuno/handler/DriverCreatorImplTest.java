package com.capgemini.ip.mavuno.handler;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.WebDriver.Options;
import org.openqa.selenium.WebDriver.Timeouts;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.powermock.api.easymock.PowerMock;
import org.powermock.api.mockito.PowerMockito;
import org.powermock.core.classloader.annotations.PrepareForTest;
import org.powermock.modules.junit4.PowerMockRunner;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.driver.DriverCreatorImpl;
import com.capgemini.ip.mavuno.service.enums.OperatingSystemEnum;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache;

@RunWith(PowerMockRunner.class)
@PrepareForTest({ DesiredCapabilities.class, DriverCreatorImpl.class, DriverInstanceCache.class })
public class DriverCreatorImplTest {

	private DesiredCapabilities desiredCapabilities;

	private DriverCreatorImpl driverCreatorImpl;

	private MavunoWebDriver mavunoWebDriver;

	private final Map<Integer, MavunoWebDriver> driverInstanceMap = new HashMap<Integer, MavunoWebDriver>();

	private DriverInstanceCache driverInstanceCache;


	@Before
	public void setUp() throws Exception {
		desiredCapabilities = PowerMockito.mock(DesiredCapabilities.class);

		driverInstanceCache = EasyMock.createMock(DriverInstanceCache.class);

		driverCreatorImpl = new DriverCreatorImpl();

		mavunoWebDriver = PowerMock.createMock(MavunoWebDriver.class);

		mavunoWebDriver.setDriverBrowser("IE");

		mavunoWebDriver.setDriverBrowserVersion("version");

		mavunoWebDriver.setDriverOS("WINDOWS8");

		mavunoWebDriver.setHeight(20);

		mavunoWebDriver.setWidth(10);

		// driverInstanceMap.put(1, mavunoWebDriver);

		driverCreatorImpl.setDriverInstanceCache(driverInstanceCache);

	}

	@Test
	public void testDriverCreatorImpl() throws Throwable {

		PowerMockito.mockStatic(DesiredCapabilities.class);

		PowerMockito.when(DesiredCapabilities.internetExplorer()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.firefox()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.iphone()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.safari()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.chrome()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.android()).thenReturn(desiredCapabilities);

		PowerMockito.when(DesiredCapabilities.opera()).thenReturn(desiredCapabilities);

		final Options options = EasyMock.createMock(Options.class);

		final Timeouts timeouts = EasyMock.createMock(Timeouts.class);

		final Capabilities capabilities = EasyMock.createMock(Capabilities.class);

		final Window window = EasyMock.createMock(Window.class);

		EasyMock.expect(mavunoWebDriver.manage()).andReturn(options).anyTimes();

		options.deleteAllCookies();

		EasyMock.expectLastCall();

		EasyMock.expect(options.timeouts()).andReturn(timeouts).anyTimes();

		EasyMock.expect(timeouts.implicitlyWait(KeyConstants.DEFAULT_IMPLICIT_WAITTIME_FOR_DRIVER, TimeUnit.SECONDS)).andReturn(
			timeouts);
		EasyMock.expect(timeouts.setScriptTimeout(KeyConstants.WAITTIME_FOR_SCRIPT_TIMEOUT, TimeUnit.SECONDS)).andReturn(timeouts);

		EasyMock.expect(mavunoWebDriver.getCapabilities()).andReturn(capabilities).times(1, 3);

		EasyMock.expect(capabilities.getBrowserName()).andReturn(BrowserType.CHROME);

		EasyMock.expect(options.window()).andReturn(window).anyTimes();

		EasyMock.expect(driverInstanceCache.getDriverInstanceMap()).andReturn(driverInstanceMap);


		PowerMock.expectNew(MavunoWebDriver.class, new URL("http://abc.com"), desiredCapabilities).andReturn(mavunoWebDriver);

		EasyMock.replay(options, timeouts, capabilities, window, driverInstanceCache);

		PowerMock.replay(mavunoWebDriver, MavunoWebDriver.class);

		driverCreatorImpl.getWebDriver("http://abc.com", "IE", OperatingSystemEnum.WINDOWS8.name(), "version", 10, 20, 1, 2, 30,
			"", null);

		Assert.assertNotNull(mavunoWebDriver);

		PowerMock.verify(mavunoWebDriver);

		// EasyMock.verify(options, timeouts, capabilities, window,
		// driverInstanceCache);


	}
}
