package com.capgemini.ip.mavuno.service.driver;

import io.appium.java_client.remote.MobileCapabilityType;

import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Platform;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.BrowserType;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.OperatingSystemEnum;
import com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache;

/**
 * The Class DriverCreatorImpl.
 */
public class DriverCreatorImpl implements DriverCreator {

	/** The logger. */
	private final Logger logger = Logger.getLogger(DriverCreatorImpl.class);

	/** The Constant deviceMap. */
	private Map<String, String> deviceMap;


	/** The is real device. */
	private boolean isRealDevice = false;

	/** The driver instance cache. */
	@Autowired
	DriverInstanceCache driverInstanceCache;

	@Override
	public MavunoWebDriver getWebDriver(final String host, final String browser, final String os, final String version,
		final int width, final int height, final int batchId, final int executionId, final int driverImplicitWaittime,
		final String deviceName, final List<DeviceConfigForm> deviceList, final String userName, final String password,
		final String deviceUdid) {
		final String strBrowserType = browser;
		MavunoWebDriver driver = null;
		DesiredCapabilities cap = null;
		deviceMap = new HashMap<String, String>();
		if (deviceList != null && deviceList.size() > 0) {
			for (final DeviceConfigForm d : deviceList) {
				deviceMap.put(d.getDeviceName(), d.getUdid());
			}
		}

		try {
			if (host.contains("perfectomobile")) {
				final String perfectoBrowserName = "mobileOS";
				cap = new DesiredCapabilities(perfectoBrowserName, "", Platform.ANY);
				cap.setCapability("user", userName);
				cap.setCapability("password", password);
				cap.setCapability("deviceName", deviceUdid);

				cap.setCapability("platformName", "ios");
				cap.setCapability("platformVersion", "8.4.*");

				if (deviceUdid.equals("AA6D4CAC40A3B6B6F457738ABEA02170A5E07AE0")) {
					cap.setCapability("model", "iPad Air");
				} else {
					cap.setCapability("model", "iPhone-*");
				}

			} else if (strBrowserType.equalsIgnoreCase("IE") || strBrowserType.equalsIgnoreCase("Internet Explorer")) {
				cap = DesiredCapabilities.internetExplorer();
				cap.setCapability(InternetExplorerDriver.REQUIRE_WINDOW_FOCUS, true);
				cap.setCapability(InternetExplorerDriver.IE_SWITCHES, true);
				cap.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
				cap.setCapability(InternetExplorerDriver.ELEMENT_SCROLL_BEHAVIOR, true);
				cap.setCapability(InternetExplorerDriver.ENABLE_ELEMENT_CACHE_CLEANUP, true);
				cap.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION, true);
				cap.setVersion(version);
				if (host.contains("ondemand.saucelabs") && (version.equals("10") || version.equals("11"))) {
					cap.setCapability("iedriver-version", "x64_2.41.0");
				}
			} else if (strBrowserType.equalsIgnoreCase("FF") || strBrowserType.equalsIgnoreCase("Firefox")) {
				cap = DesiredCapabilities.firefox();
				cap.setVersion(version);
				cap.setCapability("dom.max_chrome_script_run_time", "30");
				cap.setCapability("dom.max_script_run_time", "20");
			} else if (strBrowserType.equalsIgnoreCase("Safari")) {
				if (deviceName != null && deviceName.length() > 0) {
					cap = new DesiredCapabilities();
					cap.setCapability(CapabilityType.BROWSER_NAME, "safari");
					cap.setCapability(MobileCapabilityType.PLATFORM_NAME, os);
					if (deviceMap != null && deviceMap.size() > 0) {
						for (final Map.Entry<String, String> entry : deviceMap.entrySet()) {
							final String key = entry.getKey();
							final String value = entry.getValue();
							if (key.equals(deviceName)) {
								cap.setCapability("udid", value);
								isRealDevice = true;
								break;
							}
						}
					}
					if (!isRealDevice) {
						cap.setCapability(MobileCapabilityType.PLATFORM_VERSION, "8.1");
					}
					cap.setCapability(MobileCapabilityType.PLATFORM, "MAC");
					cap.setVersion("8");
					cap.setCapability("deviceName", deviceName);
				} else {
					cap = DesiredCapabilities.safari();
					cap.setVersion(version);
				}
			} else if (strBrowserType.equalsIgnoreCase("chrome")) {
				final ChromeOptions options = new ChromeOptions();
				options.addArguments("--window-position=0,0");
				if (deviceName != null && deviceName.length() > 0) {
					cap = new DesiredCapabilities();
					cap.setCapability(CapabilityType.BROWSER_NAME, "chrome");
					cap.setCapability("platformName", os.toUpperCase());
					cap.setCapability("deviceName", deviceName);
					if (deviceMap != null && deviceMap.size() > 0) {
						for (final Map.Entry<String, String> entry : deviceMap.entrySet()) {
							final String key = entry.getKey();
							final String value = entry.getValue();
							if (key.equals(deviceName)) {
								cap.setCapability("udid", value);
								break;
							}
						}
					}
					cap.setVersion("47");
				} else {
					options.addArguments("--window-size=" + width + "," + height);
					cap = DesiredCapabilities.chrome();
					cap.setCapability(ChromeOptions.CAPABILITY, options);
					cap.setVersion(version);
				}
			}
			if (!(deviceName != null && deviceName.length() > 0)) {
				setOS(os, cap);
			}
			driver = new MavunoWebDriver(new URL(host), cap);
		} catch (final Exception e) {
			logger.error(e);
		}
		if (driver != null) {
			driver.setDriverBrowser(strBrowserType);
			driver.setDriverBrowserVersion(version);
			driver.setDriverOS(os);
			driver.manage().timeouts().implicitlyWait(driverImplicitWaittime, TimeUnit.SECONDS);
			driver.manage().timeouts().setScriptTimeout(KeyConstants.WAITTIME_FOR_SCRIPT_TIMEOUT, TimeUnit.SECONDS);
			if (!driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.CHROME)
				&& (deviceName == null || deviceName.length() == 0)) {
				driver.manage().window().setPosition(new Point(0, 0));
				driver.manage().window().setSize(new Dimension(width, height));
			}
			driver.setHeight(height);
			driver.setWidth(width);

			// Map the created driver against execution id
			final Map<Integer, MavunoWebDriver> driverInstanceMap = driverInstanceCache.getDriverInstanceMap();
			driverInstanceMap.put(executionId, driver);

			return driver;
		} else {
			return null;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.service.driver.DriverCreator#getWebDriver(java
	 * .lang.String, java.lang.String, java.lang.String, java.lang.String, int,
	 * int, int, int, int, java.lang.String)
	 */
	@Override
	public MavunoWebDriver getWebDriver(final String host, final String browser, final String os, final String version,
		final int width, final int height, final int batchId, final int executionId, final int driverImplicitWaittime,
		final String deviceName, final List<DeviceConfigForm> deviceList) {
		final String strBrowserType = browser;
		MavunoWebDriver driver = null;
		DesiredCapabilities cap = null;
		deviceMap = new HashMap<String, String>();
		if (deviceList != null && deviceList.size() > 0) {
			for (final DeviceConfigForm d : deviceList) {
				deviceMap.put(d.getDeviceName(), d.getUdid());
			}
		}

		try {
			if (strBrowserType.equalsIgnoreCase("IE") || strBrowserType.equalsIgnoreCase("Internet Explorer")) {
				cap = DesiredCapabilities.internetExplorer();
				cap.setCapability(InternetExplorerDriver.REQUIRE_WINDOW_FOCUS, true);
				cap.setCapability(InternetExplorerDriver.IE_SWITCHES, true);
				cap.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
				cap.setCapability(InternetExplorerDriver.ELEMENT_SCROLL_BEHAVIOR, true);
				cap.setCapability(InternetExplorerDriver.ENABLE_ELEMENT_CACHE_CLEANUP, true);
				cap.setCapability(InternetExplorerDriver.IE_ENSURE_CLEAN_SESSION, true);
				cap.setVersion(version);
				if (host.contains("ondemand.saucelabs") && (version.equals("10") || version.equals("11"))) {
					cap.setCapability("iedriver-version", "x64_2.41.0");
				}
			} else if (strBrowserType.equalsIgnoreCase("FF") || strBrowserType.equalsIgnoreCase("Firefox")) {
				cap = DesiredCapabilities.firefox();
				cap.setVersion(version);
				cap.setCapability("dom.max_chrome_script_run_time", "30");
				cap.setCapability("dom.max_script_run_time", "20");
			} else if (strBrowserType.equalsIgnoreCase("Safari")) {
				if (deviceName != null && deviceName.length() > 0) {
					cap = new DesiredCapabilities();
					cap.setCapability(CapabilityType.BROWSER_NAME, "safari");
					cap.setCapability(MobileCapabilityType.PLATFORM_NAME, os);
					if (deviceMap != null && deviceMap.size() > 0) {
						for (final Map.Entry<String, String> entry : deviceMap.entrySet()) {
							final String key = entry.getKey();
							final String value = entry.getValue();
							if (key.equals(deviceName)) {
								cap.setCapability("udid", value);
								isRealDevice = true;
								break;
							}
						}
					}
					if (!isRealDevice) {
						cap.setCapability(MobileCapabilityType.PLATFORM_VERSION, "8.1");
					}
					cap.setCapability(MobileCapabilityType.PLATFORM, "MAC");
					cap.setVersion("8");
					cap.setCapability("deviceName", deviceName);
				} else {
					cap = DesiredCapabilities.safari();
					cap.setVersion(version);
				}
			} else if (strBrowserType.equalsIgnoreCase("chrome")) {
				final ChromeOptions options = new ChromeOptions();
				options.addArguments("--window-position=0,0");
				if (deviceName != null && deviceName.length() > 0) {
					cap = new DesiredCapabilities();
					cap.setCapability(CapabilityType.BROWSER_NAME, "chrome");
					cap.setCapability("platformName", os.toUpperCase());
					cap.setCapability("deviceName", deviceName);
					if (deviceMap != null && deviceMap.size() > 0) {
						for (final Map.Entry<String, String> entry : deviceMap.entrySet()) {
							final String key = entry.getKey();
							final String value = entry.getValue();
							if (key.equals(deviceName)) {
								cap.setCapability("udid", value);
								break;
							}
						}
					}
					cap.setVersion("47");
				} else {
					options.addArguments("--window-size=" + width + "," + height);
					cap = DesiredCapabilities.chrome();
					cap.setCapability(ChromeOptions.CAPABILITY, options);
					cap.setVersion(version);
				}
			}
			if (!(deviceName != null && deviceName.length() > 0)) {
				setOS(os, cap);
			}
			driver = new MavunoWebDriver(new URL(host), cap);
		} catch (final Exception e) {
			logger.error(e);
		}
		if (driver != null) {
			driver.setDriverBrowser(strBrowserType);
			driver.setDriverBrowserVersion(version);
			driver.setDriverOS(os);
			driver.manage().timeouts().implicitlyWait(driverImplicitWaittime, TimeUnit.SECONDS);
			driver.manage().timeouts().setScriptTimeout(KeyConstants.WAITTIME_FOR_SCRIPT_TIMEOUT, TimeUnit.SECONDS);
			if (!driver.getCapabilities().getBrowserName().equalsIgnoreCase(BrowserType.CHROME)
				&& (deviceName == null || deviceName.length() == 0)) {
				driver.manage().window().setPosition(new Point(0, 0));
				driver.manage().window().setSize(new Dimension(width, height));
			}
			driver.setHeight(height);
			driver.setWidth(width);

			// Map the created driver against execution id
			final Map<Integer, MavunoWebDriver> driverInstanceMap = driverInstanceCache.getDriverInstanceMap();
			driverInstanceMap.put(executionId, driver);

			return driver;
		} else {
			return null;
		}
	}

	/**
	 * Sets the os.
	 *
	 * @param os
	 *            the os
	 * @param cap
	 *            the cap
	 */
	private void setOS(final String os, final DesiredCapabilities cap) {
		if (os != null) {
			final OperatingSystemEnum operatingSystemEnum = OperatingSystemEnum.valueOf(os.toUpperCase().replaceAll("\\s+", ""));
			switch (operatingSystemEnum) {
			case ANDROID:
				cap.setPlatform(Platform.ANDROID);
				break;
			case MAC:
				cap.setPlatform(Platform.MAC);
				break;
			case MOUNTAIN_LION:
				cap.setPlatform(Platform.MOUNTAIN_LION);
				break;
			case MAVERICKS:
				cap.setPlatform(Platform.MAVERICKS);
				break;
			case YOSEMITE:
				cap.setPlatform(Platform.YOSEMITE);
				break;
			case UNIX:
				cap.setPlatform(Platform.UNIX);
				break;
			case LINUX:
				cap.setPlatform(Platform.LINUX);
				break;
			case WINDOWSXP:
				cap.setPlatform(Platform.XP);
				break;
			case WINDOWS8:
				cap.setPlatform(Platform.WIN8);
				break;
			case WINDOWS:
				cap.setPlatform(Platform.WINDOWS);
				break;
			case WINDOWS7:
				cap.setPlatform(Platform.VISTA);
				break;
			case VISTA:
				cap.setPlatform(Platform.VISTA);
				break;
			default:
				cap.setPlatform(Platform.ANY);
				break;
			}

		}
	}

	/**
	 * Sets the driver instance cache.
	 *
	 * @param driverInstanceCache
	 *            the driverInstanceCache to set
	 */
	public void setDriverInstanceCache(final DriverInstanceCache driverInstanceCache) {
		this.driverInstanceCache = driverInstanceCache;
	}

}
