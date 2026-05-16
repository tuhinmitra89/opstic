package com.capgemini.ip.mavuno.service.executor.impl;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.execution.impl.FunctionalExecutionProcessor;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.utilities.MavunoBeanProvider;

/**
 * The Class FunctionalExecutor.
 */
@Component
@Scope("prototype")
public class FunctionalExecutor extends Executor {

    /**
     * The logger variable.
     */
    private static final Logger logger = Logger.getLogger(FunctionalExecutor.class);

    /**
     * The mavunoBeanProvider variable.
     */
    @Autowired
    private MavunoBeanProvider mavunoBeanProvider;

    /**
     * Sets the mavuno bean provider.
     *
     * @param mavunoBeanProvider
     *            the mavunoBeanProvider to set
     */
    public void setMavunoBeanProvider(final MavunoBeanProvider mavunoBeanProvider) {
        this.mavunoBeanProvider = mavunoBeanProvider;
    }

    /*
     * (non-Javadoc)
     * 
     * @see java.lang.Runnable#run()
     */
    @Override
    public void run() {
        try {
            final FunctionalExecutionProcessor functionalExecutionProcessor = mavunoBeanProvider
                .getBean(FunctionalExecutionProcessor.class);
            functionalExecutionProcessor.setExecutor(this);
            functionalExecutionProcessor.process();
        } catch (final MavunoException e) {
            logger.error(e.getMessage());
        }
    }

}
