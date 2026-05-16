package com.capgemini.ip.mavuno.service.execution;

import java.sql.Timestamp;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.ALMSettingDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.utilities.DateUtility;

@Service("almSettingBO")
public class AlmSettingBO {

	private static final Logger logger = Logger.getLogger(AlmSettingBO.class);

	@Autowired
	ALMSettingDAO almSettingDAO;

	@Autowired
	UserDAO userDao;

	@Autowired
	public AlmSettingBO(final ALMSettingDAO almSettingDAO) {
		try {
			this.almSettingDAO = almSettingDAO;
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			;
		}
	}

	/**
	 * This method sends the object to database for persisting.
	 *
	 * @param almSetting
	 * @return AlmSetting
	 */
	public AlmSetting saveAlmSetting(final AlmSetting almSetting, final String userName) {
		final User user = userDao.getUserByUsername(userName);
		final Timestamp currentTimestamp = DateUtility.getCurrentDBTimeStamp();

		final AlmSetting almSettingReturned = almSettingDAO.getAlmSettingByMavunoId(user.getId());
		long returnedAlmSettingId = 0;
		if (almSettingReturned != null) {
			returnedAlmSettingId = almSettingReturned.getAlmSettingId();
		}
		if (returnedAlmSettingId != 0) {
			almSetting.setMavunoUserId(user.getId());
			almSetting.setAlmSettingId(returnedAlmSettingId);
			almSetting.setModifyTmStmp(currentTimestamp);
			almSetting.setCreateTmStmp(almSettingReturned.getCreateTmStmp());
		} else {
			almSetting.setMavunoUserId(user.getId());
			almSetting.setCreateTmStmp(currentTimestamp);
		}
		final AlmSetting almSettingSaved = almSettingDAO.saveAlmSetting(almSetting);
		if (almSettingSaved != null && almSettingSaved.getAlmSettingId() != 0) {
			return almSettingSaved;
		} else {
			return almSetting;
		}
	}

	public AlmSetting isUserAdminALMEnabled(final String userName) {
		final AlmSetting almSetting = almSettingDAO.isUserAdminALMEnabled(userName);
		return almSetting;
	}

	/**
	 * This method returns the ALM setting object corresponding to the user name
	 * passed to it.
	 *
	 * @param userName
	 * @return AlmSetting
	 */
	public AlmSetting getAlmSettingByUserName(final String userName) {
		AlmSetting almSetting = new AlmSetting();

		final User user = userDao.getUserByUsername(userName);
		final Long userId = new Long(user.getId());

		final List<AlmSetting> almSettingResult = almSettingDAO.getAlmSettingByColumn(
			ALMSettingColumnEnum.getALMSettingColumnName(ALMSettingColumnEnum.USER_ID), userId);
		if (almSettingResult.size() > 0) {
			almSetting = almSettingResult.get(0);
			return almSetting;
		} else {
			return almSetting;
		}
	}

	/**
	 * Delete alm setting.
	 *
	 * @param userId
	 * @return boolean
	 */
	public boolean deleteALmSettingByUserId(final long userId) {
		return almSettingDAO.deleteALmSettingByUserId(userId);
	}

	/**
	 * This method returns the list of all ALM setting rows.
	 *
	 * @return
	 */
	public List<AlmSetting> getAllAlmSettings() {
		return almSettingDAO.getAllAlmSettings();
	}

	enum ALMSettingColumnEnum {

		ALM_SETTING_ID("almSettingId"), ALM_LOGIN_NAME("almLoginName"), USER_ID("mavunoUserId");

		private String value;

		private ALMSettingColumnEnum(final String value) {
			this.value = value;
		}

		/**
		 * @return the value
		 */
		public String getValue() {
			return value;
		}

		/**
		 * @param value
		 *            the value to set
		 */
		public void setValue(final String value) {
			this.value = value;
		}

		public static String getALMSettingColumnName(final ALMSettingColumnEnum almSettingColumnEnum) {
			String enumString = null;
			for (final ALMSettingColumnEnum value : ALMSettingColumnEnum.values()) {
				if (value == almSettingColumnEnum) {
					enumString = value.getValue();
				}
			}
			return enumString;
		}
	}
}
