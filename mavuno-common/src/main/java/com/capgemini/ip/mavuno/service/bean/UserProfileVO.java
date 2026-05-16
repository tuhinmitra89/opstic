package com.capgemini.ip.mavuno.service.bean;

import java.util.List;

public class UserProfileVO {

	private String userName;
	private String firstName;
	private String lastName;
	private String emailId;
	private String passWord;
	private String lastLoginTimestamp;
	private String creationTimestamp;

	private String adminName;
	private String subOrganisation;

	private int totalBatchesExecuted;
	private int totalBatchesSuccessful;
	private int totalBatchesFailed;
	private int totalBatchesExecuting;
	private int successRate;

	private List<TestCaseDTO> testCaseList;

	private String searchByFieldCheckbox;
	private String searchByDateCheckbox;
	private String searchByStatusCheckbox;

	private String fieldValue;
	private String fieldName;
	private String keywordLocation;

	private String fromDate;
	private String toDate;

	private String status;

	public String getSearchByFieldCheckbox() {
		return searchByFieldCheckbox;
	}

	public void setSearchByFieldCheckbox(final String searchByFieldCheckbox) {
		this.searchByFieldCheckbox = searchByFieldCheckbox;
	}

	public String getSearchByDateCheckbox() {
		return searchByDateCheckbox;
	}

	public void setSearchByDateCheckbox(final String searchByDateCheckbox) {
		this.searchByDateCheckbox = searchByDateCheckbox;
	}

	public String getSearchByStatusCheckbox() {
		return searchByStatusCheckbox;
	}

	public void setSearchByStatusCheckbox(final String searchByStatusCheckbox) {
		this.searchByStatusCheckbox = searchByStatusCheckbox;
	}

	public String getFieldValue() {
		return fieldValue;
	}

	public void setFieldValue(final String fieldValue) {
		this.fieldValue = fieldValue;
	}

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(final String fieldName) {
		this.fieldName = fieldName;
	}

	public String getKeywordLocation() {
		return keywordLocation;
	}

	public void setKeywordLocation(final String keywordLocation) {
		this.keywordLocation = keywordLocation;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(final String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(final String toDate) {
		this.toDate = toDate;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(final String status) {
		this.status = status;
	}


	public String getUserName() {
		return userName;
	}

	public void setUserName(final String userName) {
		this.userName = userName;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(final String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(final String lastName) {
		this.lastName = lastName;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(final String emailId) {
		this.emailId = emailId;
	}

	public String getPassWord() {
		return passWord;
	}

	public void setPassWord(final String passWord) {
		this.passWord = passWord;
	}

	public String getLastLoginTimestamp() {
		return lastLoginTimestamp;
	}

	public void setLastLoginTimestamp(final String lastLoginTimestamp) {
		this.lastLoginTimestamp = lastLoginTimestamp;
	}

	public String getCreationTimestamp() {
		return creationTimestamp;
	}

	public void setCreationTimestamp(final String creationTimestamp) {
		this.creationTimestamp = creationTimestamp;
	}

	public String getAdminName() {
		return adminName;
	}

	public void setAdminName(final String adminName) {
		this.adminName = adminName;
	}

	public String getSubOrganisation() {
		return subOrganisation;
	}

	public void setSubOrganisation(final String subOrganisation) {
		this.subOrganisation = subOrganisation;
	}

	public int getTotalBatchesExecuted() {
		return totalBatchesExecuted;
	}

	public void setTotalBatchesExecuted(final int totalBatchesExecuted) {
		this.totalBatchesExecuted = totalBatchesExecuted;
	}

	public int getTotalBatchesSuccessful() {
		return totalBatchesSuccessful;
	}

	public void setTotalBatchesSuccessful(final int totalBatchesSuccessful) {
		this.totalBatchesSuccessful = totalBatchesSuccessful;
	}

	public int getTotalBatchesFailed() {
		return totalBatchesFailed;
	}

	public void setTotalBatchesFailed(final int totalBatchesFailed) {
		this.totalBatchesFailed = totalBatchesFailed;
	}

	public int getTotalBatchesExecuting() {
		return totalBatchesExecuting;
	}

	public void setTotalBatchesExecuting(final int totalBatchesExecuting) {
		this.totalBatchesExecuting = totalBatchesExecuting;
	}

	public int getSuccessRate() {
		return successRate;
	}

	public void setSuccessRate(final int successRate) {
		this.successRate = successRate;
	}

	public List<TestCaseDTO> getTestCaseList() {
		return testCaseList;
	}

	public void setTestCaseList(final List<TestCaseDTO> testCaseList) {
		this.testCaseList = testCaseList;
	}
}
