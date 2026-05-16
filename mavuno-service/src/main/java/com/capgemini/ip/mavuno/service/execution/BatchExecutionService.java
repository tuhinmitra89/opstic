package com.capgemini.ip.mavuno.service.execution;

import java.io.File;
import java.io.IOException;

import jxl.read.biff.BiffException;

import org.json.JSONException;

import com.capgemini.ip.mavuno.persistence.entity.Batch;
import com.capgemini.ip.mavuno.service.bean.executor.ExecutionBean;

/**
 * <p>
 * <b> TODO : Insert description of the class's responsibility/role. </b>
 * </p>
 */
public interface BatchExecutionService {


    public ExecutionBean createBatch(final File sourceFolder, final ExecutionBean executionBean,
        final BatchExecutionBO batchExecutionBO, final Batch bat, final String uploadPath) throws IOException;

    public ExecutionBean reExecute(final BatchExecutionBO batchExecutionBO, final Batch bat, ExecutionBean executionBean,
        final int batchId) throws IOException, JSONException, InterruptedException, BiffException;
}
