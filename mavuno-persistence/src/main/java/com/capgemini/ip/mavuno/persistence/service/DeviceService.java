package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.DeviceConfigDAO;

@Service
public class DeviceService {
	@Autowired
	private DeviceConfigDAO deviceConfigDAO;

	@Autowired
	UserService userService;

	public List<Devices> getAllDevices(final User user) {
		return deviceConfigDAO.getDevices(userService.getUserByUserName(user.getUsername()).getSubOrganization().getId());

	}

	public List<Devices> getAllDevices(final String userName) {
		return deviceConfigDAO.getDevices(userService.getUserByUserName(userName).getSubOrganization().getId());

	}

	public boolean addDevice(final Devices device, final String userName) {
		device.setSubOrganization(userService.getUserByUserName(userName).getSubOrganization());
		return deviceConfigDAO.setDeviceConfigForSubOrganization(device);
	}

	public void deleteDevice(final Long id) {
		deviceConfigDAO.deleteDevice(id);
	}

	public Devices getDeviceById(final Long id) {
		return deviceConfigDAO.getDeviceById(id);
	}

	public Devices getDeviceByName(final String deviceName, final User user) {
		return deviceConfigDAO.getDeviceByName(deviceName, userService.getUserByUserName(user.getUsername()).getSubOrganization()
			.getId());
	}

	public List<Devices> getDeviceListFromNames(final List<String> deviceNames, final String gridType, final long subOrgId) {
		return deviceConfigDAO.getDeviceListFromNames(deviceNames, gridType, subOrgId);
	}

	public List<Devices> getAllDevicesBySubOrganizationIdAndGridType(final long suborganizationId, final String gripType) {
		return deviceConfigDAO.getAllDevicesBySubOrganizationIdAndGridType(suborganizationId, gripType);
	}

	public List<Devices> getUdidListByDeviceName(final String deviceName) {
		return deviceConfigDAO.getUdidListByDeviceName(deviceName);
	}


}
