package com.capgemini.ip.mavuno.service.mapbean;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;

/**
 * The Class DriverInstanceCacheImpl.
 */
@Service("driverInstanceCache")
public class DriverInstanceCacheImpl implements DriverInstanceCache {

    /** The driver instance map. */
    public Map<Integer, MavunoWebDriver> driverInstanceMap;

    /**
     * Instantiates a new driver instance cache impl.
     */
    public DriverInstanceCacheImpl() {
        this.driverInstanceMap = new ConcurrentHashMap<Integer, MavunoWebDriver>();
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache#
     * getDriverInstanceMap()
     */
    @Override
    public Map<Integer, MavunoWebDriver> getDriverInstanceMap() {
        return this.driverInstanceMap;
    }

    /*
     * (non-Javadoc)
     * 
     * @see com.capgemini.ip.mavuno.service.mapbean.DriverInstanceCache#
     * setDriverInstanceMap(java.util.Map)
     */
    @Override
    public void setDriverInstanceMap(final Map<Integer, MavunoWebDriver> driverInstanceMap) {
        this.driverInstanceMap = driverInstanceMap;
    }


}
