package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.User;

/**
 * The Class MavunoHelpController.
 */
@Controller
public class MavunoHelpController {

	/**
	 * Move to help.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/help", method = RequestMethod.GET)
	public ModelAndView moveToHelp(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletResponse response) throws IOException {
		return new ModelAndView("help");
	}

	/**
	 * Move to contact us.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/contactus", method = RequestMethod.GET)
	public ModelAndView moveToContactUs(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletResponse response) throws IOException {
		return new ModelAndView("contactus");
	}

	/**
	 * Key.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/keyWords", method = RequestMethod.GET)
	public ModelAndView key(@ModelAttribute final User user, final BindingResult bindingResult, final HttpServletResponse response) {
		return new ModelAndView("keyWords");
	}

	/**
	 * Tutorial.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/tutorial", method = RequestMethod.GET)
	public ModelAndView tutorial(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletResponse response) {
		return new ModelAndView("tutorial");
	}

	/**
	 * Execution tutorial.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/executiontutorial", method = RequestMethod.GET)
	public ModelAndView executionTutorial(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletResponse response) {
		return new ModelAndView("executiontutorial");
	}

	/**
	 * Faq.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/faq", method = RequestMethod.GET)
	public ModelAndView faq(@ModelAttribute final User user, final BindingResult bindingResult, final HttpServletResponse response) {
		return new ModelAndView("faq");
	}


	/**
	 * Aboutus.
	 *
	 * @param user
	 *            the user
	 * @param bindingResult
	 *            the binding result
	 * @param response
	 *            the response
	 * @return the model and view
	 */
	@RequestMapping(value = "/aboutus", method = RequestMethod.GET)
	public ModelAndView aboutus(@ModelAttribute final User user, final BindingResult bindingResult,
		final HttpServletResponse response) {
		return new ModelAndView("aboutus");
	}

}
