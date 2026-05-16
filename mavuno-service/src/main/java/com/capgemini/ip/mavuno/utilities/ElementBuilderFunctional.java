package com.capgemini.ip.mavuno.utilities;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.log4j.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.bean.node.ParentRelativeLayout;
import com.google.gson.Gson;

public class ElementBuilderFunctional {

    private static Logger logger = Logger.getLogger(ElementBuilderFunctional.class);

    public static final String[] tagsIgnore = {"B", "BLOCKQUOTE", "BR", "EM", "EMBED", "FONT", "FORM", "HEAD", "HR", "I", "META",
        "NOFRAMES", "NOSCRIPT", "OBJECT", "OPTGROUP", "OPTION", "PARAM", "S", "SCRIPT", "SMALL", "SPAN", "STRIKE", "STRONG",
        "STYLE", "TITLE", "TT", "U", "TBODY"};

    public static Element buildElement(final String json) {

        final Gson gsonObj = new Gson();
        final Element ele = gsonObj.fromJson(json, Element.class);
        return ele;
    }

    public static Map<String, Element> buildDOMMap(final JSONArray jsonArr) throws JSONException {

        final Map<String, Element> domMap = new HashMap<String, Element>();
        final List<Element> domList = new ArrayList<Element>();
        for (int i = 0; i < jsonArr.length(); i++) {
            final String s = jsonArr.getString(i);
            // System.out.println(s);
            // ElementBuilderFunctional.logger.info(s);
            final Element ele = buildElement(s);
            final JSONObject jsonObj = new JSONObject(s);
            final JSONObject attrs = jsonObj.getJSONObject("attributes");
            final Iterator<String> it = attrs.keys();
            final Map<String, String> attrMap = new HashMap<String, String>();
            while (it.hasNext()) {
                final String key = it.next();
                final String value = attrs.getString(key);
                attrMap.put(key, value);
            }
            if (!ArrayUtils.contains(ElementBuilderFunctional.tagsIgnore, ele.getTagName())) {
                domList.add(ele);
            }

        }

        Collections.sort(domList);

        int i = 0;
        for (final Element ele : domList) {

            int j = i - 1;
            while (j >= 0) {
                if (ele.getPath().contains(domList.get(j).getPath())) {
                    ele.setParentEle(domList.get(j));
                    final ParentRelativeLayout parentLayout = new ParentRelativeLayout(domList.get(j).getX1(), domList.get(j)
                        .getX2(), domList.get(j).getY1(), domList.get(j).getY2(), ele.getX1(), ele.getX2(), ele.getY1(),
                        ele.getY2());
                    ele.setParentLayout(parentLayout);
                    break;
                }
                j--;
            }
            domMap.put(ele.getPath(), ele);
            i++;
        }

        return domMap;

    }

}
