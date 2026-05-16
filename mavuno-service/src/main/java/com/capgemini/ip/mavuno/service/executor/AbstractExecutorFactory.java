package com.capgemini.ip.mavuno.service.executor;


import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public abstract class AbstractExecutorFactory {

    public abstract Executor getExecutor(final String executorType, final SingleThreadExecutionBean singleThreadExecutionBean,
        final String injectionScript, final String resultTemplatePath) throws Exception;
}
