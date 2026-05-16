package com.capgemini.ip.mavuno.service.executor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.executor.impl.FunctionalExecutor;
import com.capgemini.ip.mavuno.service.executor.impl.UIExecutor;
import com.capgemini.ip.mavuno.utilities.ApplicationContextProvider;
import com.capgemini.ip.mavuno.utilities.MavunoBeanProvider;

/**
 * A factory for creating Executor objects.
 */
@Component
@Scope("prototype")
public class ExecutorFactory extends AbstractExecutorFactory {
   
    /*
     * public void setExecutorsMap(final Map<ExecutorTypeEnum, Executor>
     * executorsMap) { this.executorsMap = executorsMap; }
     */
    /**
     * The application context provider.
     *
     */
    @Autowired
    private ApplicationContextProvider applicationContextProvider;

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
     * @see
     * com.capgemini.ip.mavuno.executor.AbstractExecutorFactory#getExecutor
     * (java.lang.String,
     * com.capgemini.ip.mavuno.executor.beans.SingleThreadExecutionBean,
     * java.lang.String, java.lang.String,
     * com.capgemini.ip.mavuno.keyword.service.KeywordExecutionService)
     */
    @Override
    public Executor getExecutor(final String executorType, final SingleThreadExecutionBean singleThreadExecutionBean,
        final String injectionScript, final String resultTemplatePath) throws Exception {
        // ExecutorTypeEnum executortTypeEnum =
        // ExecutorTypeEnum.fromValue(executorType.replaceAll("\\s+", ""));
        Executor executor = null;

        // Executor executor = this.executorsMap.get(executortTypeEnum);
        if (executorType.equals(KeyConstants.TEST_SCRIPT_TYPE_UI)) {
            // executor = new UIExecutor();
            executor = mavunoBeanProvider.getBean(UIExecutor.class);
        } else {
            executor = mavunoBeanProvider.getBean(FunctionalExecutor.class);
            // executor = new FunctionalExecutor();
        }

        executor.setCommonDetails(injectionScript, resultTemplatePath);
        executor.setSingleThreadExecutionBean(singleThreadExecutionBean);
        // executor.setKeywordExecutionService(keywordExecutionService);
        return executor;
    }
}
