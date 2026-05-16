package com.capgemini.ip.mavuno.utilities;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.persistence.entity.StepDOM;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.dom.DomComparator;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.service.execution.BatchExecutionBO;

/**
 * The Class XPathFinder.
 */
@Service("xpathFinder")
public class XPathFinder {

    /** The batch execution bo. */
    @Autowired
    private BatchExecutionBO batchExecutionBO;

    /**
     * Gets the x path.
     * 
     * @param testDriver
     *            the test driver
     * @param refPath
     *            the ref path
     * @param injectionScript
     *            the injection script
     * @param key
     *            the key
     * @param isUIComparisonRequired
     *            the is ui comparison required
     * @return the x path
     * @throws IOException
     *             Signals that an I/O exception has occurred.
     * @throws JSONException
     *             the JSON exception
     */
    public Object[] getXPath(final WebDriver testDriver, final String refPath, final String injectionScript, final String key,
        final boolean isUIComparisonRequired) throws IOException, JSONException {

        final WebDriver testDriverLocal = testDriver;
        final Object[] returnObjArray = new Object[2];
        // MavunoWebDriver referenceDriverLocal = referenceDriver;
        Map<String, Element> compareMap = null;
        Map<String, Element> refMap = null;
        List<String> domJsonList = null;
        final List<String> finalRefPaths = new ArrayList<String>();
        final DomComparator domComparator = new DomComparator();

        final StepDOM dom = batchExecutionBO.getDom(key);
        final JSONObject json = new JSONObject();

        if (dom != null) {
            json.put("reflist", (List<String>) ObjectUtility.getJavaObject(dom.getDomList()));
            refMap = ElementBuilderFunctional.buildDOMMap(json.getJSONArray("reflist"));
            // ASSUMED THAT XPATH FINDER WORKS ONLY FOR TARGET
            domJsonList = getFinalDom(testDriverLocal, injectionScript, isUIComparisonRequired, ElementAttributeEnum.xpath,
                refPath, false);

            if (domJsonList != null) {
                json.put("comList", domJsonList);
            }
            returnObjArray[0] = domJsonList;

            if (domJsonList != null) {
                compareMap = ElementBuilderFunctional.buildDOMMap(json.getJSONArray("comList"));
            }

            final Map<String, String> matchedDOM = domComparator.matchDoms(compareMap, refMap, finalRefPaths);
            if (matchedDOM != null && matchedDOM.containsKey(refPath)) {
                returnObjArray[1] = matchedDOM.get(refPath);
            }
        }


        return returnObjArray;
    }

    /**
     * Gets the final dom.
     * 
     * @param testDriverLocal
     *            the test driver local
     * @param injectionScript
     *            the injection script
     * @param isComplDOMRequired
     *            the is compl dom required
     * @param searchBy
     *            the search by
     * @param searchValue
     *            the search value
     * @param isFromReference
     *            the is from reference
     * @return the final dom
     */
    public List<String> getFinalDom(final WebDriver testDriverLocal, final String injectionScript,
        final boolean isComplDOMRequired, final ElementAttributeEnum searchBy, final String searchValue,
        final boolean isFromReference) {
        List<String> domJsonList = null;
        final Object[] arguments = new Object[3];

        String readElementsChar = "";
        String elementBy = "";
        String elementByValue = "";

        /* injectScript will be set false for elements with ID and Name */
        boolean injectScript = false;

        /**
         *
         */
        // INCASE OF FUNCTIONAL
        if (!isComplDOMRequired) {

            if (searchBy.equals(ElementAttributeEnum.xpath) || searchBy.equals(ElementAttributeEnum.path)) {
                // ON THE BASIS OF XPATH
                if (searchValue.startsWith("IFRAME")) {
                    // STARTS WITH IFRAME ASSUMING THAT THERE IS NO NAME AND ID
                    // IN
                    // CASE OF IFRAME.
                    readElementsChar = "I";

                } else {
                    readElementsChar = "NI"; //
                }
                elementBy = "XPATH";
                injectScript = true;
            }
            final String[] searchValueStringArr = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
            elementByValue = searchValueStringArr[0];
            if (isFromReference) {
                readElementsChar = "";
            }
        } else {
            readElementsChar = "A"; // INCASE OF FUNCTIONALUI
            injectScript = true;
        }


        arguments[0] = readElementsChar;
        arguments[1] = elementBy;
        arguments[2] = elementByValue;

        if (injectScript && testDriverLocal instanceof JavascriptExecutor) {
            ((JavascriptExecutor) testDriverLocal)
                .executeScript("try{document.documentElement.style.overflow = 'hidden';document.body.scroll = 'no';}catch(e){}");
            final String javaScript = injectionScript.replace("init();", "")
                + " readElementsChar = arguments[0]; elementBy =arguments[1];  elementByValue =arguments[2]; init(); return seleniumGlobal;";
            final Object domObject = ((JavascriptExecutor) testDriverLocal).executeScript(javaScript, arguments);
            ((JavascriptExecutor) testDriverLocal)
                .executeScript("try{document.documentElement.style.overflow = 'auto';document.body.scroll = 'yes';}catch(e){}");

            if (domObject instanceof String) {
                domJsonList = new ArrayList<String>();
                domJsonList.add((String) domObject);
            } else {
                domJsonList = (List<String>) domObject;
            }
            // FOR TEMP PURPOSE
            /*
             * for (Iterator<String> iterator = domJsonList.iterator();
             * iterator.hasNext();) { String string = (String) iterator.next();
             * System.out.println(string); }
             */
        }
        return domJsonList;
    }

}
