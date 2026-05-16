package com.capgemini.mavuno.service;

import org.easymock.EasyMock;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.executor.Executor;
import com.capgemini.ip.mavuno.service.executor.ExecutorFactory;
import com.capgemini.ip.mavuno.service.executor.impl.FunctionalExecutor;
import com.capgemini.ip.mavuno.service.executor.impl.UIExecutor;
import com.capgemini.ip.mavuno.utilities.MavunoBeanProvider;


public class ExecutorFactoryTest {

    private MavunoBeanProvider mavunoBeanProvider;

    private ExecutorFactory executorFactory;

    private SingleThreadExecutionBean singleThreadExecutionBean;

    private Executor executor = null;

    @Before
    public void setUp() {

        mavunoBeanProvider = EasyMock.createMock(MavunoBeanProvider.class);

        executorFactory = new ExecutorFactory();

        executorFactory.setMavunoBeanProvider(mavunoBeanProvider);

        singleThreadExecutionBean = new SingleThreadExecutionBean();
    }

    @Test
    public void testGetUIExecutor() throws Exception {

        EasyMock.expect(mavunoBeanProvider.getBean(UIExecutor.class)).andReturn(new UIExecutor());

        EasyMock.replay(mavunoBeanProvider);

        executor = executorFactory.getExecutor(KeyConstants.TEST_SCRIPT_TYPE_UI, singleThreadExecutionBean, "UIInjectionScript",
            "resultTemplatePath");
        Assert.assertNotNull(executor);
        Assert.assertEquals(executor.getInjectionScript(), "UIInjectionScript");
    }

    @Test
    public void testGetFunctionalExecutor() throws Exception {

        EasyMock.expect(mavunoBeanProvider.getBean(FunctionalExecutor.class)).andReturn(new FunctionalExecutor());

        EasyMock.replay(mavunoBeanProvider);

        executor = executorFactory.getExecutor(KeyConstants.TEST_SCRIPT_TYPE_FUNCTIONAL, singleThreadExecutionBean,
            "FuncInjectionScript", "resultTemplatePath");
        Assert.assertEquals(executor.getInjectionScript(), "FuncInjectionScript");
    }
}
