package com.capgemini.ip.mavuno.service.driver;

import java.util.List;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.bean.form.DeviceConfigForm;

/**
 * The Interface DriverCreator.
 */
public interface DriverCreator {

	/**
	 * Gets the web driver.
	 *
	 * @param host
	 *            the host
	 * @param browser
	 *            the browser
	 * @param os
	 *            the os
	 * @param version
	 *            the version
	 * @param width
	 *            the width
	 * @param height
	 *            the height
	 * @param batchId
	 *            the batch id
	 * @param executionId
	 *            the execution id
	 * @param driverImplicitWaittime
	 *            the driver implicit waittime
	 * @param deviceName
	 *            the device name
	 * @return the web driver
	 */
	public MavunoWebDriver getWebDriver(final String host, final String browser, final String os, final String version,
		final int width, final int height, int batchId, int executionId, int driverImplicitWaittime, String deviceName,
		List<DeviceConfigForm> deviceList);

	public MavunoWebDriver getWebDriver(final String host, final String browser, final String os, final String version,
		final int width, final int height, final int batchId, final int executionId, final int driverImplicitWaittime,
		final String deviceName, final List<DeviceConfigForm> deviceList, final String userName, final String password,
		final String deviceUdid);
}
