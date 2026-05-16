package com.capgemini.ip.mavuno.controller;

import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.ErrorKeywords;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.ErrorKeywordService;

@Controller
public class ErrorKeywordController {

	private final Logger logger = Logger.getLogger(ErrorKeywordController.class);

	@Autowired
	private UserDAO userDAO;

	@Autowired
	private ErrorKeywordService errorKeywordService;

	@RequestMapping(value = "listErrorKeyword")
	public String listErrorKeywords(final ModelMap modelMap, final HttpServletRequest request) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("ADMIN")) {
			return "home";
		}
		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final User user = userDAO.getUserByUsername(userName);

			final long subOrganizationId = user.getSubOrganization().getId();
			final List<ErrorKeywords> errorKeywordList = errorKeywordService.getErrorKeywordListBySuborId(subOrganizationId);
			modelMap.addAttribute("errorKeywordList", errorKeywordList);
			return "listErrorKeywords";
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return null;
		}
	}

	@RequestMapping(value = "/showAddErrorKeyword", method = RequestMethod.GET)
	public ModelAndView showAddErrorKeywords() {
		final ErrorKeywords errorKeywords = new ErrorKeywords();
		return new ModelAndView("errorKeywords", "errorKeywords", errorKeywords);
	}

	@RequestMapping(value = "/addErrorKeywords", method = RequestMethod.POST)
	public ModelAndView addErrorKeyword(@ModelAttribute final ErrorKeywords errorKeywords, final Errors errors,
		final HttpServletRequest request) {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final User user = userDAO.getUserByUsername(userName);
		user.setSubOrganization(user.getSubOrganization());
		errorKeywords.setSubOrganization(user.getSubOrganization());

		try {
			final boolean isKeywordExistent = errorKeywordService.isErrorKeywordExistent(errorKeywords);

			if (!isKeywordExistent) {
				errorKeywordService.saveErrorKeyword(errorKeywords, user.getSubOrganization().getId());
			}
			final List<ErrorKeywords> listErrorKeywords = errorKeywordService.getErrorKeywordListBySuborId(user
				.getSubOrganization().getId());
			return new ModelAndView("listErrorKeywords", "errorKeywordList", listErrorKeywords);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			final List<ErrorKeywords> listErrorKeywords = errorKeywordService.getErrorKeywordListBySuborId(user
				.getSubOrganization().getId());
			return new ModelAndView("listErrorKeywords", "errorKeywordList", listErrorKeywords);
		}
	}

	@RequestMapping(value = "deleteErrorKeywords")
	public ModelAndView deleteErrorKeywords(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.errorKeywordService.deleteErrorKeyword(id);
		modelMap.addAttribute("successView", "Error Keyword Deleted successfully");
		return new ModelAndView("redirect:listErrorKeyword");
	}

	@RequestMapping(value = "/getUpdateErrorKeywordPage")
	public ModelAndView updateGrid(@RequestParam(value = "id", required = true) final Long id) throws ServletException {
		final ErrorKeywords errorKeywords = this.errorKeywordService.getErrorKeywordById(id);
		return new ModelAndView("updateErrorKeyword", "errorKeywords", errorKeywords);
	}

	@RequestMapping(value = "/updateErrorKeyword")
	public ModelAndView updateGrid(@ModelAttribute final ErrorKeywords errorKeywords, final Errors errors,
		final HttpServletRequest request) throws ServletException {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final User user = userDAO.getUserByUsername(userName);
		errorKeywords.setSubOrganization(user.getSubOrganization());
		this.errorKeywordService.saveErrorKeyword(errorKeywords, user.getSubOrganization().getId());
		return new ModelAndView("redirect:listErrorKeyword");
	}
}
