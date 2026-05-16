package com.capgemini.ip.mavuno.alm;

import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.alm.utils.Base64Encoder;
import com.capgemini.ip.mavuno.alm.utils.Response;
import com.capgemini.ip.mavuno.alm.utils.RestConnector;
import com.capgemini.ip.mavuno.alm.utils.RestConnectorFactory;

/**
 * The Class ALMAuthenticationServiceImpl.
 *
 * @author marathod
 */
@Service("almAuthenticationService")
public class ALMAuthenticationServiceImpl implements ALMAuthenticationService {

	/** The Constant logger. */
	private static final Logger logger = Logger.getLogger(ALMAuthenticationServiceImpl.class);

	/** The rest connector factory. */
	@Autowired
	@Qualifier("restConnectorFactory")
	RestConnectorFactory restConnectorFactory;

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMAuthenticationService#login(com.capgemini
	 * .ip.mavuno.alm.utils.RestConnector)
	 */
	@Override
	public boolean login(final RestConnector connector) throws Exception {
		final String authenticationPoint = isAuthenticated(connector);
		if (authenticationPoint != null) {
			return login(authenticationPoint, connector);
		}
		return true;
	}

	/**
	 * Login.
	 *
	 * @param loginUrl
	 *            to authenticate at
	 * @param connector
	 *            the connector
	 * @return true on operation success, false otherwise
	 * @throws Exception
	 *             Logging in to our system is standard http login (basic
	 *             authentication), where one must store the returned cookies
	 *             for further use.
	 */
	private boolean login(final String loginUrl, final RestConnector connector) throws Exception {
		final byte[] credBytes = (connector.getUserName() + ":" + connector.getPassword()).getBytes();
		final String credEncodedString = "Basic " + Base64Encoder.encode(credBytes);

		final Map<String, String> map = new HashMap<String, String>();
		map.put("Authorization", credEncodedString);

		final Response response = connector.httpGet(loginUrl, null, map);

		final boolean ret = response.getStatusCode() == HttpURLConnection.HTTP_OK;

		if (ret) {
			final String qcsessionurl = connector.buildUrl("rest/site-session");
			final Map<String, String> requestHeaders = new HashMap<String, String>();
			requestHeaders.put("Content-Type", "application/xml");
			requestHeaders.put("Accept", "application/xml");
			try {
				connector.httpPost(qcsessionurl, null, requestHeaders);
			} catch (final Exception e) {
				logger.error(e.getMessage(), e);
			}
		}

		return ret;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see com.capgemini.ip.mavuno.alm.ALMAuthenticationService#isAuthenticated
	 * (com.capgemini.ip.mavuno.alm.utils.RestConnector)
	 */
	@Override
	public String isAuthenticated(final RestConnector connector) throws Exception {
		final String isAuthenticateUrl = connector.buildUrl("rest/is-authenticated");
		String ret;

		final Response response = connector.httpGet(isAuthenticateUrl, null, null);
		final int responseCode = response.getStatusCode();

		// if already authenticated
		if (responseCode == HttpURLConnection.HTTP_OK) {
			final String qcsessionurl = connector.buildUrl("rest/site-session");
			final Map<String, String> requestHeaders = new HashMap<String, String>();
			requestHeaders.put("Content-Type", "application/xml");
			requestHeaders.put("Accept", "application/xml");
			try {
				connector.httpPost(qcsessionurl, null, requestHeaders);
			} catch (final Exception e) {
				logger.error("An error occurred in isAuthenticated method : " + e.getMessage());
				;
			}
			ret = null;
		}

		// if not authenticated - get the address where to authenticate
		// via WWW-Authenticate
		else if (responseCode == HttpURLConnection.HTTP_UNAUTHORIZED) {
			final Iterable<String> authenticationHeader = response.getResponseHeaders().get("WWW-Authenticate");
			String newUrl = authenticationHeader.iterator().next().split("=")[1];
			newUrl = newUrl.replace("\"", "");
			newUrl += "/authenticate";
			ret = newUrl;
		}

		// Not ok, not unauthorized. An error, such as 404, or 500
		else {
			throw response.getFailure();
		}

		return ret;
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see
	 * com.capgemini.ip.mavuno.alm.ALMAuthenticationService#logout(com.capgemini
	 * .ip.mavuno.alm.utils.RestConnector)
	 */
	@Override
	public boolean logout(final RestConnector connector) throws Exception {
		// note the get operation logs us out by setting authentication cookies
		// to: LWSSO_COOKIE_KEY="" via server response header Set-Cookie
		final Response response = connector.httpGet(connector.buildUrl("authentication-point/logout"), null, null);
		return response.getStatusCode() == HttpURLConnection.HTTP_OK;
	}

}
