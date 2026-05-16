package com.capgemini.ip.mavuno.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.commons.lang3.StringUtils;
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
import com.capgemini.ip.mavuno.persistence.entity.Role;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.service.UserService;
import com.capgemini.ip.mavuno.service.bean.BatchResultVO;
import com.capgemini.ip.mavuno.service.bean.UserProfileVO;
import com.capgemini.ip.mavuno.service.bean.form.UserForm;
import com.capgemini.ip.mavuno.service.encryption.EncryptionService;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;

/**
 * The Class UserController.
 */
@Controller
public class UserController {

	/** The logger. */
	private static final org.apache.log4j.Logger logger = org.apache.log4j.Logger.getLogger(UserController.class);

	@Autowired
	BatchExecutionBO batchExecutionBO;

	/** The user service. */
	@Autowired
	private UserService userService;

	/** The encryption service. */
	@Autowired
	private EncryptionService encryptionService;

	/**
	 * Contract page.
	 *
	 * @return the model and view
	 */
	@RequestMapping(value = "/user", method = RequestMethod.GET)
	public ModelAndView contractPage(final HttpServletRequest request) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (role.equals("USER")) {
			return new ModelAndView("home");
		}
		final UserForm userForm = new UserForm();
		return new ModelAndView("user", "userForm", userForm);
	}

	/**
	 * Creates the contract.
	 *
	 * @param userForm
	 *            the user form
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/addUser")
	public ModelAndView createContract(@ModelAttribute final UserForm userForm, final Errors errors, final ModelMap modelMap)
		throws ServletException {

		String status = null;
		if (!userForm.getPassword().equals(userForm.getConfirmPassword())) {
			status = "Passowrd Mismatch.";
			errors.rejectValue("confirmPassword", "password-mismatch", status);
		}
		final User user = this.userService.getUserByUsername(userForm.getUsername());
		if (user != null) {
			status = "UserName already exists. Please choose another UserName";
			errors.rejectValue("username", "username-exist", status);
		}
		if (null == status) {
			status = this.userService.addUser(userForm);
			if (!status.equals("success")) {
				errors.rejectValue("maxUserCount", "maxUserReached", status);
			}
		}
		if (StringUtils.equals("success", status)) {
			modelMap.addAttribute("successView", "User created successfully");
			return new ModelAndView("redirect:listUser");
		} else {
			return new ModelAndView("user", "userForm", userForm);
		}
	}

	/**
	 * List users.
	 *
	 * @param modelMap
	 *            the model map
	 * @param request
	 *            the request
	 * @return the string
	 */
	@RequestMapping(value = "listUser")
	public String listUsers(final ModelMap modelMap, final HttpServletRequest request) {
		final String userRole = (String) request.getSession().getAttribute("authenticated_user_role");
		if (userRole.equals("USER")) {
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
		modelMap.addAttribute("userList", this.userService.getAllUsers(user));
		return "listUser";
	}


	/**
	 * Delete user.
	 *
	 * @param id
	 *            the id
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */
	@RequestMapping(value = "deleteUser")
	public ModelAndView deleteUser(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.userService.deleteUser(id);
		modelMap.addAttribute("successView", "User Deleted successfully");
		return new ModelAndView("redirect:listUser");
	}


	/**
	 * Update user page.
	 *
	 * @param id
	 *            the id
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/updateUserPage")
	public ModelAndView updateUserPage(@RequestParam(value = "id", required = true) final Long id) throws ServletException {
		final User user = this.userService.getUserById(id);
		user.setPassword(null);
		return new ModelAndView("updateUserPage", "user", user);
	}


	/**
	 * Update user.
	 *
	 * @param userForm
	 *            the user form
	 * @param errors
	 *            the errors
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "updateUser")
	public ModelAndView updateUser(@ModelAttribute final User userForm, final Errors errors, final ModelMap modelMap)
		throws ServletException {
		String status = "success";
		final User user = this.userService.getUserByUsername(userForm.getUsername());
		if (user != null && !user.getId().equals(userForm.getId())) {
			errors.rejectValue("username", "username-exist", "UserName already exists. Please choose another UserName");
			status = "error";
		}
		if (StringUtils.equals("success", status)) {
			userForm.setPassword(this.encryptionService.encode(userForm.getPassword()));
			this.userService.updateUser(userForm);
			modelMap.addAttribute("successView", "User Updated successfully");
			return new ModelAndView("redirect:listUser");
		} else {
			return new ModelAndView("updateUserPage", "userForm", userForm);
		}
	}

	/**
	 * Validate user name.
	 *
	 * @param username
	 *            the username
	 * @return the string
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/validateUserName/{username}", method = RequestMethod.GET)
	public @ResponseBody String validateUserName(@PathVariable final String username) throws ServletException {
		final User user = this.userService.getUserByUsername(username);
		String json = null;
		final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
		try {
			json = ow.writeValueAsString(user);
		} catch (final JsonGenerationException e) {
			e.printStackTrace();
		} catch (final JsonMappingException e) {
			e.printStackTrace();
		} catch (final IOException e) {
			e.printStackTrace();
		}
		return json;
	}

	/**
	 * Forgot password.
	 *
	 * @param key
	 *            the key
	 * @param request
	 *            the request
	 * @param response
	 *            the response
	 */
	@RequestMapping(value = "/external/reset/{key}", method = RequestMethod.GET)
	public void forgotPassword(@PathVariable final String key, final HttpServletRequest request, final HttpServletResponse response) {
		try {
			response.sendRedirect("../../viewResetPassword");
		} catch (final IOException e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = "myProfile", method = RequestMethod.GET)
	public ModelAndView vieProfile(final HttpServletRequest request, final HttpServletResponse response, final ModelMap modelMap) {
		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final UserProfileVO userProfileVO = this.userService.getUserProfileVO(userName);
			return new ModelAndView("userProfile", "userProfileVO", userProfileVO);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return null;
	}


	@RequestMapping(value = "searchBatch", method = RequestMethod.POST)
	public ModelAndView searchBatch(@ModelAttribute("userProfileVO") final UserProfileVO userProfileVO,
		final HttpServletRequest request, final HttpServletResponse response, final ModelMap modelMap) {
		try {
			final String userName = (String) request.getSession().getAttribute("authenticated_user");
			final List<BatchResultVO> batchResultVOList = this.batchExecutionBO.searchBatchesForUser(userName, userProfileVO);
			return new ModelAndView("resultBatch", "batchResultVOList", batchResultVOList);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return new ModelAndView("resultBatch", "batchResultVOList", new ArrayList<BatchResultVO>());
	}
}
