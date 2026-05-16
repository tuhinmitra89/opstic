package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.DefectFields;

public interface DefectFieldsConfigDAO {

	public List<DefectFields> getDefectFieldsByUserName(String userName);

	public DefectFields saveDefectField(DefectFields defectFields);

	public boolean deleteDefectFieldsById(Long id);

	public DefectFields getDefectFieldsById(Long id);
}
