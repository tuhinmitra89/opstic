package com.capgemini.ip.mavuno.utilities;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * The Class SpringApplicationContext.
 */
public class SpringApplicationContext {

    /** The spring application context. */
    static SpringApplicationContext springApplicationContext = null;

    /** The application context. */
    ApplicationContext applicationContext = null;

    /**
     * Instantiates a new spring application context.
     */
    private SpringApplicationContext() {
        applicationContext = new ClassPathXmlApplicationContext("crossBrowser-context.xml");
    }

    /**
     * Gets the single instance of SpringApplicationContext.
     *
     * @return single instance of SpringApplicationContext
     */
    public static SpringApplicationContext getInstance() {
        if (springApplicationContext == null) {
            springApplicationContext = new SpringApplicationContext();
        }
        return springApplicationContext;
    }

    /**
     * Gets the application context.
     *
     * @return the application context
     */
    public synchronized ApplicationContext getApplicationContext() {
        return applicationContext;
    }
}
