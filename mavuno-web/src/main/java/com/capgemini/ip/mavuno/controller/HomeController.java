package com.capgemini.ip.mavuno.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;

/**
 * The Class HomeController.
 */
@Controller
public class HomeController {

	/** The execution bean. */
	@Autowired
	private ExecutionBean executionBean;

	@Autowired
	private AlmSettingBO almSettingBO;

	/**
	 * Start recording.
	 *
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/newRecording")
	public ModelAndView startRecording(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("USER")) {
			return new ModelAndView("home");
		}
		return new ModelAndView("newRecording");
	}

	/**
	 * Start execution.
	 *
	 * @param request
	 *            the request
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/execution")
	public ModelAndView startExecution(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("USER")) {
			return new ModelAndView("home");
		}
		final ExecutionBean executionBeanRet = new ExecutionBean();
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final AlmSetting almSetting = almSettingBO.isUserAdminALMEnabled(userName);
		if (almSetting.getAlmSettingId() != 0) {
			executionBeanRet.setShowAlm(true);
		} else {
			executionBeanRet.setShowAlm(false);
		}

		return new ModelAndView("execution", "executionBean", executionBeanRet);
	}

	/**
	 * Start execution ui.
	 *
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/executionUI")
	public ModelAndView startExecutionUI(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("USER")) {
			return new ModelAndView("home");
		}
		return new ModelAndView("uiexecution", "executionBean", new ExecutionBean());
	}

	/**
	 * Start execution functional ui.
	 *
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/executionFunctionalUI")
	public ModelAndView startExecutionFunctionalUI(final HttpServletRequest request, final HttpServletResponse response)
		throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("USER")) {
			return new ModelAndView("home");
		}
		final ExecutionBean executionBeanRet = new ExecutionBean();
		final String userName = (String) request.getSession().getAttribute("authenticated_user");
		final AlmSetting almSetting = almSettingBO.isUserAdminALMEnabled(userName);
		if (almSetting.getAlmSettingId() != 0) {
			executionBeanRet.setShowAlm(true);
		} else {
			executionBeanRet.setShowAlm(false);
		}
		return new ModelAndView("uifunctionalexecution", "executionBean", executionBeanRet);
	}

	/**
	 * Show results.
	 *
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/results")
	public ModelAndView showResults(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (role.equals("GLOBAL_ADMIN")) {
			return new ModelAndView("home");
		}
		return new ModelAndView("results");
	}

	/**
	 * Object inspection.
	 *
	 * @param response
	 *            the response
	 * @return the model and view
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	@RequestMapping(value = "/objectspy")
	public ModelAndView objectInspection(final HttpServletResponse response) throws IOException {
		return new ModelAndView("objectspy");
	}

	/*
	 * @RequestMapping(value = "/home") public ModelAndView
	 * onLogin(@ModelAttribute final Login login, final HttpServletRequest
	 * request, final Errors errors) throws ServletException { return new
	 * ModelAndView("home"); }
	 */

	/**
	 * Gets the execution bean.
	 *
	 * @return the executionBean
	 */
	public ExecutionBean getExecutionBean() {
		return this.executionBean;
	}

	/**
	 * Sets the execution bean.
	 *
	 * @param executionBean
	 *            the executionBean to set
	 */
	public void setExecutionBean(final ExecutionBean executionBean) {
		this.executionBean = executionBean;
	}

	/**
	 * returnDashBoard
	 *
	 * @param response
	 * @return
	 * @throws IOException
	 */
	@RequestMapping(value = "/returnDashboard")
	public ModelAndView returnDashBoard(final HttpServletResponse response) throws IOException {
		return new ModelAndView("results");
	}

	/**
	 * returnSummary
	 *
	 * @param response
	 * @return
	 * @throws IOException
	 */
	@RequestMapping(value = "/returnSummary")
	public ModelAndView returnSummary(final HttpServletResponse response) throws IOException {
		return new ModelAndView("summary");
	}

	@RequestMapping(value = "/benchmarkExecution")
	public ModelAndView benchmarkExecution(final HttpServletRequest request, final HttpServletResponse response) throws IOException {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("USER")) {
			return new ModelAndView("home");
		}
		final ExecutionBean executionBean = new ExecutionBean();
		executionBean.setReferenceExecutionRequired(true);

		return new ModelAndView("benchMarkExecution", "executionBean", new ExecutionBean());
	}
}
