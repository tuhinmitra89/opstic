package com.capgemini.ip.mavuno.persistence.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.DefectFields;
import com.capgemini.ip.mavuno.persistence.interfaces.DefectFieldsConfigDAO;

@Service
public class DefectFieldService {

	@Autowired
	DefectFieldsConfigDAO defectFieldConfigDao;

	public List<DefectFields> getDefectFieldsByUserName(final String userName) {
		return defectFieldConfigDao.getDefectFieldsByUserName(userName);
	}

	public DefectFields saveDefectFields(final DefectFields defectFields) {
		return defectFieldConfigDao.saveDefectField(defectFields);
	}

	public DefectFields getDefectFieldsById(final long defectFieldsId) {
		return defectFieldConfigDao.getDefectFieldsById(defectFieldsId);
	}

	public boolean deleteDefectFieldsById(final long defectFieldsId) {
		return defectFieldConfigDao.deleteDefectFieldsById(defectFieldsId);
	}
}
