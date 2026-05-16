package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.codehaus.jackson.annotate.JsonBackReference;
import org.hibernate.annotations.Type;

/**
 * The Class Batch.
 */
@Entity
@Table(name = "BATCH")
public class Batch {

	/** The batch id. */
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "BATCH_ID")
	private int batchId;

	/** The user name. */
	@Column(name = "USER_NAME")
	private String userName;

	/** The batch name. */
	@Column(name = "BATCH_NAM")
	private String batchName;

	/** The batch type. */
	@Column(name = "BATCH_TYPE")
	private String batchType;

	/** The batch status. */
	@Column(name = "BATCH_STATUS")
	private String batchStatus;

	/** The start dtm. */
	@Column(name = "START_TIMESTAMP")
	private Timestamp startDtm;

	/** The end dtm. */
	@Column(name = "END_TIMESTAMP")
	private Timestamp endDtm;

	/** The batch test. */
	@OneToMany(mappedBy = "batch", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@JsonBackReference
	private Set<Execution> batchTest;

	/** The grid url. */
	@Column(name = "GRID_URL")
	private String gridUrl;

	/** The batch active. */
	@Column(name = "BATCH_ACTIVE", nullable = false)
	@Type(type = "yes_no")
	private boolean batchActive = false;

	/** The is reference required. */
	@Column(name = "REFERENCE_REQUIRED", nullable = false)
	@Type(type = "yes_no")
	private boolean isreferenceRequired;

	/** The alm test set id. */
	@Column(name = "ALM_TESTSET_ID")
	private long almTestSetId;

	/** The auto rerun count. */
	@Column(name = "AUTO_RERUN_COUNT")
	private long autoRerunCount;

	/** The root batch name. */
	@Column(name = "ROOT_BATCH_NAM")
	private String rootBatchName;

	@Column(name = "IS_ALM_SYNCED")
	private String isAlmSynced;

	/**
	 * Gets the batch id.
	 *
	 * @return the batch id
	 */
	public int getBatchId() {
		return batchId;
	}

	/**
	 * Sets the batch id.
	 *
	 * @param batchId
	 *            the new batch id
	 */
	public void setBatchId(final int batchId) {
		this.batchId = batchId;
	}

	/**
	 * Gets the user name.
	 *
	 * @return the user name
	 */
	public String getUserName() {
		return userName;
	}

	/**
	 * Sets the user name.
	 *
	 * @param userName
	 *            the new user name
	 */
	public void setUserName(final String userName) {
		this.userName = userName;
	}

	/**
	 * Gets the batch name.
	 *
	 * @return the batch name
	 */
	public String getBatchName() {
		return batchName;
	}

	/**
	 * Sets the batch name.
	 *
	 * @param batchName
	 *            the new batch name
	 */
	public void setBatchName(final String batchName) {
		this.batchName = batchName;
	}

	/**
	 * Gets the batch type.
	 *
	 * @return the batch type
	 */
	public String getBatchType() {
		return batchType;
	}

	/**
	 * Sets the batch type.
	 *
	 * @param batchType
	 *            the new batch type
	 */
	public void setBatchType(final String batchType) {
		this.batchType = batchType;
	}

	/**
	 * Gets the batch status.
	 *
	 * @return the batch status
	 */
	public String getBatchStatus() {
		return batchStatus;
	}

	/**
	 * Sets the batch status.
	 *
	 * @param batchStatus
	 *            the new batch status
	 */
	public void setBatchStatus(final String batchStatus) {
		this.batchStatus = batchStatus;
	}

	/**
	 * Gets the start dtm.
	 *
	 * @return the start dtm
	 */
	public Timestamp getStartDtm() {
		return startDtm;
	}

	/**
	 * Sets the start dtm.
	 *
	 * @param startDtm
	 *            the new start dtm
	 */
	public void setStartDtm(final Timestamp startDtm) {
		this.startDtm = startDtm;
	}

	/**
	 * Gets the end dtm.
	 *
	 * @return the end dtm
	 */
	public Timestamp getEndDtm() {
		return endDtm;
	}

	/**
	 * Sets the end dtm.
	 *
	 * @param endDtm
	 *            the new end dtm
	 */
	public void setEndDtm(final Timestamp endDtm) {
		this.endDtm = endDtm;
	}

	/**
	 * Gets the batch test.
	 *
	 * @return the batch test
	 */
	public Set<Execution> getBatchTest() {
		return batchTest;
	}

	/**
	 * Sets the batch test.
	 *
	 * @param batchTest
	 *            the new batch test
	 */
	public void setBatchTest(final Set<Execution> batchTest) {
		this.batchTest = batchTest;
	}

	/**
	 * Gets the grid url.
	 *
	 * @return the grid url
	 */
	public String getGridUrl() {
		return gridUrl;
	}

	/**
	 * Sets the grid url.
	 *
	 * @param gridUrl
	 *            the new grid url
	 */
	public void setGridUrl(final String gridUrl) {
		this.gridUrl = gridUrl;
	}

	/**
	 * Checks if is batch active.
	 *
	 * @return true, if is batch active
	 */
	public boolean isBatchActive() {
		return batchActive;
	}

	/**
	 * Sets the batch active.
	 *
	 * @param batchActive
	 *            the new batch active
	 */
	public void setBatchActive(final boolean batchActive) {
		this.batchActive = batchActive;
	}

	/**
	 * Checks if is isreference required.
	 *
	 * @return true, if is isreference required
	 */
	public boolean isIsreferenceRequired() {
		return isreferenceRequired;
	}

	/**
	 * Sets the isreference required.
	 *
	 * @param isreferenceRequired
	 *            the new isreference required
	 */
	public void setIsreferenceRequired(final boolean isreferenceRequired) {
		this.isreferenceRequired = isreferenceRequired;
	}

	/**
	 * Gets the alm test set id.
	 *
	 * @return the almTestSetId
	 */
	public long getAlmTestSetId() {
		return almTestSetId;
	}

	/**
	 * Sets the alm test set id.
	 *
	 * @param almTestSetId
	 *            the almTestSetId to set
	 */
	public void setAlmTestSetId(final long almTestSetId) {
		this.almTestSetId = almTestSetId;
	}

	/**
	 * Gets the auto rerun count.
	 *
	 * @return the auto rerun count
	 */
	public long getAutoRerunCount() {
		return autoRerunCount;
	}

	/**
	 * Sets the auto rerun count.
	 *
	 * @param autoRerunCount
	 *            the new auto rerun count
	 */
	public void setAutoRerunCount(final long autoRerunCount) {
		this.autoRerunCount = autoRerunCount;
	}

	public String getRootBatchName() {
		return rootBatchName;
	}

	public void setRootBatchName(final String rootBatchName) {
		this.rootBatchName = rootBatchName;
	}

	public String getIsAlmSynced() {
		return isAlmSynced;
	}

	public void setIsAlmSynced(final String isAlmSynced) {
		this.isAlmSynced = isAlmSynced;
	}
}
