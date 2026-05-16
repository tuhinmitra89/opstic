package com.capgemini.ip.mavuno.utilities;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class IssueBuilder {

    public static void buildIssueMap(final Map<String, List<String>> accumulatedIssues, final String key, final String messageKey) {

        if (accumulatedIssues.containsKey(key)) {
            final List<String> finalList = accumulatedIssues.get(key);
            finalList.add(messageKey);
            accumulatedIssues.put(key, finalList);
        } else {
            final List<String> finalList = new ArrayList<String>();
            finalList.add(messageKey);
            accumulatedIssues.put(key, finalList);
        }

    }

}
