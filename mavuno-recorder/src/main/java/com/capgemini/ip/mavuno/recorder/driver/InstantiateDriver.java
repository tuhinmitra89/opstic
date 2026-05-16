/**
 *
 */
package com.capgemini.ip.mavuno.recorder.driver;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

import javax.swing.JOptionPane;

import org.apache.log4j.Logger;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.safari.SafariDriver;

import com.capgemini.ip.mavuno.recorder.enums.BrowserNameEnum;
import com.capgemini.ip.mavuno.recorder.utilities.RecorderConstants;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.DateUtility;
import com.opera.core.systems.OperaDriver;


/**
 * The Class InstantiateDriver.
 *
 * @author tumitra
 */
public class InstantiateDriver {

	/** The logger. */
	static Logger logger = Logger.getLogger("com.capgemini.ip.mavuno.recorder.driver.InstantiateDriver");

	/** The driver. */
	static WebDriver driver = null;


	/**
	 * Creates the driver.
	 *
	 * @param selected_browser
	 *            the selected_browser
	 * @param url
	 *            the url
	 * @param height
	 *            the height
	 * @param width
	 *            the width
	 * @param operatingSystem
	 *            the operating system
	 * @param deviceName
	 *            the device name
	 * @return the web driver
	 */
	public static WebDriver createDriver(final String selected_browser, final String url, final int height, final int width,
		final String operatingSystem, String deviceName) {

		final String[] browserVersion = selected_browser.split("_");
		final String selectedBrowser = browserVersion[0];
		int selectedVersion = 0;
		if (browserVersion.length > 1) {
			selectedVersion = Integer.parseInt(browserVersion[1]);
		}
		InstantiateDriver.logger.info(DateUtility.getSystemInfo() + " : Instatiating Driver for " + selected_browser + " And "
			+ url);
		final BrowserNameEnum browserNameEnum = BrowserNameEnum.valueOf(selectedBrowser.replaceAll("\\s+", ""));
		switch (browserNameEnum) {
		case IE:
		case InternetExplorer:
			// System.setProperty("webdriver.ie.driver",
			// "D:\\tmp\\webdriver\\iedriver\\iedriver_2.45.0_x64bit.exe");
			System.setProperty("webdriver.ie.driver", "./iedriver_2.47.0_x64bit.exe");
			final DesiredCapabilities capab = DesiredCapabilities.internetExplorer();
			capab.setCapability(InternetExplorerDriver.INTRODUCE_FLAKINESS_BY_IGNORING_SECURITY_DOMAINS, true);
			capab.setCapability(InternetExplorerDriver.IGNORE_ZOOM_SETTING, true);
			try {
				InstantiateDriver.driver = new InternetExplorerDriver(capab);
				InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
				InstantiateDriver.driver.manage().window().setSize(new Dimension(width, height));
			} catch (final Exception e) {
				InstantiateDriver.logger.error(" Error in Instatiating Driver for " + selected_browser + " And " + url
					+ " showing message: Browser and driver version not compatible");
				JOptionPane.showMessageDialog(null, "Browser and driver version not compatible");
			}
			break;
		case Chrome:
		case chrome:
			if (operatingSystem.equalsIgnoreCase("android")) {
				// System.setProperty("webdriver.chrome.driver",
				// "D:\\tmp\\webdriver\\chromedriver\\chromedriver_2.15_32bit.exe");
				System.setProperty("webdriver.chrome.driver", "./chromedriver_2.15_32bit.exe");
				for (final String dev : RecorderConstants.DEVICE_LIST) {
					if (dev.contains(deviceName)) {
						deviceName = dev;
					}
				}
				final Map<String, String> mobileEmulation = new HashMap<String, String>();
				mobileEmulation.put("deviceName", deviceName);

				final Map<String, Object> chromeOptions = new HashMap<String, Object>();
				chromeOptions.put("mobileEmulation", mobileEmulation);

				final DesiredCapabilities capabilities = DesiredCapabilities.chrome();
				capabilities.setCapability(ChromeOptions.CAPABILITY, chromeOptions);

				InstantiateDriver.driver = new ChromeDriver(capabilities);
				InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
			} else {
				if (selectedVersion >= 47 && selectedVersion <= 50) {
					System.setProperty("webdriver.chrome.driver", "./chromedriver_2.21_32bit.exe");
				} else if (selectedVersion >= 44 && selectedVersion <= 46) {
					// System.setProperty("webdriver.chrome.driver",
					// "D:\\tmp\\webdriver\\chromedriver\\chromedriver_2.19_32bit.exe");
					System.setProperty("webdriver.chrome.driver", "./chromedriver_2.19_32bit.exe");
				} else if (selectedVersion >= 40 && selectedVersion <= 43) {
					// System.setProperty("webdriver.chrome.driver",
					// "D:\\tmp\\webdriver\\chromedriver\\chromedriver_2.15_32bit.exe");
					System.setProperty("webdriver.chrome.driver", "./chromedriver_2.15_32bit.exe");
				} else if (selectedVersion >= 36 && selectedVersion <= 39) {
					System.setProperty("webdriver.chrome.driver", "./chromedriver_2.12_32bit.exe");
				} else if (selectedVersion >= 32 && selectedVersion <= 35) {
					System.setProperty("webdriver.chrome.driver", "./chromedriver_2.10_32bit.exe");
				}

				try {
					final ChromeOptions options = new ChromeOptions();
					options.addArguments("--disable-web-security");
					final DesiredCapabilities cap = DesiredCapabilities.chrome();
					cap.setCapability(ChromeOptions.CAPABILITY, options);
					InstantiateDriver.driver = new ChromeDriver(cap);
					InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
					InstantiateDriver.driver.manage().window().setSize(new Dimension(width, height));
				} catch (final Exception e) {
					InstantiateDriver.logger.error(" Error in Instatiating Driver for " + selected_browser + " And " + url
						+ " showing message: Browser and driver version not compatible");
					JOptionPane.showMessageDialog(null, "Browser and driver version not compatible");
				}
			}

			break;
		case Firefox:
		case firefox:
		case FF:
			try {

				final DesiredCapabilities cap = DesiredCapabilities.firefox();
				InstantiateDriver.driver = new FirefoxDriver(cap);
				InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
				InstantiateDriver.driver.manage().window().setSize(new Dimension(width, height));
			} catch (final Exception e) {
				InstantiateDriver.logger.error(" Error in Instatiating Driver for " + selected_browser + " And " + url
					+ " showing message: Browser and driver version not compatible");
				JOptionPane.showMessageDialog(null, "Browser and driver version not compatible");
			}
			break;
		case Safari:
		case safari:
			try {
				InstantiateDriver.driver = new SafariDriver();
				InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
				InstantiateDriver.driver.manage().window().setSize(new Dimension(width, height));
			} catch (final Exception e) {
				InstantiateDriver.logger.error(" Error in Instatiating Driver for " + selected_browser + " And " + url
					+ " showing message: Browser and driver version not compatible");
				JOptionPane.showMessageDialog(null, "Browser and driver version not compatible");
			}
			break;
		case Opera:
		case opera:
			try {
				InstantiateDriver.driver = new OperaDriver();
				InstantiateDriver.driver.manage().window().setPosition(new Point(0, 0));
				InstantiateDriver.driver.manage().window().setSize(new Dimension(width, height));
			} catch (final Exception e) {
				InstantiateDriver.logger.error(" Error in Instatiating Driver for " + selected_browser + " And " + url
					+ " showing message: Browser and driver version not compatible");
				JOptionPane.showMessageDialog(null, "Browser and driver version not compatible");
			}
			break;
		default:
			InstantiateDriver.logger.error(" showing message: Please select proper browser");
			JOptionPane.showMessageDialog(null, "Please select proper browser");
			break;
		}
		InstantiateDriver.driver.manage().timeouts()
		.implicitlyWait(KeyConstants.DEFAULT_IMPLICIT_WAITTIME_FOR_DRIVER_FOR_VALIDATION, TimeUnit.SECONDS);
		return InstantiateDriver.driver;
	}

}
