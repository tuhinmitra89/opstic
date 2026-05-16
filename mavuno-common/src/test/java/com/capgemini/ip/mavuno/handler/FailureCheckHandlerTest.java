package com.capgemini.ip.mavuno.handler;

import java.util.HashMap;
import java.util.Map;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.event.handler.FailureCheckHandler;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

// TODO: Auto-generated Javadoc
/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public class FailureCheckHandlerTest {

    /** The result map. */
    private final Map<Integer, Result> resultMap = new HashMap<Integer, Result>();

    /** The failure check handler. */
    private FailureCheckHandler failureCheckHandler;

    /**
     * Sets the up.
     *
     * @throws Exception
     *             the exception
     */
    @Before
    public void setUp() throws Exception {
        failureCheckHandler = new FailureCheckHandler();
    }

    /**
     * Tear down.
     *
     * @throws Exception
     *             the exception
     */
    @After
    public void tearDown() throws Exception {
        // Do Nothing.
    }


    /**
     * Failure check allowed flow.
     *
     * @throws MavunoException
     *             the mavuno exception
     */
    @Test
    public void failureCheckAllowedFlow() throws MavunoException {
        final EventContext eventContext = createEventContextForFailurecheckAllowed();
        failureCheckHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(3).getMessage(),
            "Failure check condition not satisfied, allowing further execution.");
    }

    /**
     * Failure check not allowed flow.
     *
     * @throws MavunoException
     *             the mavuno exception
     */
    @Test(expected = MavunoException.class)
    public void failureCheckNotAllowedFlow() throws MavunoException {
        final EventContext eventContext = createEventContextForFailurecheckNotAllowed();
        failureCheckHandler.handleEvent(eventContext);
        Assert.assertEquals(eventContext.getResultMap().get(3).getMessage(),
            "Failure check condition satisfied, not allowing further execution.");
    }

    @Test
    public void executeableTest() throws MavunoException {
        final EventContext eventContext = createEventContextForFailurecheckNotAllowed();
        failureCheckHandler.isExecutableEvent(eventContext);
        Assert.assertTrue(eventContext.getEventEnum().equals(EventEnum.tollcheck));
    }

    /**
     * Creates the event context for failurecheck allowed.
     *
     * @return the event context
     */
    private EventContext createEventContextForFailurecheckAllowed() {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.tollcheck);
        eventContext.setKeyWord("failurecheck");
        eventContext.setStep(new Integer(3));
        resultMap.put(1, new Result("Pass", "Clicked on element successfully"));
        resultMap.put(2, new Result("Pass", "Clicked on element successfully"));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }

    /**
     * Creates the event context for failurecheck not allowed.
     *
     * @return the event context
     */
    private EventContext createEventContextForFailurecheckNotAllowed() {
        final EventContext eventContext = new EventContext();
        eventContext.setEventEnum(EventEnum.tollcheck);
        eventContext.setKeyWord("failurecheck");
        eventContext.setStep(new Integer(3));
        resultMap.put(1, new Result("Fail", "Clicked on element successfully"));
        resultMap.put(2, new Result("Pass", "Clicked on element successfully"));
        eventContext.setResultMap(resultMap);
        eventContext.setWebElement(null);
        return eventContext;
    }
}
