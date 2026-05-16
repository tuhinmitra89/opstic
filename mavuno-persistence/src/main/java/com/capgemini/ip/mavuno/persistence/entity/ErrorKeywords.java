package com.capgemini.ip.mavuno.persistence.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "ERROR_KEYWORDS")
public class ErrorKeywords {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "KEYWORD_ID")
	private Long id;

	@Column(name = "KEYWORD")
	private String keyword;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "SUB_ORG_ID")
	private SubOrganization subOrganization;

	@Column(name = "ERROR_ABRV")
	private String errorKeywordAbbr;

	public Long getId() {
		return id;
	}

	public void setId(final Long id) {
		this.id = id;
	}

	public String getKeyword() {
		return keyword;
	}

	public void setKeyword(final String keyword) {
		this.keyword = keyword;
	}

	public SubOrganization getSubOrganization() {
		return subOrganization;
	}

	public void setSubOrganization(final SubOrganization subOrganization) {
		this.subOrganization = subOrganization;
	}

	public String getErrorKeywordAbbr() {
		return errorKeywordAbbr;
	}

	public void setErrorKeywordAbbr(final String errorKeywordAbbr) {
		this.errorKeywordAbbr = errorKeywordAbbr;
	}
}
