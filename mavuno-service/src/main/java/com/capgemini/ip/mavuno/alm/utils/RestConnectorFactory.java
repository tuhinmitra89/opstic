package com.capgemini.ip.mavuno.alm.utils;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.persistence.entity.AlmSetting;
import com.capgemini.ip.mavuno.service.execution.AlmSettingBO;
import com.capgemini.ip.mavuno.utilities.MavunoBeanProvider;

/**
 * A factory for creating RestConnector objects.
 *
 * @author marathod
 *
 */
@Service("restConnectorFactory")
public class RestConnectorFactory {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(RestConnectorFactory.class);

	/** The mavuno bean provider. */
	@Autowired
	@Qualifier("mavunoBeanProvider")
	private MavunoBeanProvider mavunoBeanProvider;

	/** The alm setting bo. */
	@Autowired
	private AlmSettingBO almSettingBO;

	/** The rest connector map. */
	private static Map<String, RestConnector> restConnectorMap = new HashMap<String, RestConnector>();

	/**
	 * Instantiates a new rest connector factory.
	 *
	 * @param mavunoBeanProvider
	 *            the mavuno bean provider
	 */
	@Autowired
	public RestConnectorFactory(final MavunoBeanProvider mavunoBeanProvider, final AlmSettingBO almSettingBO) {
		try {
			this.mavunoBeanProvider = mavunoBeanProvider;
			this.almSettingBO = almSettingBO;
			if (restConnectorMap.isEmpty()) {
				init();
			}
		} catch (final Exception e) {
			logger.error("Exception occured while initializing RestConnector Factory." + e.getMessage());
		}
	}

	/**
	 * Gets the all active alm settings.
	 *
	 * @return the all active alm settings
	 */
	private List<AlmSetting> getAllActiveALMSettings() {
		return almSettingBO.getAllAlmSettings();
	}

	/**
	 * Gets the single instance of RestConnectorFactory.
	 *
	 * @param userName
	 *            the user name
	 * @return single instance of RestConnectorFactory
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public RestConnector getInstance(final String userName) throws MavunoException {
		RestConnector restConnector = null;
		// userName = "marathod";
		if (userName != null && !userName.trim().equals("")) {
			restConnector = restConnectorMap.get(userName);
			if (restConnector == null) {
				final AlmSetting almSetting = almSettingBO.getAlmSettingByUserName(userName);
				restConnector = createNewInstanceOfRestConnector(almSetting.getServerUrl(), almSetting.getDomainName(),
					almSetting.getProjectName(), almSetting.getAlmLoginName(), almSetting.getAlmPassword());
			}
		}

		return restConnector;
	}

	/**
	 * Gets the single instance of RestConnectorFactory.
	 *
	 * @param serverUrl
	 *            the server url
	 * @param domain
	 *            the domain
	 * @param project
	 *            the project
	 * @param userName
	 *            the user name
	 * @param password
	 *            the password
	 * @return single instance of RestConnectorFactory
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	public RestConnector getInstance(final String serverUrl, final String domain, final String project, final String userName,
		final String password) throws MavunoException {
		return createNewInstanceOfRestConnector(serverUrl, domain, project, userName, password);
	}

	/**
	 * Initialize.
	 *
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	private void init() throws MavunoException {
		try {
			final List<AlmSetting> almSettingList = getAllActiveALMSettings();
			for (final AlmSetting almSetting : almSettingList) {
				createNewInstanceOfRestConnector(almSetting.getServerUrl(), almSetting.getDomainName(),
					almSetting.getProjectName(), almSetting.getAlmLoginName(), almSetting.getAlmPassword());
			}
		} catch (final Exception e) {
			logger.error("An error occurred in init method : " + e.getMessage());
			;
		}
	}

	/**
	 * Creates a new RestConnector object.
	 *
	 * @param serverUrl
	 *            the server url
	 * @param domain
	 *            the domain
	 * @param project
	 *            the project
	 * @param userName
	 *            the user name
	 * @param password
	 *            the password
	 * @return the rest connector
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	private RestConnector createNewInstanceOfRestConnector(final String serverUrl, final String domain, final String project,
		final String userName, final String password) throws MavunoException {
		final RestConnector restConnector = mavunoBeanProvider.getBean(RestConnector.class);
		restConnector.init(userName, password, new HashMap<String, String>(), serverUrl, domain, project);
		restConnectorMap.put(userName, restConnector);
		return restConnector;
	}

}
