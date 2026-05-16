package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.WaittimeConfigService;
import com.capgemini.ip.mavuno.service.bean.form.WaittimeConfigForm;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;

/**
 * The Class SettingsController.
 */
@Controller
public class SettingsController {

	/** The waittime config service. */
	@Autowired
	WaittimeConfigService waittimeConfigService;

	@Autowired
	AlmSettingBO almSettingBO;

	@Autowired
	UserDAO userDao;

	/**
	 * Show settings page.
	 *
	 * @param modelMap
	 *            the model map
	 * @param request
	 *            the request
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/settings")
	public ModelAndView showSettingsPage(final ModelMap modelMap, final HttpServletRequest request) throws IOException {
		final String username = (String) request.getSession().getAttribute("authenticated_user");
		final WaittimeConfigForm waittimeConfigForm = waittimeConfigService.getWaittimeConfigForUser(username);
		return new ModelAndView("settings", "waittimeConfigForm", waittimeConfigForm);
	}

	/**
	 * Adds the wait time.
	 *
	 * @param waittimeConfigForm
	 *            the wait time configuration form
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @param request
	 *            the request
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/addWaittime")
	public ModelAndView addWaittime(@ModelAttribute final WaittimeConfigForm waittimeConfigForm, final Errors errors,
		final ModelMap modelMap, final HttpServletRequest request) throws ServletException {
		final String username = (String) request.getSession().getAttribute("authenticated_user");
		waittimeConfigService.setWaittimeConfigForUser(username, waittimeConfigForm);
		final WaittimeConfigForm waittimeConfigFormRet = waittimeConfigService.getWaittimeConfigForUser(username);
		return new ModelAndView("settings", "waittimeConfigForm", waittimeConfigFormRet);
	}

	@RequestMapping(value = "/emailNotify")
	public ModelAndView emailNotify(@ModelAttribute final WaittimeConfigForm waittimeConfigForm, final Errors errors,
		final ModelMap modelMap, final HttpServletRequest request) throws ServletException {
		final String username = (String) request.getSession().getAttribute("authenticated_user");
		waittimeConfigService.setWaittimeConfigForUser(username, waittimeConfigForm);
		return new ModelAndView("home");
	}
}
