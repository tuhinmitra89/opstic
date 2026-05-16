package com.capgemini.ip.mavuno.service.excelreaderutils;

import org.springframework.web.multipart.MultipartFile;

public class MacroExcelForm {
	MultipartFile macroFile;

	public MultipartFile getMacroFile() {
		return macroFile;
	}

	public void setMacroFile(final MultipartFile macroFile) {
		this.macroFile = macroFile;
	}

}
