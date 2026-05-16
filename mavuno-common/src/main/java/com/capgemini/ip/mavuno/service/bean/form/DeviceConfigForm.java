package com.capgemini.ip.mavuno.service.bean.form;


public class DeviceConfigForm {

	private String deviceName;

	private String udid;

	private String gridType;

	private String deviceOs;

	public String getDeviceName() {
		return deviceName;
	}

	public void setDeviceName(final String deviceName) {
		this.deviceName = deviceName;
	}

	public String getUdid() {
		return udid;
	}

	public void setUdid(final String udid) {
		this.udid = udid;
	}

	public DeviceConfigForm(final String deviceName, final String udid, final String gridType, final String deviceOs) {
		super();
		this.deviceName = deviceName;
		this.udid = udid;
		this.gridType = gridType;
		this.deviceOs = deviceOs;
	}

	public String getGridType() {
		return gridType;
	}

	public void setGridType(final String gridType) {
		this.gridType = gridType;
	}

	public String getDeviceOs() {
		return deviceOs;
	}

	public void setDeviceOs(final String deviceOs) {
		this.deviceOs = deviceOs;
	}
}
