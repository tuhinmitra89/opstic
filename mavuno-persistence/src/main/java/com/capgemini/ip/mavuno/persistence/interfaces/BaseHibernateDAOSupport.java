/**
 * 
 */
package com.capgemini.ip.mavuno.persistence.interfaces;

import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * @author jvahadan
 * 
 */
public class BaseHibernateDAOSupport extends HibernateDaoSupport {

	/**
	 * 
	 */
	public BaseHibernateDAOSupport() {
		// TODO Auto-generated constructor stub
	}

	@Autowired
	public void anyMethodName(final SessionFactory sessionFactory) {
		setSessionFactory(sessionFactory);

	}

}
