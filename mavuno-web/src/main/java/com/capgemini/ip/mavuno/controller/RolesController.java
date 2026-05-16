package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.ServletException;

import org.apache.log4j.Logger;
import org.codehaus.jackson.JsonGenerationException;
import org.codehaus.jackson.map.JsonMappingException;
import org.codehaus.jackson.map.ObjectMapper;
import org.codehaus.jackson.map.ObjectWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.capgemini.ip.mavuno.persistence.service.RoleService;

/**
 * The Class RolesController.
 */
@Controller
public class RolesController {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(RolesController.class);

	/** The role service. */
	@Autowired
	private RoleService roleService;

	/**
	 * Gets the roles.
	 *
	 * @return the roles
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/getRoles", method = RequestMethod.GET)
	public @ResponseBody String getRoles() throws ServletException {
		String json = null;
		final ObjectWriter ow = new ObjectMapper().writer().withDefaultPrettyPrinter();
		try {
			json = ow.writeValueAsString(this.roleService.getRoles());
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
