package com.capgemini.ip.mavuno.persistence.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "DEFECT_FIELDS")
public class DefectFields {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DEFECT_FIELD_ID")
	private int defectFieldId;

	@Column(name = "DEFECT_FIELD_NAME")
	private String fieldName;

	@Column(name = "DEFECT_FIELD_DESCRIPTION")
	private String fieldDescription;

	@Column(name = "DEFECT_FIELD_MANDATORYFLAG")
	private String isMandatoryInd;

	@Column(name = "DEFECT_FIELD_OWNER_NAME")
	private String ownerName;

	public String getFieldName() {
		return fieldName;
	}

	public void setFieldName(final String fieldName) {
		this.fieldName = fieldName;
	}

	public String getFieldDescription() {
		return fieldDescription;
	}

	public void setFieldDescription(final String fieldDescription) {
		this.fieldDescription = fieldDescription;
	}

	public String getIsMandatoryInd() {
		return isMandatoryInd;
	}

	public void setIsMandatoryInd(final String isMandatoryInd) {
		this.isMandatoryInd = isMandatoryInd;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(final String ownerName) {
		this.ownerName = ownerName;
	}

	public int getDefectFieldId() {
		return defectFieldId;
	}

	public void setDefectFieldId(final int defectFieldId) {
		this.defectFieldId = defectFieldId;
	}


}
