/**
 * 
 */
package com.capgemini.ip.mavuno.utilities;

import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

/**
 * The Class ApplicationContextProvider.
 *
 * @author nwahane
 */
public class ApplicationContextProvider implements ApplicationContextAware {

    /** The application context. */
    private ApplicationContext applicationContext;

    /**
     * Gets the application context.
     *
     * @return the applicationContext
     */
    public ApplicationContext getApplicationContext() {
        return this.applicationContext;
    }

    /**
     * Sets the application context.
     *
     * @param applicationContext
     *            the applicationContext to set
     */
    @Override
    public void setApplicationContext(final ApplicationContext applicationContext) {
        this.applicationContext = applicationContext;
    }


}
