package com.capgemini.ip.mavuno.persistence.service;

import java.sql.Timestamp;
import java.util.Collections;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.Registration;
import com.capgemini.ip.mavuno.persistence.entity.Role;
import com.capgemini.ip.mavuno.persistence.entity.SubOrganization;
import com.capgemini.ip.mavuno.persistence.entity.User;
import com.capgemini.ip.mavuno.persistence.interfaces.BatchDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.TestCaseDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.UserDAO;
import com.capgemini.ip.mavuno.persistence.interfaces.WaittimeConfigDAO;
import com.capgemini.ip.mavuno.service.bean.TestCaseDTO;
import com.capgemini.ip.mavuno.service.bean.UserProfileVO;
import com.capgemini.ip.mavuno.service.bean.form.UserForm;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.encryption.EncryptionService;

/**
 * The Class UserService.
 */
@Service
public class UserService {

	/** The user dao. */
	@Autowired
	private UserDAO userDAO;

	@Autowired
	private BatchDAO batchDAO;

	@Autowired
	private TestCaseDAO testCaseDAO;


	/** The sub organization service. */
	@Autowired
	private SubOrganizationService subOrganizationService;

	/** The role service. */
	@Autowired
	private RoleService roleService;

	/** The encryption service. */
	@Autowired
	private EncryptionService encryptionService;

	/** The waittime config dao. */
	@Autowired
	private WaittimeConfigDAO waittimeConfigDAO;

	/**
	 * Gets the user by username.
	 *
	 * @param username
	 *            the username
	 * @return the user by username
	 */
	public User getUserByUsername(final String username) {
		final User user = userDAO.getUserByUsername(username);
		return user;
	}

	/**
	 * Gets the user dao.
	 *
	 * @return the user dao
	 */
	public UserDAO getUserDAO() {
		return userDAO;
	}

	/**
	 * Sets the user dao.
	 *
	 * @param userDAO
	 *            the new user dao
	 */
	public void setUserDAO(final UserDAO userDAO) {
		this.userDAO = userDAO;
	}

	/**
	 * Adds the user.
	 *
	 * @param userForm
	 *            the user form
	 * @return the string
	 */
	public String addUser(final UserForm userForm) {

		final SubOrganization subOrganization = subOrganizationService.getSubOrganizationById(userForm.getSubOrganization());
		if (subOrganization.getCurrentUserCount() >= subOrganization.getMaxUserCount()) {
			return "Maximum Limit of " + subOrganization.getMaxUserCount()
				+ " users is reached for this SubOrganization. You can not create more users.";
		} else {
			final User user = new User();
			user.setUsername(userForm.getUsername());
			user.setEmailId(userForm.getEmailId());
			user.setPassword(userForm.getPassword());
			user.setLoginAttemptCount(0);
			user.setLockIndicator(false);
			user.setFirstname(userForm.getFirstname());
			user.setLastname(userForm.getLastname());
			user.setOtpLinkRequestedTime(new Timestamp(System.currentTimeMillis()));
			user.setOtpLinkGeneratedTime(new Timestamp(System.currentTimeMillis()));
			user.setDeleteIndicator(false);
			user.setCreationTimestamp(new Timestamp(System.currentTimeMillis()));
			user.setLastModifiedTimestamp(new Timestamp(System.currentTimeMillis()));
			subOrganization.setCurrentUserCount(subOrganization.getCurrentUserCount() + 1);
			user.setSubOrganization(subOrganization);
			final boolean updateCurrentUserCount = true;
			subOrganizationService.updateSubOrganization(subOrganization, updateCurrentUserCount);
			final Role role = roleService.getRoleById(userForm.getRole());
			user.setRole(role);
			userDAO.addUser(user);
			return "success";
		}

	}

	/**
	 * Update user.
	 *
	 * @param userDomain
	 *            the user domain
	 */
	public void updateUser(final User userDomain) {
		final User user = userDAO.getUserById(userDomain.getId());
		userDomain.setSubOrganization(user.getSubOrganization());
		userDomain.setRole(user.getRole());
		userDomain.setLastModifiedTimestamp(new Timestamp(System.currentTimeMillis()));
		userDAO.updateUser(userDomain);
	}

	/**
	 * Gets the user by email id.
	 *
	 * @param emailId
	 *            the email id
	 * @return the user by email id
	 */
	public User getUserByEmailId(final String emailId) {
		return userDAO.getUserByEmailId(emailId);
	}

	/**
	 * Unlock user.
	 *
	 * @param user
	 *            the user
	 * @return the string
	 */
	public String unlockUser(final User user) {
		String status = "failed";
		final User userDomain = userDAO.getUserByUsername(user.getUsername());
		if (userDomain != null && encryptionService.matches(user.getPassword(), userDomain.getPassword())) {
			if (!userDomain.isLockIndicator()) {
				status = "unlocked";
			} else {
				userDomain.setPassword(encryptionService.encode(user.getPassword()));
				userDomain.setLockIndicator(false);
				userDomain.setLoginAttemptCount(0);
				userDAO.updateUser(userDomain);
				status = "success";
			}

		}
		return status;
	}

	/**
	 * Gets the all users.
	 *
	 * @param user
	 *            the user
	 * @return the all users
	 */
	public List<User> getAllUsers(final User user) {
		return userDAO.getAllUsers(user);

	}

	/**
	 * Delete user.
	 *
	 * @param id
	 *            the id
	 */
	public void deleteUser(final Long id) {
		final User user = getUserById(id);
		final SubOrganization subOrganization = subOrganizationService.getSubOrganizationById(user.getSubOrganization().getId());
		subOrganization.setCurrentUserCount(subOrganization.getCurrentUserCount() - 1);
		final boolean updateCurrentUserCount = true;
		subOrganizationService.updateSubOrganization(subOrganization, updateCurrentUserCount);
		waittimeConfigDAO.deleteWaittimeConfig(id);
		userDAO.deleteUser(id);

	}

	/**
	 * Gets the user by id.
	 *
	 * @param id
	 *            the id
	 * @return the user by id
	 */
	public User getUserById(final Long id) {
		return userDAO.getUserById(id);
	}

	/**
	 * Gets the user by user name.
	 *
	 * @param username
	 *            the username
	 * @return the user by user name
	 */
	public User getUserByUserName(final String username) {
		return userDAO.getUserByUsername(username);
	}

	public String registerUser(final User user) {
		final Registration registration = new Registration();
		registration.setFirstname(user.getFirstname());
		registration.setLastname(user.getLastname());
		registration.setEmailId(user.getEmailId());
		registration.setComments(user.getComments());
		final boolean isMailStatus = userDAO.checkForExistingEmail(registration);
		if (isMailStatus) {
			return "Registration successful !!.You will get the access soon.";
		}
		return "This Email id is already registered with us.";
	}

	public void updateExpirationStatus(final User user) {
		this.userDAO.addExpirationURL(user);
	}

	public User validateExpirationURL(final String encryptedText) {
		final User userName = this.userDAO.getUserByExpirationURL(encryptedText);
		return userName;

	}

	public void unlockUser(final Long id) {
		final User userDomain = this.userDAO.getUserById(id);
		userDomain.setLockIndicator(false);
		userDomain.setLoginAttemptCount(0);
		this.userDAO.updateUser(userDomain);
	}

	public UserProfileVO getUserProfileVO(final String userName) {
		try {
			final User user = this.userDAO.getUserByUsername(userName);
			final User adminUser = this.userDAO.getAdminUser(user);
			final UserProfileVO userProfileVO = mapUserToUserProfileVO(user, adminUser);
			return userProfileVO;
		} catch (final Exception e) {
			return null;
		}
	}

	public UserProfileVO mapUserToUserProfileVO(final User user, final User adminUser) {
		final UserProfileVO userProfileVO = new UserProfileVO();

		userProfileVO.setCreationTimestamp(user.getCreationTimestamp().toString());
		userProfileVO.setEmailId(user.getEmailId());
		userProfileVO.setFirstName(user.getFirstname());
		userProfileVO.setLastLoginTimestamp(user.getLastLoginTimestamp().toString());
		userProfileVO.setLastName(user.getLastname());
		userProfileVO.setPassWord(user.getPassword());
		userProfileVO.setSubOrganisation(user.getSubOrganization().getName());
		userProfileVO.setUserName(user.getUsername());
		userProfileVO.setAdminName(adminUser.getUsername());

		final int completedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_COMPLETED);
		final int completedWithExcBatchCount = this.batchDAO.getBatchCounts(user.getUsername(),
			KeyConstants.EXECUTION_COMPLETED_EXCEPTION);
		final int failedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_EXCEPTION);
		final int intitializedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_INITIALIZED);
		final int killedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_KILLED);
		final int killingBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_KILLING);
		final int notStartedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_NOT_STARTED);
		final int partiallyKilledBatchCount = this.batchDAO.getBatchCounts(user.getUsername(),
			KeyConstants.EXECUTION_PARTIALLY_KILLED);
		final int queuedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_QUEUED_UP);
		final int startedBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_STARTED);
		final int runningBatchCount = this.batchDAO.getBatchCounts(user.getUsername(), KeyConstants.EXECUTION_RUNNING);

		final int totalBatchesCompleted = completedBatchCount + completedWithExcBatchCount + failedBatchCount + killedBatchCount
			+ partiallyKilledBatchCount;
		final int totalBatchesFailed = completedWithExcBatchCount + failedBatchCount;
		final int totalBatchesSuccessful = completedBatchCount;
		final int ongoingBatches = intitializedBatchCount + killingBatchCount + notStartedBatchCount + queuedBatchCount
			+ startedBatchCount + runningBatchCount;
		final int successfulPercent = completedBatchCount * 100 / totalBatchesCompleted;

		userProfileVO.setTotalBatchesExecuted(totalBatchesCompleted);
		userProfileVO.setTotalBatchesExecuting(ongoingBatches);
		userProfileVO.setTotalBatchesFailed(totalBatchesFailed);
		userProfileVO.setTotalBatchesSuccessful(totalBatchesSuccessful);
		userProfileVO.setSuccessRate(successfulPercent);

		final List<TestCaseDTO> testCaseDetails = this.batchDAO.getTestCasesForUser(user.getUsername());
		Collections.sort(testCaseDetails);
		final List<TestCaseDTO> testCaseDOList = testCaseDetails.subList(0, 11);
		userProfileVO.setTestCaseList(testCaseDOList);

		return userProfileVO;
	}
}
