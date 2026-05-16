package com.capgemini.ip.mavuno.service.excelreaderutils;

import org.springframework.web.multipart.MultipartFile;

public class ModifyExcelForm {
	MultipartFile modifyFile;
	MassUpdateForm massUpdateForm;

	public MassUpdateForm getMassUpdateForm() {
		return massUpdateForm;
	}

	public void setMassUpdateForm(final MassUpdateForm massUpdateForm) {
		this.massUpdateForm = massUpdateForm;
	}

	public MultipartFile getModifyFile() {
		return modifyFile;
	}

	public void setModifyFile(final MultipartFile modifyFile) {
		this.modifyFile = modifyFile;
	}
}
