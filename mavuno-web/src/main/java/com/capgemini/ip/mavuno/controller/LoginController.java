package com.capgemini.ip.mavuno.controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.service.LoginHelper;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.SessionExpirationUtility;
import com.capgemini.ip.mavuno.validator.authorization.LoginValidator;

/**
 * The Class LoginController.
 */
@Controller
public class LoginController {
	/** The logger. */
	private static final Logger logger = Logger.getLogger(LoginController.class);

	/** The login validator. */
	@Autowired
	private LoginValidator loginValidator;

	/** The login helper. */
	@Autowired
	private LoginHelper loginHelper;

	/**
	 * Process login.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param request
	 *            the request
	 * @param errors
	 *            the errors
	 * @return the model and view
	 */
	@RequestMapping(value = "/processLogin", method = RequestMethod.POST)
	public ModelAndView processLogin(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletRequest request, final Errors errors) {
		boolean redirectToLandingPage = false;
		user.setUsername(new String(Base64.decodeBase64(user.getUsername())));
		user.setPassword(new String(Base64.decodeBase64(user.getPassword())));
		this.loginValidator.validate(user, errors);
		if (errors.hasErrors()) {
			redirectToLandingPage = false;
			user.setUserLoginFlag(false);
		} else {
			if (this.loginHelper.authenticateUser(user)) {
				if (user.isLockIndicator()) {
					logger.info("User seems to be locked. User Name " + user.getUsername());
					errors.rejectValue("error", "errorClass", "User seems to be locked. Contact admin.");
				} else {
					// if (user.isLoginIndicator()) {
					final SessionExpirationUtility sessionExpirationUtility = SessionExpirationUtility.getInstance();
					if (user.getSessionId() != null) {
						sessionExpirationUtility.add(user.getUsername(), user.getSessionId());
					}
					logger.info("Older session" + user.getSessionId() + " New ssession " + request.getSession().getId());
					request.getSession().setAttribute("authenticated_user", user.getUsername());
					request.getSession().setAttribute("authenticated_user_role", user.getRole().getRoleName());
					request.getSession().setAttribute("isEmailNotify", KeyConstants.EMAIL_NOTIFICATION_SWITCH);

					if (user.getSubOrganization() != null) {
						request.getSession().setAttribute("authenticated_user_organization",
							user.getSubOrganization().getOrganization().getName());
						request.getSession()
						.setAttribute("authenticated_user_subOrganization", user.getSubOrganization().getName());
					}
					user.setSessionId(request.getSession().getId());
					user.setLoginIndicator(true);
					redirectToLandingPage = true;
				}
			} else {
				request.getSession().setAttribute("authenticated_user", StringUtils.EMPTY);
				request.getSession().setAttribute("authenticated_user_role", StringUtils.EMPTY);
				request.getSession().setAttribute("authenticated_user_organization", StringUtils.EMPTY);
				request.getSession().setAttribute("authenticated_user_subOrganization", StringUtils.EMPTY);
				if (user.isLockIndicator()) {
					logger.info("User seems to be locked. User Name " + user.getUsername());
					errors.rejectValue("error", "errorClass", "User seems to be locked. Contact admin.");
				} else {
					logger.info("Unable to authenticate the user. User Name " + user.getUsername());
					errors.rejectValue("error", "errorClass", "Unable to authenticate the user.");
				}
				user.setUserLoginFlag(false);
			}
		}

		if (redirectToLandingPage) {
			this.loginHelper.updateUser(user);
			if (user.getLanguage() != null && user.getLanguage().equals("Select")) {
				user.setLanguage("en");
			}
			logger.info(request.getRemoteAddr() + " : User login process successful. User Name - " + user.getUsername());
			return new ModelAndView("redirect:/findLandingPage.htm?lang=" + user.getLanguage());
		} else {
			return new ModelAndView("landing", "user", user);

		}

	}

	/**
	 * Process log out.
	 *
	 * @param request
	 *            the request
	 * @return the model and view
	 */
	@RequestMapping(value = "/processLogOut", method = RequestMethod.GET)
	public ModelAndView processLogOut(final HttpServletRequest request) {

		final String userRole = (String) request.getSession().getAttribute("authenticated_user_role");
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		if (StringUtils.isNotEmpty(userRole)) {
			this.loginHelper.proccessLogout(userName);
		}
		if (userName != null) {
			logger.info(request.getRemoteAddr() + " : User logout process successful. User Name - "
				+ (String) request.getSession().getAttribute("authenticated_user"));
		} else {
			logger.info(request.getRemoteAddr() + " : User logout process successful.");
		}
		final HttpSession session = request.getSession(false);
		if (session != null) {
			session.invalidate();
		}
		return new ModelAndView("redirect:landing");
	}
}
