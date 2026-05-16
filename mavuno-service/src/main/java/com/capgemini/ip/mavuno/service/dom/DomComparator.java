package com.capgemini.ip.mavuno.service.dom;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.node.Element;


@Service("domComparator")
public class DomComparator {

    // private Logger logger = Logger.getLogger(DomComparator.class);
    private static final float XPATH = 0.75f;
    private static final float ATTR = 0.25f;
    private static final float THRESH_HOLD = 0.85f;
    private static String[] ignoredAttr = {"style", "type"};

    public Map<String, String> matchDoms(final Map<String, Element> referenceMap, final Map<String, Element> comparisionMap,
        final List<String> staticDOMList) {

        final Set<String> referencePaths = referenceMap.keySet();
        final Set<String> comparisionPaths = comparisionMap.keySet();
        Map<String, String> matchedEleMap = new HashMap<String, String>();
        final List<String> unmatchedElems = new ArrayList<String>();

        for (final String s : comparisionPaths) {
            if (referencePaths.contains(s)) {
                // Perfect match
                matchedEleMap.put(s, s);
            } else {
                float matchFact = 0f;
                String bestMatchedString = "";
                for (final String r : referencePaths) {
                    final float tempMatchFact = matchDOMfactor(r, s, referenceMap.get(r), comparisionMap.get(s));
                    if (tempMatchFact > DomComparator.THRESH_HOLD && tempMatchFact > matchFact) {
                        matchFact = tempMatchFact;
                        bestMatchedString = r;
                    }
                }
                if (matchFact > DomComparator.THRESH_HOLD) {
                    matchedEleMap.put(s, bestMatchedString);
                } else {
                    unmatchedElems.add(s);
                    // System.out.println("Unmatched DOMS " + s);
                    // this.logger.info("Unmatched DOMS " + s);
                }
            }
        }

        Map<String, String> tempMap = new HashMap<String, String>();

        final Iterator<String> it = matchedEleMap.keySet() != null ? matchedEleMap.keySet().iterator() : null;
        if (it != null) {
            while (it.hasNext()) {
                final String key = it.next();
                final String value = matchedEleMap.get(key);
                if (staticDOMList.contains(value)) {
                    tempMap.put(key, value);
                } else {
                    // System.out.println("Not to be checked " + value);
                    // this.logger.info("Not to be checked " + value);
                }
            }
        }

        matchedEleMap = tempMap;
        tempMap = null;

        return matchedEleMap;

    }

    private float matchDOMfactor(final String refrencePath, final String comparisonPath, final Element reference,
        final Element comparision) {
        final int XPATHMatchFact = StringUtils.getLevenshteinDistance(refrencePath, comparisonPath);
        final float xPathSim = 1 - XPATHMatchFact / (float) Math.max(refrencePath.length(), comparisonPath.length());

        final float attrMatchFact = getMapSimilarity(processAttr(reference.getAttributes()),
            processAttr(comparision.getAttributes()));

        final float matchFact = (DomComparator.XPATH * xPathSim) + (DomComparator.ATTR * attrMatchFact);

        return matchFact;
    }

    private Map<String, String> processAttr(final Map<String, String> attr) {
        for (final String ignored : DomComparator.ignoredAttr) {
            if (attr.containsKey(ignored)) {
                attr.remove(ignored);
            }
        }
        return attr;
    }

    private float getMapSimilarity(final Map<String, String> m1, final Map<String, String> m2) {

        if (m1 == null && m2 == null) {
            return 1;
        }
        if (m1 == null || m2 == null) {
            return 0;
        }

        final float total = m1.size() + m2.size();
        if (total == 0) {
            return 1;
        }

        return mapDiff(m1, m2) / total;
    }

    private int mapDiff(final Map<String, String> a, final Map<String, String> b) {
        int matchCount = 0;
        for (final String key : a.keySet()) {
            if (b.containsKey(key) && cleanAndCompare(a.get(key), b.get(key))) {
                matchCount++;
            }
        }
        for (final String key : b.keySet()) {
            if (a.containsKey(key) && cleanAndCompare(a.get(key), b.get(key))) {
                matchCount++;
            }
        }
        return matchCount;
    }

    public boolean cleanAndCompare(String str1, String str2) {
        str1 = str1.replaceAll("[\'\"\\s]", "");
        str2 = str2.replaceAll("[\'\"\\s]", "");
        return StringUtils.equals(str1, str2);
    }
}
