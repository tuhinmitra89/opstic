package com.capgemini.ip.mavuno.controller;

import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.service.LoginHelper;
import com.capgemini.ip.mavuno.service.bean.form.ResetPasswordForm;
import com.capgemini.ip.mavuno.validator.authorization.LoginValidator;

/**
 * The Class ResetPasswordController.
 */
@Controller
public class ResetPasswordController {

	/** The login validator. */
	@Autowired
	private LoginValidator loginValidator;

	/** The login helper. */
	@Autowired
	private LoginHelper loginHelper;

	/**
	 * Login page.
	 *
	 * @param resetPasswordForm
	 *            the reset password form
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param request
	 *            the request
	 * @return the model and view
	 */
	@RequestMapping(value = "/viewResetPassword", method = RequestMethod.GET)
	public ModelAndView loginPage(@ModelAttribute final ResetPasswordForm resetPasswordForm, @ModelAttribute final User user,
		final BindingResult bindingResult, final HttpServletRequest request) {
		final Map<String, Object> model = new HashMap<String, Object>();
		model.put("user", user);
		model.put("resetPasswordForm", resetPasswordForm);
		return new ModelAndView("resetPassword", "model", model);
	}

	/**
	 * Forgot page.
	 *
	 * @param resetPasswordForm
	 *            the reset password form
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param request
	 *            the request
	 * @return the model and view
	 */
	@RequestMapping(value = "/viewForgotPassword", method = RequestMethod.GET)
	public ModelAndView forgotPage(@ModelAttribute final ResetPasswordForm resetPasswordForm, @ModelAttribute final User user,
		final BindingResult bindingResult, final HttpServletRequest request) {
		final Map<String, Object> model = new HashMap<String, Object>();
		model.put("user", user);
		model.put("resetPasswordForm", resetPasswordForm);
		return new ModelAndView("forgotPassword", "model", model);
	}

	/**
	 * Reset password.
	 *
	 * @param user
	 *            the user
	 * @param resetPasswordForm
	 *            the reset password form
	 * @param bindingResult
	 *            the binding result
	 * @param request
	 *            the request
	 * @param errors
	 *            the errors
	 * @param map
	 *            the map
	 * @return the model and view
	 */
	@RequestMapping(value = "/resetPassword", method = RequestMethod.POST)
	public ModelAndView resetPassword(@ModelAttribute final User user, @ModelAttribute final ResetPasswordForm resetPasswordForm,
		final BindingResult bindingResult, final HttpServletRequest request, final Errors errors, final ModelMap map) {

		if (resetPasswordForm.isFormForgotPasswordPage()) {
			this.loginValidator.validateForgotPassword(resetPasswordForm, errors);
			if (errors.hasErrors()) {
				return new ModelAndView("forgotPassword", "resetPasswordForm", resetPasswordForm);
			} else {
				final String result = this.loginHelper.updateForgottenPassword(resetPasswordForm);
				if (result.equals("success")) {
					map.addAttribute("successView", "Password changed successfully. Please login with your new password.");
					return new ModelAndView("forgotPassword", "user", new User());
				} else if (result.equals("failed")) {
					errors.rejectValue("username", "wrong-username", "User Doesn't Exist. Please provide correct UserName");
					return new ModelAndView("forgotPassword", "resetPasswordForm", resetPasswordForm);
				} else {
					errors.rejectValue("currentPassword", "wrong-password", "Wrong paassword entered");
					return new ModelAndView("forgotPassword", "resetPasswordForm", resetPasswordForm);
				}
			}
		} else {
			this.loginValidator.validateResetPassword(resetPasswordForm, errors);
			if (errors.hasErrors()) {
				return new ModelAndView("resetPassword", "resetPasswordForm", resetPasswordForm);
			} else {
				final String result = this.loginHelper.updatePassword(resetPasswordForm);
				if (result.equals("success")) {
					map.addAttribute("successView",
						"Password changed successfully. Please logout and login with your new password.");
					return new ModelAndView("resetPassword", "user", new User());
				} else if (result.equals("failed")) {
					errors.rejectValue("username", "wrong-username", "User Doesn't Exist. Please provide correct UserName");
					return new ModelAndView("resetPassword", "resetPasswordForm", resetPasswordForm);
				} else {
					errors.rejectValue("currentPassword", "wrong-password", "Wrong paassword entered");
					return new ModelAndView("resetPassword", "resetPasswordForm", resetPasswordForm);
				}
			}
		}

	}
}
