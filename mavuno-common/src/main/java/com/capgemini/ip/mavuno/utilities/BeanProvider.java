package com.capgemini.ip.mavuno.utilities;

import com.capgemini.ip.mavuno.exception.MavunoException;

/**
 * The Interface BeanProvider.
 */
public interface BeanProvider {

    /**
     * Provides new bean for a given class from spring container.
     *
     * @param <T>
     *            the generic type
     * @param _class
     *            the _class
     * @return the bean
     * @throws MavunoException
     *             the mavuno exception
     */
    <T> T getBean(Class<T> _class) throws MavunoException;
}
