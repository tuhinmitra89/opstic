package com.capgemini.ip.mavuno.persistence.entity;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "ALM_SETTING")
public class AlmSetting {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private long almSettingId;

    @Column(name = "USER_ID")
    private long mavunoUserId;

    @Column(name = "SERVER_URL")
    private String serverUrl;

    @Column(name = "LOGIN")
    private String almLoginName;

    @Column(name = "ALM_PASSWORD")
    private String almPassword;

    @Column(name = "DOMAIN")
    private String domainName;

    @Column(name = "PROJECT")
    private String projectName;

    @Column(name = "CREATION_TIMESTAMP")
    private Timestamp createTmStmp;

    @Column(name = "MODIFIED_TIMESTAMP")
    private Timestamp modifyTmStmp;

    @Column(name = "ACTIVE")
    private String isActive;

    /**
     * @return the almSettingId
     */
    public long getAlmSettingId() {
        return almSettingId;
    }

    /**
     * @param almSettingId
     *            the almSettingId to set
     */
    public void setAlmSettingId(long almSettingId) {
        this.almSettingId = almSettingId;
    }

    /**
     * @return the mavunoUserId
     */
    public long getMavunoUserId() {
        return mavunoUserId;
    }

    /**
     * @param mavunoUserId
     *            the mavunoUserId to set
     */
    public void setMavunoUserId(long mavunoUserId) {
        this.mavunoUserId = mavunoUserId;
    }

    /**
     * @return the serverUrl
     */
    public String getServerUrl() {
        return serverUrl;
    }

    /**
     * @param serverUrl
     *            the serverUrl to set
     */
    public void setServerUrl(String serverUrl) {
        this.serverUrl = serverUrl;
    }

    /**
     * @return the almLoginName
     */
    public String getAlmLoginName() {
        return almLoginName;
    }

    /**
     * @param almLoginName
     *            the almLoginName to set
     */
    public void setAlmLoginName(String almLoginName) {
        this.almLoginName = almLoginName;
    }

    /**
     * @return the almPassword
     */
    public String getAlmPassword() {
        return almPassword;
    }

    /**
     * @param almPassword
     *            the almPassword to set
     */
    public void setAlmPassword(String almPassword) {
        this.almPassword = almPassword;
    }

    /**
     * @return the domainName
     */
    public String getDomainName() {
        return domainName;
    }

    /**
     * @param domainName
     *            the domainName to set
     */
    public void setDomainName(String domainName) {
        this.domainName = domainName;
    }

    /**
     * @return the projectName
     */
    public String getProjectName() {
        return projectName;
    }

    /**
     * @param projectName
     *            the projectName to set
     */
    public void setProjectName(String projectName) {
        this.projectName = projectName;
    }

    /**
     * @return the createTmStmp
     */
    public Timestamp getCreateTmStmp() {
        return createTmStmp;
    }

    /**
     * @param createTmStmp
     *            the createTmStmp to set
     */
    public void setCreateTmStmp(Timestamp createTmStmp) {
        this.createTmStmp = createTmStmp;
    }

    /**
     * @return the modifyTmStmp
     */
    public Timestamp getModifyTmStmp() {
        return modifyTmStmp;
    }

    /**
     * @param modifyTmStmp
     *            the modifyTmStmp to set
     */
    public void setModifyTmStmp(Timestamp modifyTmStmp) {
        this.modifyTmStmp = modifyTmStmp;
    }

    /**
     * @return the isActive
     */
    public String getIsActive() {
        return isActive;
    }

    /**
     * @param isActive
     *            the isActive to set
     */
    public void setIsActive(String isActive) {
        this.isActive = isActive;
    }
}
