package com.capgemini.ip.mavuno.service.execution;

import java.io.IOException;
import java.util.concurrent.Future;

import org.json.JSONException;

import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;

/**
 * The Interface ExecutionService.
 */
public interface ExecutionService {

    /**
     * Execute batch test.
     *
     * @param executionBean
     *            the execution bean
     * @return the future
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     * @throws JSONException
     *             the JSON exception
     * @throws InterruptedException
     *             the interrupted exception
     */
    public Future<String> executeBatchTest(ExecutionBean executionBean) throws IOException, JSONException, InterruptedException;
}
