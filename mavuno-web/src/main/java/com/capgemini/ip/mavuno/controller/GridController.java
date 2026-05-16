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

import com.capgemini.ip.mavuno.persistence.entity.Grid;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.service.GridService;

@Controller
public class GridController {

	@Autowired
	private UserDAO userDAO;

	@Autowired
	private GridService gridService;

	private final Logger logger = Logger.getLogger(GridController.class);

	@RequestMapping(value = "listGrid")
	public String listGrid(final ModelMap modelMap, final HttpServletRequest request) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("ADMIN")) {
			return "home";
		}
		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final User user = userDAO.getUserByUsername(userName);

			final long subOrganizationId = user.getSubOrganization().getId();
			final List<Grid> gridList = gridService.getGridDetailsBySubOrgId(subOrganizationId);
			modelMap.addAttribute("gridList", gridList);
			return "listGrid";
		} catch (final Exception e) {
			logger.error(e.getMessage());
			return null;
		}
	}

	@RequestMapping(value = "/showAddGrid", method = RequestMethod.GET)
	public ModelAndView showAddGrid() {
		final Grid grid = new Grid();
		return new ModelAndView("grid", "grid", grid);
	}

	@RequestMapping(value = "/addGrid", method = RequestMethod.POST)
	public ModelAndView addGrid(@ModelAttribute final Grid grid, final Errors errors, final HttpServletRequest request) {

		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final User user = userDAO.getUserByUsername(userName);
		grid.setSubOrganization(user.getSubOrganization());
		final boolean isGridAdded = gridService.addGrid(grid);
		if (isGridAdded) {
			final List<Grid> gridList = gridService.getGridDetailsBySubOrgId(user.getSubOrganization().getId());
			return new ModelAndView("listGrid", "gridList", gridList);
		} else {
			return null;
		}
	}

	@RequestMapping(value = "/updateGridPageUrl")
	public ModelAndView updateGrid(@RequestParam(value = "id", required = true) final Long id) throws ServletException {
		final Grid grid = this.gridService.getGridById(id);
		return new ModelAndView("updateGridPage", "grid", grid);
	}

	@RequestMapping(value = "deleteGrid")
	public ModelAndView deleteGrid(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.gridService.deleteGrid(id);
		modelMap.addAttribute("successView", "Grid Deleted successfully");
		return new ModelAndView("redirect:listGrid");
	}

	@RequestMapping(value = "/updateGrid")
	public ModelAndView updateGrid(@ModelAttribute final Grid grid, final Errors errors, final HttpServletRequest request)
		throws ServletException {
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final User user = userDAO.getUserByUsername(userName);
		grid.setSubOrganization(user.getSubOrganization());
		gridService.addGrid(grid);
		return new ModelAndView("redirect:listGrid");
	}
}
