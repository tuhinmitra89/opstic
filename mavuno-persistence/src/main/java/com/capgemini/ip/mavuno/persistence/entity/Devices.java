package com.capgemini.ip.mavuno.persistence.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "DEVICE_CONFIG")
public class Devices {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DEVICE_ID")
	private Long id;

	@Column(name = "DEVICE_NAME")
	private String deviceName;

	@Column(name = "UDID")
	private String udid;

	@Column(name = "DEVICE_OS")
	private String deviceOs;

	@Column(name = "GRID_TYPE")
	private String gridType;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "SUB_ORG_ID")
	private SubOrganization subOrganization;

	public Long getId() {
		return id;
	}

	public void setId(final Long id) {
		this.id = id;
	}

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

	public SubOrganization getSubOrganization() {
		return subOrganization;
	}

	public void setSubOrganization(final SubOrganization subOrganization) {
		this.subOrganization = subOrganization;
	}

	public String getDeviceOs() {
		return deviceOs;
	}

	public void setDeviceOs(final String deviceOs) {
		this.deviceOs = deviceOs;
	}

	public String getGridType() {
		return gridType;
	}

	public void setGridType(final String gridType) {
		this.gridType = gridType;
	}
}
