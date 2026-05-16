package com.capgemini.ip.mavuno.alm.utils;

import java.util.ArrayList;
import java.util.Collection;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import javax.xml.bind.annotation.XmlValue;


/**
 * The Class EntityDescriptor.
 */
@XmlRootElement(name = "EntityResourceDescriptor")
@XmlType(name = "", propOrder = {"table", "name", "label", "supportsHistory", "supportsAttachment", "supportsLock",
    "supportsGrouping", "supportsMailing", "supportsStorage", "supportsMultiValue", "supportsWorkflow", "supportsDataHidingFilter",
    "supportsVC", "supportsSubtypes", "supportsCopying", "extensionName", "siteEntity", "attributes", "firstLevelResource",
"secondLevelResources"})
public final class EntityDescriptor {

    /** The base url. */
    private String baseUrl;

    /** The collection name. */
    private String collectionName;

    /** The attributes. */
    private Collection<AttributeElement> attributes;

    /** The extension name. */
    private String extensionName;

    /** The is first level resource. */
    private IsFirstLevelResourceElement isFirstLevelResource;

    /** The label. */
    private String label;

    /** The name. */
    private String name;

    /** The is site entity. */
    private Boolean isSiteEntity;

    /** The supports attachment. */
    private BooleanWithURLType supportsAttachment;

    /** The supports data hiding filter. */
    private Boolean supportsDataHidingFilter;

    /** The supports grouping. */
    private BooleanWithURLType supportsGrouping;

    /** The supports history. */
    private BooleanWithURLType supportsHistory;

    /** The supports lock. */
    private BooleanWithURLType supportsLock;

    /** The supports mailing. */
    private BooleanWithURLType supportsMailing;

    /** The supports storage. */
    private BooleanWithURLType supportsStorage;

    /** The supports subtypes. */
    private SupportSubtypeInfo supportsSubtypes;

    /** The supports multi value. */
    private Boolean supportsMultiValue;

    /** The supports vc. */
    private BooleanWithURLType supportsVC;

    /** The supports workflow. */
    private Boolean supportsWorkflow;

    /** The table. */
    private String table;

    /** The second level resources. */
    private Collection<IsSecondLevelResourceElement> secondLevelResources;

    /** The supports copying. */
    private BooleanWithURLType supportsCopying;

    /**
     * Gets the base url.
     *
     * @return the base url
     */
    @XmlAttribute(name = "baseUrl", required = true)
    public final String getBaseUrl() {
        return baseUrl;
    }

    /**
     * Sets the base url.
     *
     * @param baseUrl
     *            the new base url
     */
    public final void setBaseUrl(final String baseUrl) {
        this.baseUrl = baseUrl;
    }

    /**
     * Gets the collection name.
     *
     * @return the collection name
     */
    @XmlAttribute(name = "collectionName", required = true)
    public final String getCollectionName() {
        return collectionName;
    }

    /**
     * Sets the collection name.
     *
     * @param collectionName
     *            the new collection name
     */
    public final void setCollectionName(final String collectionName) {
        this.collectionName = collectionName;
    }

    /**
     * Gets the attributes.
     *
     * @return the attributes
     */
    @XmlElementWrapper(name = "Attributes")
    @XmlElement(name = "Attribute")
    public Collection<AttributeElement> getAttributes() {
        if (attributes == null) {
            attributes = new ArrayList<AttributeElement>();
        }

        return attributes;
    }

    /**
     * Gets the second level resources.
     *
     * @return the second level resources
     */
    @XmlElementWrapper(name = "SecondLevelResources", required = false)
    @XmlElement(name = "IsSecondLevelResource")
    public Collection<IsSecondLevelResourceElement> getSecondLevelResources() {
        if (secondLevelResources == null) {
            secondLevelResources = new ArrayList<IsSecondLevelResourceElement>();
        }

        return secondLevelResources;
    }

    /**
     * Gets the extension name.
     *
     * @return the extension name
     */
    @XmlElement(name = "ExtensionName")
    public String getExtensionName() {
        return extensionName;
    }

    /**
     * Sets the extension name.
     *
     * @param extensionName
     *            the new extension name
     */
    public void setExtensionName(final String extensionName) {
        this.extensionName = extensionName;
    }

    /**
     * Checks if is first level resource.
     *
     * @return the checks if is first level resource element
     */
    @XmlElement(name = "IsFirstLevelResource")
    public IsFirstLevelResourceElement isFirstLevelResource() {
        return isFirstLevelResource;
    }

    /**
     * Sets the first level resource.
     *
     * @param firstLevelResource
     *            the new first level resource
     */
    public void setFirstLevelResource(final IsFirstLevelResourceElement firstLevelResource) {
        isFirstLevelResource = firstLevelResource;
    }

    /**
     * Gets the label.
     *
     * @return the label
     */
    @XmlElement(name = "Label")
    public String getLabel() {
        return label;
    }

    /**
     * Sets the label.
     *
     * @param label
     *            the new label
     */
    public void setLabel(final String label) {
        this.label = label;
    }

    /**
     * Gets the name.
     *
     * @return the name
     */
    @XmlElement(name = "Name")
    public String getName() {
        return name;
    }

    /**
     * Sets the name.
     *
     * @param name
     *            the new name
     */
    public void setName(final String name) {
        this.name = name;
    }

    /**
     * Gets the site entity.
     *
     * @return the site entity
     */
    @XmlElement(name = "IsSiteEntity")
    public Boolean getSiteEntity() {
        return isSiteEntity;
    }

    /**
     * Sets the site entity.
     *
     * @param siteEntity
     *            the new site entity
     */
    public void setSiteEntity(final Boolean siteEntity) {
        isSiteEntity = siteEntity;
    }

    /**
     * Gets the supports attachment.
     *
     * @return the supports attachment
     */
    @XmlElement(name = "SupportsAttachment")
    public BooleanWithURLType getSupportsAttachment() {
        return supportsAttachment;
    }

    /**
     * Sets the supports attachment.
     *
     * @param supportsAttachment
     *            the new supports attachment
     */
    public void setSupportsAttachment(final BooleanWithURLType supportsAttachment) {
        this.supportsAttachment = supportsAttachment;
    }

    /**
     * Gets the supports data hiding filter.
     *
     * @return the supports data hiding filter
     */
    @XmlElement(name = "SupportsDataHidingFilter")
    public Boolean getSupportsDataHidingFilter() {
        return supportsDataHidingFilter;
    }

    /**
     * Sets the supports data hiding filter.
     *
     * @param supportsDataHidingFilter
     *            the new supports data hiding filter
     */
    public void setSupportsDataHidingFilter(final Boolean supportsDataHidingFilter) {
        this.supportsDataHidingFilter = supportsDataHidingFilter;
    }

    /**
     * Gets the supports grouping.
     *
     * @return the supports grouping
     */
    @XmlElement(name = "SupportsGrouping")
    public BooleanWithURLType getSupportsGrouping() {
        return supportsGrouping;
    }

    /**
     * Sets the supports grouping.
     *
     * @param supportsGrouping
     *            the new supports grouping
     */
    public void setSupportsGrouping(final BooleanWithURLType supportsGrouping) {
        this.supportsGrouping = supportsGrouping;
    }

    /**
     * Gets the supports history.
     *
     * @return the supports history
     */
    @XmlElement(name = "SupportsHistory")
    public BooleanWithURLType getSupportsHistory() {
        return supportsHistory;
    }

    /**
     * Sets the supports history.
     *
     * @param supportsHistory
     *            the new supports history
     */
    public void setSupportsHistory(final BooleanWithURLType supportsHistory) {
        this.supportsHistory = supportsHistory;
    }

    /**
     * Gets the supports lock.
     *
     * @return the supports lock
     */
    @XmlElement(name = "SupportsLock")
    public BooleanWithURLType getSupportsLock() {
        return supportsLock;
    }

    /**
     * Sets the supports lock.
     *
     * @param supportsLock
     *            the new supports lock
     */
    public void setSupportsLock(final BooleanWithURLType supportsLock) {
        this.supportsLock = supportsLock;
    }

    /**
     * Gets the supports mailing.
     *
     * @return the supports mailing
     */
    @XmlElement(name = "SupportsMailing")
    public BooleanWithURLType getSupportsMailing() {
        return supportsMailing;
    }

    /**
     * Gets the supports storage.
     *
     * @return the supports storage
     */
    @XmlElement(name = "SupportsStorage")
    public BooleanWithURLType getSupportsStorage() {
        return supportsStorage;
    }

    /**
     * Sets the supports mailing.
     *
     * @param supportsMailing
     *            the new supports mailing
     */
    public void setSupportsMailing(final BooleanWithURLType supportsMailing) {
        this.supportsMailing = supportsMailing;
    }

    /**
     * Sets the supports storage.
     *
     * @param supportsStorage
     *            the new supports storage
     */
    public void setSupportsStorage(final BooleanWithURLType supportsStorage) {
        this.supportsStorage = supportsStorage;
    }

    /**
     * Gets the supports multi value.
     *
     * @return the supports multi value
     */
    @XmlElement(name = "SupportsMultiValue")
    public Boolean getSupportsMultiValue() {
        return supportsMultiValue;
    }

    /**
     * Sets the supports multi value.
     *
     * @param supportsMultiValue
     *            the new supports multi value
     */
    public void setSupportsMultiValue(final Boolean supportsMultiValue) {
        this.supportsMultiValue = supportsMultiValue;
    }

    /**
     * Gets the supports subtypes.
     *
     * @return the supports subtypes
     */
    @XmlElement(name = "SupportsSubtypes")
    public SupportSubtypeInfo getSupportsSubtypes() {
        return supportsSubtypes;
    }

    /**
     * Sets the supports subtypes.
     *
     * @param supportsSubtypes
     *            the new supports subtypes
     */
    public void setSupportsSubtypes(final SupportSubtypeInfo supportsSubtypes) {
        this.supportsSubtypes = supportsSubtypes;
    }

    /**
     * Gets the supports vc.
     *
     * @return the supports vc
     */
    @XmlElement(name = "SupportsVC")
    public BooleanWithURLType getSupportsVC() {
        return supportsVC;
    }

    /**
     * Sets the supports vc.
     *
     * @param supportsVC
     *            the new supports vc
     */
    public void setSupportsVC(final BooleanWithURLType supportsVC) {
        this.supportsVC = supportsVC;
    }

    /**
     * Gets the supports workflow.
     *
     * @return the supports workflow
     */
    @XmlElement(name = "SupportsWorkflow")
    public Boolean getSupportsWorkflow() {
        return supportsWorkflow;
    }

    /**
     * Sets the supports workflow.
     *
     * @param supportsWorkflow
     *            the new supports workflow
     */
    public void setSupportsWorkflow(final Boolean supportsWorkflow) {
        this.supportsWorkflow = supportsWorkflow;
    }

    /**
     * Gets the table.
     *
     * @return the table
     */
    @XmlElement(name = "Table")
    public String getTable() {
        return table;
    }

    /**
     * Sets the table.
     *
     * @param table
     *            the new table
     */
    public void setTable(final String table) {
        this.table = table;
    }

    /**
     * Gets the supports copying.
     *
     * @return the supports copying
     */
    @XmlElement(name = "SupportsCopying")
    public BooleanWithURLType getSupportsCopying() {
        return supportsCopying;
    }

    /**
     * Sets the supports copying.
     *
     * @param supportsCopying
     *            the new supports copying
     */
    public void setSupportsCopying(final BooleanWithURLType supportsCopying) {
        this.supportsCopying = supportsCopying;
    }

    /**
     * The Class BooleanWithURLType.
     */
    @XmlRootElement
    public static class BooleanWithURLType {

        /** The url. */
        private String url;

        /** The value. */
        private Boolean value;

        /**
         * Gets the url.
         *
         * @return the url
         */
        @XmlAttribute(name = "url", required = true)
        public String getUrl() {
            return url;
        }

        /**
         * Sets the url.
         *
         * @param url
         *            the new url
         */
        public void setUrl(final String url) {
            this.url = url;
        }

        /**
         * Gets the value.
         *
         * @return the value
         */
        @XmlValue
        public Boolean getValue() {
            return value;
        }

        /**
         * Sets the value.
         *
         * @param value
         *            the new value
         */
        public void setValue(final Boolean value) {
            this.value = value;
        }
    }

    /**
     * The Class IsFirstLevelResourceElement.
     */
    @XmlRootElement(name = "IsFirstLevelResource")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class IsFirstLevelResourceElement extends BooleanWithURLType {

        /** The supports post. */
        @XmlAttribute(name = "supportsPOST")
        protected boolean supportsPOST;

        /** The supports get. */
        @XmlAttribute(name = "supportsGET")
        protected boolean supportsGET;

        /** The supports put. */
        @XmlAttribute(name = "supportsPUT")
        protected boolean supportsPUT;

        /** The supports delete. */
        @XmlAttribute(name = "supportsDELETE")
        protected boolean supportsDELETE;

        /**
         * Checks if is supports post.
         *
         * @return true, if is supports post
         */
        public boolean isSupportsPOST() {
            return supportsPOST;
        }

        /**
         * Checks if is supports get.
         *
         * @return true, if is supports get
         */
        public boolean isSupportsGET() {
            return supportsGET;
        }

        /**
         * Checks if is supports put.
         *
         * @return true, if is supports put
         */
        public boolean isSupportsPUT() {
            return supportsPUT;
        }

        /**
         * Checks if is supports delete.
         *
         * @return true, if is supports delete
         */
        public boolean isSupportsDELETE() {
            return supportsDELETE;
        }
    }

    /**
     * The Class AttributeElement.
     */
    @XmlRootElement(name = "Attribute")
    @XmlType
    public static final class AttributeElement {

        /** The name. */
        private String name;

        /** The value. */
        private String value;

        /**
         * Gets the name.
         *
         * @return the name
         */
        @XmlAttribute(name = "name")
        public String getName() {
            return name;
        }

        /**
         * Sets the name.
         *
         * @param name
         *            the new name
         */
        public void setName(final String name) {
            this.name = name;
        }

        /**
         * Gets the value.
         *
         * @return the value
         */
        @XmlValue
        public String getValue() {
            return value;
        }

        /**
         * Sets the value.
         *
         * @param value
         *            the new value
         */
        public void setValue(final String value) {
            this.value = value;
        }
    }

    /**
     * The Class IsSecondLevelResourceElement.
     */
    @XmlRootElement(name = "IsSecondLevelResource")
    @XmlAccessorType(XmlAccessType.FIELD)
    public static final class IsSecondLevelResourceElement extends IsFirstLevelResourceElement {

        /** The parent entity. */
        @XmlAttribute(name = "parentEntity", required = true)
        private String parentEntity;

        /**
         * Gets the parent entity.
         *
         * @return the parent entity
         */
        public String getParentEntity() {
            return parentEntity;
        }
    }

    /**
     * The Class SupportSubtypeInfo.
     */
    @XmlRootElement
    @XmlAccessorType(XmlAccessType.FIELD)
    public static class SupportSubtypeInfo extends BooleanWithURLType {

        /** The sub type field name. */
        @XmlAttribute(name = "subTypeFieldName")
        protected String subTypeFieldName;

        /**
         * Gets the sub type field name.
         *
         * @return the sub type field name
         */
        public String getSubTypeFieldName() {
            return subTypeFieldName;
        }
    }
}
