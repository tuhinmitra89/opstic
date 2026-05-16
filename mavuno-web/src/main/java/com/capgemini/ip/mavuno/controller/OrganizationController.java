package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.ObjectWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.Organization;
import com.capgemini.ip.mavuno.persistence.service.OrganizationHelper;
import com.capgemini.ip.mavuno.validator.authorization.OrganizationValidator;

/**
 * The Class OrganizationController.
 */
@Controller
public class OrganizationController {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(OrganizationController.class);

	/** The organization helper. */
	@Autowired
	private OrganizationHelper organizationHelper;

	/** The organization validator. */
	@Autowired
	private OrganizationValidator organizationValidator;

	/**
	 * Show organization page.
	 *
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/organization")
	public ModelAndView showOrganizationPage(final HttpServletRequest request) throws ServletException {
		final Organization organization = new Organization();
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return new ModelAndView("home");
		}
		return new ModelAndView("organization", "organization", organization);
	}

	/**
	 * Adds the organization.
	 *
	 * @param organization
	 *            the organization
	 * @param modelMap
	 *            the model map
	 * @param errors
	 *            the errors
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/addOrganization")
	public ModelAndView addOrganization(@ModelAttribute final Organization organization, final ModelMap modelMap,
		final Errors errors) throws ServletException {

		this.organizationValidator.validate(organization, errors);
		if (errors.hasErrors()) {
			modelMap.addAttribute("errorView", "Organization Not Added");
			return new ModelAndView("organization", "organization", organization);
		} else {
			this.organizationHelper.addOrganization(organization);
			modelMap.addAttribute("successView", "Organization Added successfully");
			return new ModelAndView("redirect:listOrganizations");
		}


	}


	/**
	 * List organizations.
	 *
	 * @param modelMap
	 *            the model map
	 * @return the string
	 */
	@RequestMapping(value = "listOrganizations")
	public String listOrganizations(final HttpServletRequest request, final ModelMap modelMap) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return "home";
		}
		modelMap.addAttribute("organizationList", this.organizationHelper.getOrganizations());
		return "listOrganizations";
	}


	/**
	 * Delete organization.
	 *
	 * @param id
	 *            the id
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */
	@RequestMapping(value = "deleteOrganization")
	public ModelAndView deleteOrganization(@RequestParam(value = "id", required = true) final String id, final ModelMap modelMap) {
		this.organizationHelper.deleteOrganization(id);
		modelMap.addAttribute("successView", "Organization Deleted successfully");
		return new ModelAndView("redirect:listOrganizations");
	}


	/**
	 * Update organization page.
	 *
	 * @param id
	 *            the id
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/updateOrganizationPage")
	public ModelAndView updateOrganizationPage(@RequestParam(value = "id", required = true) final String id)
		throws ServletException {
		final Organization organization = this.organizationHelper.getOrganizationById(Long.parseLong(id));
		return new ModelAndView("updateOrganizationPage", "organization", organization);
	}


	/**
	 * Update organization.
	 *
	 * @param organization
	 *            the organization
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "updateOrganization")
	public ModelAndView updateOrganization(@ModelAttribute final Organization organization, final ModelMap modelMap)
		throws ServletException {
		this.organizationHelper.updateOrganization(organization);
		modelMap.addAttribute("successView", "Organization Updated successfully");
		return new ModelAndView("redirect:listOrganizations");
	}


	/**
	 * Gets the all organizations.
	 *
	 * @return the all organizations
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getAllOrganizations", method = RequestMethod.GET)
	public @ResponseBody String getAllOrganizations() throws ServletException {
		String json = null;
		final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
		try {
			json = ow.writeValueAsString(this.organizationHelper.getOrganizations());
		} catch (final JsonGenerationException e) {
			logger.error(e.getMessage(), e);
		} catch (final JsonMappingException e) {
			logger.error(e.getMessage(), e);
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		}

		return json;

	}

}
