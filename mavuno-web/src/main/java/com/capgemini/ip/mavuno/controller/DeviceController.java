package com.capgemini.ip.mavuno.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.Devices;
import com.capgemini.ip.mavuno.persistence.entity.Organization;
import com.capgemini.ip.mavuno.persistence.entity.Role;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.service.DeviceService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationService;

@Controller
public class DeviceController {
	private final Logger logger = Logger.getLogger(DeviceController.class);

	@Autowired
	private DeviceService deviceService;

	@Autowired
	private SubOrganizationService subOrganizationService;

	@RequestMapping(value = "listDevices")
	public String listUsers(final ModelMap modelMap, final HttpServletRequest request) {
		final String userRole = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!userRole.equals("ADMIN")) {
			return "home";
		}
		final User user = new User();
		final Role role = new Role();
		final SubOrganization subOrganization = new SubOrganization();
		final Organization organization = new Organization();
		organization.setName((String) request.getSession().getAttribute("authenticated_user_organization"));
		subOrganization.setOrganization(organization);
		role.setRoleName((String) request.getSession().getAttribute("authenticated_user_role"));
		user.setRole(role);
		user.setSubOrganization(subOrganization);
		user.setUsername((String) request.getSession().getAttribute("authenticated_user"));
		modelMap.addAttribute("deviceList", this.deviceService.getAllDevices(user));
		return "listDevices";
	}

	@RequestMapping(value = "/device", method = RequestMethod.GET)
	public ModelAndView contractPage() {
		final Devices device = new Devices();
		return new ModelAndView("device", "device", device);
	}

	@RequestMapping(value = "/addDevice")
	public ModelAndView addDevice(@ModelAttribute final Devices device, final Errors errors, final HttpServletRequest request)
		throws ServletException {
		final User user = new User();
		final Role role = new Role();
		final SubOrganization subOrganization = new SubOrganization();
		final Organization organization = new Organization();
		organization.setName((String) request.getSession().getAttribute("authenticated_user_organization"));
		subOrganization.setOrganization(organization);
		role.setRoleName((String) request.getSession().getAttribute("authenticated_user_role"));
		user.setRole(role);
		user.setSubOrganization(subOrganization);
		user.setUsername((String) request.getSession().getAttribute("authenticated_user"));
		deviceService.addDevice(device, (String) request.getSession().getAttribute("authenticated_user"));
		return new ModelAndView("redirect:listDevices");
	}

	@RequestMapping(value = "deleteDevice")
	public ModelAndView deleteDevice(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.deviceService.deleteDevice(id);
		modelMap.addAttribute("successView", "Device Deleted successfully");
		return new ModelAndView("redirect:listDevices");
	}

	@RequestMapping(value = "/updateDevicePage")
	public ModelAndView updateDevice(@RequestParam(value = "id", required = true) final Long id) throws ServletException {
		final Devices device = this.deviceService.getDeviceById(id);
		return new ModelAndView("updateDevicePage", "device", device);
	}

	@RequestMapping(value = "/updateDevice")
	public ModelAndView updateDevice(@ModelAttribute final Devices device, final Errors errors, final HttpServletRequest request)
		throws ServletException {

		deviceService.addDevice(device, (String) request.getSession().getAttribute("authenticated_user"));
		return new ModelAndView("redirect:listDevices");
	}

	@RequestMapping(value = "/getDeviceUdidList/{deviceName}")
	public @ResponseBody List<Devices> getDeviceUdids(@PathVariable(value = "deviceName") final String deviceName,
		final HttpServletRequest request) throws ServletException {
		List<Devices> deviceList = new ArrayList<Devices>();
		try {
			deviceList = deviceService.getUdidListByDeviceName(deviceName);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return deviceList;
	}
}
