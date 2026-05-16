package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.ErrorKeywords;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.interfaces.ErrorKeywordDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.SubOrganizationDAO;

@Service
public class ErrorKeywordService {

	@Autowired
	private ErrorKeywordDAO errorKeywordDAO;


	@Autowired
	private SubOrganizationDAO subOrganizationDAO;

	public List<ErrorKeywords> getErrorKeywordListBySuborId(final long subOrganizationId) {
		return errorKeywordDAO.getKeywordListBySuborId(subOrganizationId);
	}

	public boolean saveErrorKeyword(final ErrorKeywords errorKeywords, final long subOrganizationId) {
		final SubOrganization subOrganization = subOrganizationDAO.getSubOrganizationById(subOrganizationId);
		errorKeywords.setSubOrganization(subOrganization);
		return errorKeywordDAO.saveKeyword(errorKeywords);
	}

	public boolean deleteErrorKeyword(final long errorKeywordId) {
		return errorKeywordDAO.deleteKeyword(errorKeywordId);
	}

	public ErrorKeywords getErrorKeywordById(final Long errorKeywordId) {
		return errorKeywordDAO.getErrorKeywordById(errorKeywordId);
	}

	public boolean updateErrorKeyword(final ErrorKeywords errorKeyword) {
		return errorKeywordDAO.saveKeyword(errorKeyword);
	}

	public boolean isErrorKeywordExistent(final ErrorKeywords errorKeyword) {
		final List<ErrorKeywords> errorKeywords = errorKeywordDAO
			.getKeywordListBySuborId(errorKeyword.getSubOrganization().getId());
		for (final ErrorKeywords errorKeywordObj : errorKeywords) {
			if (errorKeywordObj.equals(errorKeyword.getKeyword())) {
				return true;
			}
		}
		return false;
	}
}
