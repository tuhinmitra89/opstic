package com.capgemini.ip.mavuno.utilities;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringEscapeUtils;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;

@Service("textComparator")
public class TextComparator {

    private final Logger logger = Logger.getLogger(TextComparator.class);

    public void matchDomText(final Map<String, Element> refMap, final Map<String, Element> compMap,
        final Map<String, String> matchedPaths, final Map<String, List<String>> accumulatedIssues) {

        final Map<String, String> comTextMap = getTextMap(compMap);
        final Map<String, String> refTextMap = getTextMap(refMap);

        if (comTextMap != null && refTextMap != null) {
            compareText(refTextMap, comTextMap, matchedPaths, accumulatedIssues);
        }

    }

    public void matchDomTextSize(final Map<String, Element> refMap, final Map<String, Element> compMap,
        final Map<String, String> matchedPaths, final Map<String, List<String>> accumulatedIssues) {
        final Map<String, Integer> comTextSizeMap = getTextSizeMap(compMap);
        final Map<String, Integer> refTextSizeMap = getTextSizeMap(refMap);

        if (comTextSizeMap != null && refTextSizeMap != null) {
            compareTextSize(refTextSizeMap, comTextSizeMap, matchedPaths, accumulatedIssues);
        }
    }

    private Map<String, Integer> getTextSizeMap(final Map<String, Element> eleMap) {
        Map<String, Integer> textsizemap = null;

        final Iterator<String> it = eleMap.keySet() != null ? eleMap.keySet().iterator() : null;
        if (it != null) {
            textsizemap = new HashMap<String, Integer>();
            while (it.hasNext()) {
                final String path = it.next();
                final Element ele = eleMap.get(path);
                if (ele.getText() != null && ele.getText().trim().length() > 0) {

                    textsizemap.put(path, ele.getTextsize());
                }
            }
        }

        return textsizemap;
    }

    private Map<String, String> getTextMap(final Map<String, Element> eleMap) {

        Map<String, String> textmap = null;

        final Iterator<String> it = eleMap.keySet() != null ? eleMap.keySet().iterator() : null;

        if (it != null) {
            textmap = new HashMap<String, String>();
            while (it.hasNext()) {
                final String path = it.next();
                final Element ele = eleMap.get(path);
                if (ele.getText() != null && ele.getText().trim().length() > 0) {
                    final String text = StringEscapeUtils.escapeHtml4(ele.getText().trim());
                    String decodedText = null;
                    try {
                        decodedText = URLDecoder.decode(text, "UTF-8");
                        // System.out.println(path +" :" + decodedText);
                        // this.logger.info(path + " :" + decodedText);
                    } catch (final UnsupportedEncodingException e) {
                        // TODO Auto-generated catch block
                        // e.printStackTrace();
                        this.logger.error("UnsupportedEncodingException Occured ", e);
                    }

                    textmap.put(path, decodedText);
                }
            }
        }

        return textmap;
    }

    private void compareText(final Map<String, String> refTextMap, final Map<String, String> compTextMap,
        final Map<String, String> matchedPaths, final Map<String, List<String>> accumulatedIssues) {

        for (final Map.Entry<String, String> entry : refTextMap.entrySet()) {
            final String key = entry.getKey();
            if (compTextMap.containsKey(key)) {
                // String comKey = matchedPaths.get(key);
                if (!entry.getValue().trim().equals(compTextMap.get(key).trim())) {
                    IssueBuilder.buildIssueMap(accumulatedIssues, key, KeyConstants.TEXT_MISMATCH);
                }
            }
        }
    }

    public void compareTextSize(final Map<String, Integer> refTextSizeMap, final Map<String, Integer> comTextSizeMap,
        final Map<String, String> matchedPaths, final Map<String, List<String>> accumulatedIssues) {
        for (final Map.Entry<String, Integer> entry : refTextSizeMap.entrySet()) {
            final String key = entry.getKey();
            if (comTextSizeMap.containsKey(key)) {
                final int refSize = entry.getValue();
                final int compSize = comTextSizeMap.get(key);
                final int sizeDeviation = Math.abs(refSize - compSize);
                final float percentageDeviation = ((float) sizeDeviation / (float) refSize) * 100;
                if (sizeDeviation != 0 && percentageDeviation > 10) {
                    IssueBuilder.buildIssueMap(accumulatedIssues, key, KeyConstants.TEXT_SIZEMISMATCH);
                }
            }
        }
    }
}
