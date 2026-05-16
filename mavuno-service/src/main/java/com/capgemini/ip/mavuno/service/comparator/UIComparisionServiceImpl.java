package com.capgemini.ip.mavuno.service.comparator;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.dom.DomAnalyzer;
import com.capgemini.ip.mavuno.service.dom.DomComparator;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.TextComparator;

/**
 * @author Mahendra Rathod
 * 
 * */
@Service("uiComparisionService")
public class UIComparisionServiceImpl implements UIComparisionService {

    private final Logger logger = Logger.getLogger(UIComparisionServiceImpl.class);

    @Autowired
    DomComparator domComparator;// = new DomComparator();

    @Autowired
    DomAnalyzer domAnalyzer;// = new DomAnalyzer();

    @Autowired
    TextComparator textComparator;// = new TextComparator();

    public List<Map<String, List<String>>> compare(final List<String> refJsonList, final List<String> targetJsonList)
        throws Exception {
        final Map<String, List<String>> accumulatedDOMIssues = new HashMap<String, List<String>>();
        final Map<String, List<String>> accumulatedTextIssues = new HashMap<String, List<String>>();
        final Map<String, List<String>> accumulatedTextSizeIssues = new HashMap<String, List<String>>();

        Map<String, Element> compareMap = null;
        Map<String, Element> refMap = null;
        Map<String, Element> compareTextMap = null;
        Map<String, Element> refTextMap = null;

        try {
            final JSONObject json = new JSONObject();
            json.put("refList", refJsonList);
            json.put("comList", targetJsonList);

            compareMap = ElementBuilder.buildDOMMap(json.getJSONArray("comList"));
            compareTextMap = ElementBuilder.buildTextMap(json.getJSONArray("comList"));

            refMap = ElementBuilder.buildDOMMap(json.getJSONArray("refList"));
            refTextMap = ElementBuilder.buildTextMap(json.getJSONArray("refList"));

            final Map<String, String> matchedMap = this.domComparator.matchDoms(refMap, compareMap,
                new ArrayList<String>(refMap.keySet()));
            this.domAnalyzer.compareDomTree(refMap, compareMap, matchedMap, accumulatedDOMIssues);
            this.textComparator.matchDomText(refTextMap, compareTextMap, matchedMap, accumulatedTextIssues);
            this.textComparator.matchDomTextSize(refTextMap, compareTextMap, matchedMap, accumulatedTextSizeIssues);
        } catch (final Exception e) {
            logger.error(e.getMessage(), e);
        } catch (final Throwable t) {
            logger.error(t.getMessage(), t);
        }

        final List<Map<String, List<String>>> lst = new ArrayList<Map<String, List<String>>>();
        lst.add(accumulatedDOMIssues);
        lst.add(accumulatedTextIssues);
        lst.add(accumulatedTextSizeIssues);
        return lst;
    }

}
