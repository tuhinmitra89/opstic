package com.capgemini.ip.mavuno.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.persistence.entity.Execution;
import com.capgemini.ip.mavuno.persistence.entity.ExecutionDetails;
import com.capgemini.ip.mavuno.persistence.entity.TestCaseDetails;
import com.capgemini.ip.mavuno.service.bean.executor.PageResultBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.execution.TestCaseBO;
import com.google.gson.Gson;

/**
 * The Class ReportController.
 */
@Controller
public class ReportController {

	/** The logger. */
	private final Logger logger = Logger.getLogger(ReportController.class);

	/** The batch execution bo. */
	@Autowired
	private BatchExecutionBO batchExecutionBO;

	@Autowired
	ExecutionDetailsBO executionDetailsBO;

	@Autowired
	private TestCaseBO testCaseBO;

	/**
	 * Gets the post del executed batches.
	 *
	 * @param del_batch_names
	 *            the del_batch_names
	 * @param request
	 *            the request
	 * @return the post del executed batches
	 */
	@RequestMapping(value = "/getPostDelExecutedBatches/{del_batch_names}", method = RequestMethod.GET)
	public @ResponseBody String getPostDelExecutedBatches(@PathVariable(value = "del_batch_names") final String del_batch_names,
		final HttpServletRequest request) {
		try {
			final String[] batchNames = del_batch_names.split(",");
			final boolean isDeleted = this.batchExecutionBO.softDeleteBatchEntry(batchNames);
			if (isDeleted) {
				logger.info(request.getRemoteAddr() + " : Delete successful. User Name - "
					+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Names - "
					+ Arrays.asList(batchNames));
				return "success";
			} else {
				logger.info(request.getRemoteAddr() + " : Delete unsuccessful. User Name - "
					+ (String) request.getSession().getAttribute("authenticated_user") + " and Batch Names - "
					+ Arrays.asList(batchNames));
				return "failure";
			}
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return "failure";
	}

	/**
	 * Gets the executed batches.
	 *
	 * @param batch_status
	 *            the batch_status
	 * @param request
	 *            the request
	 * @return the executed batches
	 */
	@RequestMapping(value = "/getExecutedBatches/{batch_status}")
	public @ResponseBody String getExecutedBatches(@PathVariable(value = "batch_status") final String batch_status,
		final HttpServletRequest request) {
		String json = "";
		JSONObject jsonObj = null;
		try {
			int pageNumber = 0;
			if (request.getParameter("page") != null && !request.getParameter("page").equals("")) {
				pageNumber = Integer.parseInt(request.getParameter("page")) - 1;
			}
			final HttpSession session = request.getSession();
			final String role = (String) session.getAttribute("authenticated_user_role");
			final String subOrganization = (String) session.getAttribute("authenticated_user_subOrganization");
			final String userName = (String) session.getAttribute("authenticated_user");
			PageResultBean pageResultBean = null;

			if (!"ADMIN".equals(role)) {
				pageResultBean = this.batchExecutionBO.getBatchTestScriptList(batch_status, userName, pageNumber);
			} else {
				pageResultBean = this.batchExecutionBO.getBatchTestScriptList(batch_status, pageNumber, subOrganization);
			}

			for (final Iterator<?> iterator = pageResultBean.getRows().iterator(); iterator.hasNext();) {
				final Batch batchTestScriptDetail = (Batch) iterator.next();
				batchTestScriptDetail.setBatchTest(null);
				if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL.equals(batchTestScriptDetail.getBatchType())) {
					batchTestScriptDetail.setBatchType("FUN");
				} else if (KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL_UI.equals(batchTestScriptDetail.getBatchType())) {
					batchTestScriptDetail.setBatchType("FUI");
				} else if (KeyConstants.TEST_SCRIPT_TYPE_UI.equals(batchTestScriptDetail.getBatchType())) {
					batchTestScriptDetail.setBatchType("UI");
				}
			}
			final Gson gson = new Gson();
			json = gson.toJson(pageResultBean);
			jsonObj = new JSONObject(json);
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		}
		return jsonObj.toString();
	}

	/**
	 * Gets the executed batches.
	 *
	 * @param request
	 *            the request
	 * @return the executed batches
	 */
	@RequestMapping(value = "/getExecutedBatches")
	public @ResponseBody String getExecutedBatches(final HttpServletRequest request) {
		return getExecutedBatches(null, request);
	}

	/**
	 * Gets the test script exe details.
	 *
	 * @param batch_id
	 *            the batch_id
	 * @param test_script_name
	 *            the test_script_name
	 * @param request
	 *            the request
	 * @return the test script exe details
	 */
	@RequestMapping(value = "/getTestScriptExeDetails/{batch_id}/{test_script_name}")
	public @ResponseBody String getTestScriptExeDetails(@PathVariable(value = "batch_id") final int batch_id,
		@PathVariable(value = "test_script_name") final String test_script_name, final HttpServletRequest request) {
		String json = "";
		JSONObject jsonObj = null;
		try {
			int pageNumber = 0;
			if (request.getParameter("page") != null && !request.getParameter("page").equals("")) {
				pageNumber = Integer.parseInt(request.getParameter("page")) - 1;
			}
			final PageResultBean pageResultBean = this.batchExecutionBO.getTestScriptList(batch_id, pageNumber, test_script_name);

			for (final Iterator<?> iterator = pageResultBean.getRows().iterator(); iterator.hasNext();) {
				final Execution execution = (Execution) iterator.next();
				boolean isEnvironmentErrorExists = false;

				if (!execution.isRefExeInd()) {
					final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
						.getExecutionId());

					if (executionDetailsList != null) {
						for (final ExecutionDetails executionDetails : executionDetailsList) {
							if (!executionDetails.getEnvironmentalError().equals(KeyConstants.NO_ENVIRONMENTAL_ERROR)) {
								isEnvironmentErrorExists = true;
								break;
							}
						}
					}
				}

				if (isEnvironmentErrorExists) {
					final String status = execution.getExeStatus() + "(En.Err)";
					execution.setExeStatus(status);
				}

				final String os = execution.getOs();
				execution.setOs(os.contains("-MOBILEDEVICE-") ? os.split("-MOBILEDEVICE-")[1] : os);
				execution.setBatchTestDetail(null);
				if (execution.getStartDtm() == null) {
					execution.setStartDtm(execution.getEndDtm());
				}
			}
			final Gson gson = new Gson();
			json = gson.toJson(pageResultBean);
			jsonObj = new JSONObject(json);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
		return jsonObj.toString();
	}

	/**
	 * Gets the batch details for completed tab.
	 *
	 * @param batch_id
	 *            the batch_id
	 * @param request
	 *            the request
	 * @return the batch details for completed tab
	 */
	@RequestMapping(value = "/getBatchDetails/{batch_id}")
	public @ResponseBody String getBatchDetailsForCompletedTab(@PathVariable(value = "batch_id") final int batch_id,
		final HttpServletRequest request) {
		JSONObject jsonObj = null;
		try {
			int pageNumber = 0;
			if (request.getParameter("page") != null && !request.getParameter("page").equals("")) {
				pageNumber = Integer.parseInt(request.getParameter("page")) - 1;
			}
			final PageResultBean pageResultBean = this.batchExecutionBO.getTestScriptList(batch_id, pageNumber, true);
			final List<String> consolidatedStatusList = new ArrayList<String>();
			final List<String> environmentErrorList = new ArrayList<String>();
			createConsolidatedStatus(consolidatedStatusList, environmentErrorList, batch_id, pageResultBean);
			jsonObj = getJSONObject(pageResultBean, jsonObj, consolidatedStatusList, batch_id);
		} catch (final Exception e) {
			this.logger.error(e.getMessage(), e);
		}
		return jsonObj.toString();
	}

	/**
	 * Adds the status to json.
	 *
	 * @param json
	 *            the json
	 * @param consolidatedStatusList
	 *            the consolidated status list
	 * @param batchId
	 *            the batch id
	 * @return the JSON object
	 */
	private JSONObject addStatusToJson(final String json, final List<String> consolidatedStatusList, final int batchId) {
		try {
			final JSONObject jsonObj = new JSONObject(json);
			final JSONArray jsonArr = jsonObj.getJSONArray("rows");
			jsonObj.remove("rows");
			final JSONArray jsonArray = new JSONArray();
			for (int i = 0; i < jsonArr.length(); i++) {
				final JSONObject jsonObject = jsonArr.getJSONObject(i);
				jsonObject.append("consolidatedStatus", consolidatedStatusList.get(i));
				jsonObject.append("batchId", Integer.toString(batchId));
				jsonArray.put(i, jsonObject);
			}
			jsonObj.put("rows", jsonArray);
			return jsonObj;
		} catch (final JSONException e) {
			this.logger.error(e.getMessage(), e);
		}
		return null;
	}

	/**
	 * Gets the JSON object.
	 *
	 * @param pageResultBean
	 *            the page result bean
	 * @param jsonObj
	 *            the json obj
	 * @param consolidatedStatusList
	 *            the consolidated status list
	 * @param batchId
	 *            the batch id
	 * @return the JSON object
	 */
	private JSONObject getJSONObject(final PageResultBean pageResultBean, final JSONObject jsonObj,
		final List<String> consolidatedStatusList, final int batchId) {
		String json = "";
		for (final Iterator<?> iterator = pageResultBean.getRows().iterator(); iterator.hasNext();) {
			final Execution execution = (Execution) iterator.next();
			final String os = execution.getOs();
			execution.setOs(os.contains("-MOBILEDEVICE-") ? os.split("-MOBILEDEVICE-")[1] : os);
			execution.setFormFactor(os.contains("-MOBILEDEVICE-") ? "N/A" : execution.getFormFactor());
			execution.setBatchTestDetail(null);
		}
		final Gson gson = new Gson();
		json = gson.toJson(pageResultBean);
		return addStatusToJson(json, consolidatedStatusList, batchId);
	}

	/**
	 * Creates the consolidated status.
	 *
	 * @param consolidatedStatusList
	 *            the consolidated status list
	 * @param targetExecutionList
	 *            the target execution list
	 */
	@SuppressWarnings("unchecked")
	private void createConsolidatedStatus(final List<String> consolidatedStatusList, final List<String> environmentalErrorList,
		final int batchId, final PageResultBean pageResultBean) {

		final List<TestCaseDetails> testCaseDetList = testCaseBO.getTestCaseList(batchId);
		final List<Execution> executionList = (List<Execution>) pageResultBean.getRows();

		for (final Execution execution : executionList) {

			for (final TestCaseDetails testCaseDetail : testCaseDetList) {
				if (testCaseDetail.getTestCaseName().equals(execution.getTestScriptName())) {
					boolean isEnvironmentErrorExists = false;

					if (!execution.isRefExeInd()) {
						final List<ExecutionDetails> executionDetailsList = executionDetailsBO.getExecutionDetailsList(execution
							.getExecutionId());

						if (executionDetailsList != null) {
							for (final ExecutionDetails executionDetails : executionDetailsList) {
								if (!executionDetails.getEnvironmentalError().equals(KeyConstants.NO_ENVIRONMENTAL_ERROR)) {
									isEnvironmentErrorExists = true;
									break;
								}
							}
						}
					}

					if (isEnvironmentErrorExists) {
						final String status = testCaseDetail.getTestCaseStatus() + "(En.Err)";
						consolidatedStatusList.add(status);
					} else {
						consolidatedStatusList.add(testCaseDetail.getTestCaseStatus());
					}
				}
			}
		}
	}
}
