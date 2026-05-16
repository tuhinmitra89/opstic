package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Devices;

public interface DeviceConfigDAO {

	public boolean setDeviceConfigForSubOrganization(Devices device);

	public List<Devices> getDevices(Long subOrganizationId);

	public void deleteDevice(Long id);

	public Devices getDeviceById(Long id);

	public Devices getDeviceByName(String deviceName, Long id);

	public List<Devices> getDeviceListFromNames(final List<String> deviceNames, final String gridType, final long subOrgId);

	public List<Devices> getAllDevicesBySubOrganizationIdAndGridType(final long suborganizationId, final String gripType);

	public List<Devices> getUdidListByDeviceName(final String deviceName);

}
