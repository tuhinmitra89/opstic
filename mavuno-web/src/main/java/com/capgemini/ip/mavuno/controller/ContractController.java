package com.capgemini.ip.mavuno.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.service.ContractService;
import com.capgemini.ip.mavuno.persistence.service.SubOrganizationHelper;
import com.capgemini.ip.mavuno.service.bean.form.ContractForm;
import com.capgemini.ip.mavuno.validator.authorization.ContractValidator;

/**
 * The Class ContractController.
 */
@Controller
public class ContractController {

	/**
	 * Gets the contract validator.
	 *
	 * @return the contract validator
	 */
	public ContractValidator getContractValidator() {
		return this.contractValidator;
	}


	/**
	 * Sets the contract validator.
	 *
	 * @param contractValidator
	 *            the new contract validator
	 */
	public void setContractValidator(final ContractValidator contractValidator) {
		this.contractValidator = contractValidator;
	}


	/** The contract service. */
	@Autowired
	private ContractService contractService;

	/** The contract validator. */
	@Autowired
	private ContractValidator contractValidator;

	/** The sub organization helper. */
	@Autowired
	private SubOrganizationHelper subOrganizationHelper;

	/**
	 * Contract page.
	 *
	 * @return the model and view
	 */
	@RequestMapping(value = "/contract", method = RequestMethod.GET)
	public ModelAndView contractPage(final HttpServletRequest request) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return new ModelAndView("home");
		}
		final ContractForm contractForm = new ContractForm();
		return new ModelAndView("contract", "contractForm", contractForm);
	}


	/**
	 * Creates the contract.
	 *
	 * @param contractForm
	 *            the contract form
	 * @param modelMap
	 *            the model map
	 * @param errors
	 *            the errors
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/createContract")
	public ModelAndView createContract(@ModelAttribute final ContractForm contractForm, final ModelMap modelMap, final Errors errors)
		throws ServletException {

		if (contractForm.getUserCapacity() <= 0) {
			errors.rejectValue("userCapacity", "error", "User Capacity must be greater than 0.");
			return new ModelAndView("contract", "contractForm", contractForm);
		} else {
			this.contractService.createContract(contractForm);
			modelMap.addAttribute("successView", "Successfully created contract.");
			return new ModelAndView("redirect:listContract", modelMap);
		}
	}

	/**
	 * List sub organizations.
	 *
	 * @param modelMap
	 *            the model map
	 * @return the string
	 */
	@RequestMapping(value = "listContract")
	public String listSubOrganizations(final HttpServletRequest request, final ModelMap modelMap) {
		final String role = (String) request.getSession().getAttribute("authenticated_user_role");
		if (!role.equals("GLOBAL_ADMIN")) {
			return "home";
		}
		final List<SubOrganization> contractList = this.subOrganizationHelper.getSubOrganizations();
		final List<SubOrganization> contractListModified = new ArrayList<SubOrganization>();
		for (final SubOrganization validContract : contractList) {
			if (validContract.getMaxUserCount() > 0) {
				contractListModified.add(validContract);
			}
		}
		modelMap.addAttribute("contractList", contractListModified);
		return "listContract";
	}


	/**
	 * Delete contract.
	 *
	 * @param id
	 *            the id
	 * @param modelMap
	 *            the model map
	 * @return the model and view
	 */
	@RequestMapping(value = "deleteContract")
	public ModelAndView deleteContract(@RequestParam(value = "id", required = true) final Long id, final ModelMap modelMap) {
		this.subOrganizationHelper.deleteSubOrganization(id);
		modelMap.addAttribute("successView", "Contract Deleted successfully");
		return new ModelAndView("redirect:listContract", modelMap);
	}


	/**
	 * Update contract page.
	 *
	 * @param id
	 *            the id
	 * @return the model and view
	 * @throws ServletException
	 *             the servlet exception
	 */
	@RequestMapping(value = "/updateContractPage")
	public ModelAndView updateContractPage(@RequestParam(value = "id", required = true) final Long id) throws ServletException {
		final SubOrganization subOrganization = this.subOrganizationHelper.getSubOrganizationById(id);
		return new ModelAndView("updateContractPage", "subOrganization", subOrganization);
	}


	/**
	 * Update contract.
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
	@RequestMapping(value = "updateContract")
	public ModelAndView updateContract(@ModelAttribute final SubOrganization subOrganization, final ModelMap modelMap,
		final Errors errors) throws ServletException {
		final String status = this.subOrganizationHelper.updateContract(subOrganization);
		if (StringUtils.equals("success", status)) {
			modelMap.addAttribute("successView", "Contract Updated successfully");
			return new ModelAndView("redirect:listContract", modelMap);
		} else {
			errors.rejectValue("maxUserCount", "error", status);
			return new ModelAndView("updateContractPage", "subOrganization", subOrganization);
		}
	}


	/**
	 * Gets the contract service.
	 *
	 * @return the contractService
	 */
	public ContractService getContractService() {
		return this.contractService;
	}


	/**
	 * Sets the contract service.
	 *
	 * @param contractService
	 *            the contractService to set
	 */
	public void setContractService(final ContractService contractService) {
		this.contractService = contractService;
	}
}
