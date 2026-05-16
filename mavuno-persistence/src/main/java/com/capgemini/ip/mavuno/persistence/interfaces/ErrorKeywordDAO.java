package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.ErrorKeywords;

public interface ErrorKeywordDAO {

	public List<ErrorKeywords> getKeywordListBySuborId(final long subOrganizationId);

	public boolean saveKeyword(ErrorKeywords errorKeywords);

	public boolean deleteKeyword(long errorKeywordId);

	public ErrorKeywords getErrorKeywordById(Long errorKeywordId);

}
