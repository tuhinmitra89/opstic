package com.capgemini.ip.mavuno.service.comparator;

import java.util.List;
import java.util.Map;

/**
 * @author Mahendra Rathod
 * 
 * */
public interface UIComparisionService {

    public List<Map<String, List<String>>> compare(final List<String> refJsonList, final List<String> targetJsonList)
        throws Exception;

}
