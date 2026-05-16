package com.capgemini.ip.mavuno.controller;

import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.User;

/**
 * The Class LandingPageController.
 */
@Controller
public class LandingPageController {

	/**
	 * Find landing page.
	 *
	 * @param request
	 *            the request
	 * @return the model and view
	 */
	@RequestMapping(value = "/findLandingPage", method = RequestMethod.GET)
	public ModelAndView findLandingPage(final HttpServletRequest request) {
		final String authenticatedUser = (String) request.getSession().getAttribute("authenticated_user");
		if (StringUtils.isEmpty(authenticatedUser)) {
			return new ModelAndView("landing", "user", new User());
		} else {
			final String userRole = (String) request.getSession().getAttribute("authenticated_user_role");
			if (userRole.equals("ADMIN") || userRole.equals("USER")) {
				return new ModelAndView("home");
			} else {
				return new ModelAndView("redirect:/listOrganizations");
			}
		}
	}

}
