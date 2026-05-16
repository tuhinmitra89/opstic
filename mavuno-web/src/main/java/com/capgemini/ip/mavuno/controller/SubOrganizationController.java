package com.capgemini.ip.mavuno.controller;

import java.io.IOException;
import java.util.List;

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
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.Organization;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.service.OrganizationHelper;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationHelper;
import com.capgemini.ip.mavuno.service.bean.form.SubOrganizationForm;
import com.capgemini.ip.mavuno.validator.authorization.SubOrganizationValidator;

/**
 * The Class SubOrganizationController.
 */
@Controller
public class SubOrganizationController {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(SubOrganizationController.class);

	/** The sub organization helper. */
	@Autowired
	private SubOrganizationHelper subOrganizationHelper;

	/** The sub organization validator. */
	@Autowired
	private SubOrganizationValidator subOrganizationValidator;

	/** The organization helper. */
	@Autowired
	private OrganizationHelper organizationHelper;

	/**
	 * Show sub organization page.
	 *
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/subOrganization")
	public ModelAndView showSubOrganizationPage(final HttpServletRequest request) throws ServletException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return new ModelAndView("home");
		}
		final SubOrganizationForm subOrganizationForm = new SubOrganizationForm();
		return new ModelAndView("subOrganization", "subOrganizationForm", subOrganizationForm);
	}

	/**
	 * Adds the sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 * @param modelMap
	 *            the model map
	 * @param errors
	 *            the errors
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/addSubOrganization")
	public ModelAndView addSubOrganization(@ModelAttribute final SubOrganizationForm subOrganization, final ModelMap modelMap,
		final HttpServletRequest httpRequest, final Errors errors) throws ServletException {

		this.subOrganizationValidator.validate(subOrganization, errors);
		final String subOrganizationName = (String) httpRequest.getSession().getAttribute("authenticated_user_subOrganization");

		boolean isDuplicate = false;
		final List<SubOrganization> suborganizationList = subOrganizationHelper.getSubOrganizationByName(subOrganizationName);
		if (suborganizationList.size() > 0) {
			isDuplicate = true;
		}
		if (errors.hasErrors() || isDuplicate) {
			modelMap.addAttribute("errorView", "Sub Organization Not Added");
			return new ModelAndView("subOrganization", "subOrganization", subOrganization);
		} else {
			this.subOrganizationHelper.addSubOrganization(subOrganization);
			modelMap.addAttribute("successView", "Sub Organization Added successfully");
			return new ModelAndView("redirect:listSubOrganizations");
		}
	}

	/**
	 * List sub organizations.
	 *
	 * @param modelMap
	 *            the model map
	 * @return the string
	 */
	@RequestMapping(value = "listSubOrganizations")
	public String listSubOrganizations(final HttpServletRequest request, final ModelMap modelMap) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return "home";
		}
		modelMap.addAttribute("subOrganizationList", this.subOrganizationHelper.getSubOrganizations());
		return "listSubOrganizations";
	}


	/**
	 * Delete sub organization.
	 *
	 * @param id
	 *            the id
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */
	@RequestMapping(value = "deleteSubOrganization")
	public ModelAndView deleteSubOrganization(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.subOrganizationHelper.deleteSubOrganization(id);
		modelMap.addAttribute("successView", "Sub Organization Deleted successfully");
		return new ModelAndView("redirect:listSubOrganizations");
	}


	/**
	 * Update sub organization page.
	 *
	 * @param id
	 *            the id
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/updateSubOrganizationPage")
	public ModelAndView updateSubOrganizationPage(@RequestParam(value = "id", required = true) final Long id)
		throws ServletException {
		final SubOrganization subOrganization = this.subOrganizationHelper.getSubOrganizationById(id);
		return new ModelAndView("updateSubOrganizationPage", "subOrganization", subOrganization);
	}


	/**
	 * Update sub organization.
	 *
	 * @param subOrganization
	 *            the sub organization
	 * @param modelMap
	 *            the model map
	 * @param errors
	 *            the errors
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "updateSubOrganization")
	public ModelAndView updateSubOrganization(@ModelAttribute final SubOrganization subOrganization, final ModelMap modelMap,
		final Errors errors) throws ServletException {
		final boolean updateCurrentUserCount = false;
		this.subOrganizationHelper.updateSubOrganization(subOrganization, updateCurrentUserCount);
		modelMap.addAttribute("successView", "Sub Organization Updated successfully");
		return new ModelAndView("redirect:listSubOrganizations");
	}


	/**
	 * Gets the sub organization by org id.
	 *
	 * @param organizationId
	 *            the organization id
	 * @return the sub organization by org id
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getSubOrganizationByOrgId/{organizationId}", method = RequestMethod.GET)
	public @ResponseBody String getSubOrganizationByOrgId(@PathVariable final String organizationId) throws ServletException {
		final Long id = Long.parseLong(organizationId);

		final Organization organization = this.organizationHelper.getOrganizationById(id);

		String json = null;
		final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
		try {
			json = ow.writeValueAsString(organization.getSuborganizations());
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
