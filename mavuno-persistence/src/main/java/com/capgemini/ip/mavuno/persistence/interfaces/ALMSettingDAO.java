package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;

public interface ALMSettingDAO {

	/**
	 * This method saves the alm setting for the user.
	 *
	 * @param almSetting
	 * @return
	 */
	public AlmSetting saveAlmSetting(final AlmSetting almSetting);

	/**
	 * This method updates the status of the user name passed to it.
	 *
	 * @param almLoginName
	 * @param status
	 * @return
	 */
	public boolean updateAlmSettingStatus(final long mavunoUserId, final String status);

	/**
	 * This method returns the setting for the corresponding user id.
	 *
	 * @param userId
	 * @return AlmSetting
	 */
	public List<AlmSetting> getAlmSettingByColumn(final String columnName, final Object columnValue);

	/**
	 * This method tests whether the user's adminis ALM Enabled.
	 *
	 * @param user
	 * @return User
	 */
	public AlmSetting isUserAdminALMEnabled(final String userName);

	/**
	 * This method returns all the active ALM Settings values.
	 *
	 * @return List<AlmSetting>
	 */
	public List<AlmSetting> getAllAlmSettings();

	/**
	 * This method retrieves alm setting.
	 *
	 * @param mavunoUserId
	 * @return AlmSetting
	 */
	public AlmSetting getAlmSettingByMavunoId(long mavunoUserId);

	/**
	 * This method deletes alm setting.
	 *
	 * @param mavunoUserId
	 * @return boolean
	 */
	public boolean deleteALmSettingByUserId(long userId);
}
