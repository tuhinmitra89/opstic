package com.capgemini.ip.mavuno.controller;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.service.bean.form.AlmSettingForm;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;

@Controller
public class AlmSettingController {

	@Autowired
	AlmSettingBO almSettingBO;

	@Autowired
	UserDAO userDao;

	/** The logger. */
	private final Logger logger = Logger.getLogger(AlmSettingController.class);

	/**
	 * Fetch ALM setting for the user in session.
	 *
	 * @param errors
	 * @param modelMap
	 * @param request
	 * @return ModelAndView
	 * @throws ServletException
	 */
	@RequestMapping(value = "/getAlmSettingForThisUser")
	public ModelAndView getAlmSettingForThisUser(final HttpServletRequest request, final ModelMap modelMap) throws ServletException {

		final String username = (String) request.getSession().getAttribute("authenticated_user");
		final AlmSetting almSetting = almSettingBO.getAlmSettingByUserName(username);
		final AlmSettingForm almSettingForm = getAlmSettingFormValues(almSetting);
		return new ModelAndView("almsettings", "almSettingForm", almSettingForm);
	}

	@RequestMapping(value = "/addAlmSetting", method = RequestMethod.POST)
	public ModelAndView addAlmSettingForThisUser(@ModelAttribute final AlmSettingForm almSettingForm,
		final HttpServletRequest request, final ModelMap modelMap) throws ServletException {

		boolean isSaved = false;
		final String username = (String) request.getSession().getAttribute("authenticated_user");
		AlmSetting almSettingSaved = new AlmSetting();
		final AlmSetting almSetting = getAlmSettingEntity(almSettingForm);
		almSettingSaved = almSettingBO.saveAlmSetting(almSetting, username);
		if (almSettingSaved.getAlmSettingId() != 0) {
			isSaved = true;
		}

		if (isSaved) {
			almSettingForm.setHasAlmCredentials(true);
		} else {
			almSettingForm.setHasAlmCredentials(false);
			almSettingForm.setMessage("Could not be saved!");
		}
		return new ModelAndView("almsettings", "almSettingForm", almSettingForm);
	}

	@RequestMapping(value = "/deleteAlmSetting")
	public ModelAndView deleteAlmSetting(final ModelMap modelMap, final HttpServletRequest request) throws ServletException {
		final String username = (String) request.getSession().getAttribute("authenticated_user");
		final User user = userDao.getUserByUsername(username);
		final boolean deleteAlmSetting = almSettingBO.deleteALmSettingByUserId(user.getId());
		if (deleteAlmSetting) {
			final AlmSettingForm almSettForm = new AlmSettingForm();
			almSettForm.setHasAlmCredentials(false);
			return new ModelAndView("almsettings", "almSettingForm", almSettForm);
		} else {
			final AlmSetting almSetting = almSettingBO.getAlmSettingByUserName(username);
			final AlmSettingForm almSettForm = getAlmSettingFormValues(almSetting);
			almSettForm.setMessage("Could not be deleted!");
			return new ModelAndView("almsettings", "almSettingForm", almSettForm);
		}
	}

	/**
	 * Maps entity object into form object.
	 *
	 * @param almSetting
	 * @return AlmSettingForm
	 */
	private AlmSettingForm getAlmSettingFormValues(final AlmSetting almSetting) {
		try {
			final AlmSettingForm almSettingForm = new AlmSettingForm();
			if (almSetting.getAlmSettingId() == 0) {
				almSettingForm.setHasAlmCredentials(false);
			} else {
				almSettingForm.setHasAlmCredentials(true);
				almSettingForm.setQcActive("YES");
				almSettingForm.setQcAlmSettingIdForOptik(String.valueOf(almSetting.getAlmSettingId()));
				almSettingForm.setQcDomainName(almSetting.getDomainName());
				almSettingForm.setQcLoginName(almSetting.getAlmLoginName());
				almSettingForm.setQcPassword(almSetting.getAlmPassword());
				almSettingForm.setQcProjectName(almSetting.getProjectName());
				almSettingForm.setQcUrl(almSetting.getServerUrl());
			}
			return almSettingForm;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			final AlmSettingForm almSettingForm = new AlmSettingForm();
			almSettingForm.setHasAlmCredentials(false);
			return almSettingForm;
		}
	}

	private AlmSetting getAlmSettingEntity(final AlmSettingForm almSettingForm) {
		final AlmSetting almSetting = new AlmSetting();
		try {
			almSetting.setAlmLoginName(almSettingForm.getQcLoginName());
			almSetting.setAlmPassword(almSettingForm.getQcPassword());
			almSetting.setDomainName(almSettingForm.getQcDomainName());
			almSetting.setProjectName(almSettingForm.getQcProjectName());
			almSetting.setServerUrl(almSettingForm.getQcUrl());

			if (almSettingForm.getQcActive() != null && almSettingForm.getQcActive().equals("Y")) {
				almSetting.setIsActive("Y");
			} else {
				almSetting.setIsActive("N");
			}
			return almSetting;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return new AlmSetting();
		}
	}
}
