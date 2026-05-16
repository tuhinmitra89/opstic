package com.capgemini.ip.mavuno.service.mapbean;

import java.util.Map;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;

/**
 * @author dinejain
 * 
 */
public interface DriverInstanceCache {

    /**
     * @return
     */
    public Map<Integer, MavunoWebDriver> getDriverInstanceMap();

    /**
     * @param driverInstanceMap
     */
    public void setDriverInstanceMap(Map<Integer, MavunoWebDriver> driverInstanceMap);

}
