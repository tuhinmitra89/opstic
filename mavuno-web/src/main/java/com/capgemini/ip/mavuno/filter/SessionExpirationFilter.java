package com.capgemini.ip.mavuno.filter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.utilities.SessionExpirationUtility;

/**
 * The Class SessionExpirationFilter.
 */
public class SessionExpirationFilter implements Filter {


	/** The logger. */
	Logger logger = Logger.getLogger(getClass());

	/** The excluded ur ls. */
	List<String> excludedURLs;

	/*
	 * (non-Javadoc)
	 *
	 * @see javax.servlet.Filter#init(javax.servlet.FilterConfig)
	 */
	@Override
	public void init(final FilterConfig filterConfig) throws ServletException {
		final String[] excluded = filterConfig.getInitParameter("excludePatterns").split(";");
		excludedURLs = new ArrayList<String>();
		for (int i = 0; i < excluded.length; i++) {
			excludedURLs.add(excluded[i]);
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see javax.servlet.Filter#doFilter(javax.servlet.ServletRequest,
	 * javax.servlet.ServletResponse, javax.servlet.FilterChain)
	 */
	@Override
	public void doFilter(final ServletRequest servletRequest, final ServletResponse servletResponse, final FilterChain chain)
		throws IOException, ServletException {
		final HttpServletRequest request = (HttpServletRequest) servletRequest;
		final HttpServletResponse response = (HttpServletResponse) servletResponse;
		final HttpSession session = request.getSession(false);
		// String path = request.getServletPath();
		final String uri = request.getRequestURI();


		boolean isExcludedURL = false;
		for (int i = 0; i < excludedURLs.size(); i++) {
			if (uri.contains(excludedURLs.get(i))) {
				isExcludedURL = true;
				break;
			}
		}
		if (isExcludedURL) {
			chain.doFilter(request, response);
		} else {
			if (session == null && !(uri.equals("") || uri.equals("/"))) {
				logger.debug("Session expired........... Redirecting to login page. ");
				response.sendRedirect("processLogOut");
			} else {
				final SessionExpirationUtility expirationUtility = SessionExpirationUtility.getInstance();
				response.setHeader("Cache-Control", "no-cache"); // Forces
				// caches to
				// obtain a
				// new copy of
				// the page
				// from the
				// origin
				// server
				response.setHeader("Cache-Control", "no-store"); // Directs
				// caches not
				// to store
				// the page
				// under any
				// circumstance
				response.setDateHeader("Expires", 0); // Causes the proxy cache
				// to see the page as
				// "stale"
				response.setHeader("Pragma", "no-cache"); // HTTP 1.0 backward
				// compatibility
				if (!session.isNew() && session.getAttribute("authenticated_user") == null) {
					final RequestDispatcher dispatcher = request.getRequestDispatcher("/processLogOut");
					dispatcher.forward(request, response);
				} else if (session != null && session.getId() != null && session.getAttribute("authenticated_user") != null
					&& expirationUtility.isNeedToExpire((String) session.getAttribute("authenticated_user"), session.getId())) {

					if (request.isRequestedSessionIdValid()) {
						logger.info(" Expiring Session with Id " + session.getId() + " For user Name: "
							+ session.getAttribute("authenticated_user"));
						logger.info(request.getRemoteAddr() + " : User logout process successful. User Name - "
							+ (String) request.getSession().getAttribute("authenticated_user"));
						expirationUtility.remove((String) session.getAttribute("authenticated_user"));
					}
					final RequestDispatcher dispatcher = request.getRequestDispatcher("/processLogOut");
					dispatcher.forward(request, response);
				} else {
					chain.doFilter(servletRequest, servletResponse);
				}
			}
		}
	}


	/*
	 * (non-Javadoc)
	 *
	 * @see javax.servlet.Filter#destroy()
	 */
	@Override
	public void destroy() {

	}

}