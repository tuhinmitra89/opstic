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
@Table(name = "GRID_CONFIG")
public class Grid {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "GRID_ID")
	private Long id;

	@Column(name = "GRID_TYPE")
	private String gridType;

	@Column(name = "GRID_URL")
	private String gridUrl;

	@Column(name = "GRID_USERNAME")
	private String userName;

	@Column(name = "GRID_PASSWORD")
	private String password;

	@ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinColumn(name = "SUB_ORG_ID")
	private SubOrganization subOrganization;

	public Long getId() {
		return id;
	}

	public void setId(final Long id) {
		this.id = id;
	}

	public String getGridType() {
		return gridType;
	}

	public void setGridType(final String gridType) {
		this.gridType = gridType;
	}

	public String getGridUrl() {
		return gridUrl;
	}

	public void setGridUrl(final String gridUrl) {
		this.gridUrl = gridUrl;
	}

	public SubOrganization getSubOrganization() {
		return subOrganization;
	}

	public void setSubOrganization(final SubOrganization subOrganization) {
		this.subOrganization = subOrganization;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(final String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(final String password) {
		this.password = password;
	}

}
