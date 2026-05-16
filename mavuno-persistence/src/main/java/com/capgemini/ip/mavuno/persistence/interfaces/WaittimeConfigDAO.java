package com.capgemini.ip.mavuno.persistence.interfaces;

import com.capgemini.ip.mavuno.persistence.entity.WaittimeConfig;


/**
 * The Interface WaittimeConfigDAO.
 */
public interface WaittimeConfigDAO {

	/**
	 * Sets the waittime config for user.
	 *
	 * @param waittimeConfig
	 *            the waittime config
	 * @param isWaittimeConfigPresent
	 *            the is waittime config present
	 */
	public void setWaittimeConfigForUser(WaittimeConfig waittimeConfig, boolean isWaittimeConfigPresent);

	/**
	 * Gets the waittime config.
	 *
	 * @param userId
	 *            the user id
	 * @return the waittime config
	 */
	public WaittimeConfig getWaittimeConfig(Long userId);

	/**
	 * Delete waittime config.
	 *
	 * @param userId
	 *            the user id
	 */
	public void deleteWaittimeConfig(Long userId);

}
