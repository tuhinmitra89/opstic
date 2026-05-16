package com.capgemini.ip.mavuno.persistence.interfaces;

import java.util.List;

import com.capgemini.ip.mavuno.persistence.entity.Registration;
import com.capgemini.ip.mavuno.persistence.entity.User;

/**
 * The Interface UserDAO.
 */
public interface UserDAO {

	/**
	 * Adds the user.
	 *
	 * @param user
	 *            the user
	 */
	public void addUser(User user);

	/**
	 * Gets the user by username.
	 *
	 * @param username
	 *            the username
	 * @return the user by username
	 */
	public User getUserByUsername(String username);

	/**
	 * Gets the user by email id.
	 *
	 * @param emailId
	 *            the email id
	 * @return the user by email id
	 */
	public User getUserByEmailId(String emailId);

	/**
	 * Gets the user list by sub organization.
	 *
	 * @param subOrganizationId
	 *            the sub organization id
	 * @return the user list by sub organization
	 */
	public List<User> getUserListBySubOrganization(Long subOrganizationId);

	/**
	 * Delete user.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteUser(Long id);

	/**
	 * Update user.
	 *
	 * @param user
	 *            the user
	 */
	public void updateUser(User user);

	/**
	 * Gets the all users.
	 *
	 * @param user
	 *            the user
	 * @return the all users
	 */
	public List<User> getAllUsers(User user);

	/**
	 * Gets the user by id.
	 *
	 * @param id
	 *            the id
	 * @return the user by id
	 */
	public User getUserById(Long id);

	/**
	 * Gets the admin user.
	 *
	 * @param user
	 *            the user
	 * @return the admin user
	 */
	public User getAdminUser(User user);

	/**
	 * Gets the global admin user.
	 *
	 * @return the global admin user
	 */
	public User getGlobalAdminUser();


	/**
	 * Check for existing email.
	 *
	 * @param registration
	 *            the registration
	 * @return true, if successful
	 */
	public boolean checkForExistingEmail(final Registration registration);

	public void addExpirationURL(User user);

	public User getUserByExpirationURL(final String expirationUrl);

}
