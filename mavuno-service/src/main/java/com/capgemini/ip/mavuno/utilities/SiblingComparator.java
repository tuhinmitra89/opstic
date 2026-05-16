package com.capgemini.ip.mavuno.utilities;

import java.util.Iterator;
import java.util.Map;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.service.bean.node.Issue;

public class SiblingComparator {

    private static final String HORIZONTAL = "HORIZONTAL";
    private static final String VERTICLE = "VERTICLE";
    private static final String EDGES = "EDGES";

    private static Logger logger = Logger.getLogger(SiblingComparator.class);

    public static boolean compareSiblingsForElement(final SiblingGraphTest compare, final SiblingGraphTest reference,
        final Map<String, String> matchingNode) {
        boolean check = false;

        if (compare.getMasterSiblingMap() != null) {
            if (reference.getMasterSiblingMap() != null) {
                if (compare.getMasterSiblingMap().keySet() != null) {
                    final Iterator<String> it = compare.getMasterSiblingMap().keySet().iterator();
                    outerLoop: while (it.hasNext()) {
                        final String xpathCompare = it.next();
                        final String xpathRef = matchingNode.get(xpathCompare);
                        if (reference.getMasterSiblingMap().containsKey(xpathRef)) {
                            if (compare.getMasterSiblingMap().get(xpathCompare).containsKey(SiblingComparator.EDGES)) {
                                if (reference.getMasterSiblingMap().get(xpathRef).containsKey(SiblingComparator.EDGES)
                                    && (reference.getMasterSiblingMap().get(xpathRef).get(SiblingComparator.EDGES).get(0)
                                        .equals(compare.getMasterSiblingMap().get(xpathCompare).get(SiblingComparator.EDGES).get(0)))) {
                                    check = true;
                                    break outerLoop;
                                } else {
                                    check = false;
                                    if (!reference.getMasterSiblingMap().get(xpathRef).containsKey(SiblingComparator.EDGES)) {
                                        // System.out.println("Edge Mismatch Element does not contain key EDGES for "
                                        // +
                                        // compare.getMasterSiblingMap().get(xpathCompare).get(EDGES).get(0));
                                        SiblingComparator.logger.info("Edge Mismatch Element does not contain key EDGES for "
                                            + compare.getMasterSiblingMap().get(xpathCompare).get(SiblingComparator.EDGES).get(0));
                                    } else {
                                        // System.out.println("Edge Mismatch Element "
                                        // +
                                        // reference.getMasterSiblingMap().get(xpathRef).get(EDGES).get(0)
                                        // + " Current "
                                        // +
                                        // compare.getMasterSiblingMap().get(xpathCompare).get(EDGES).get(0));
                                        SiblingComparator.logger.info("Edge Mismatch Element "
                                            + reference.getMasterSiblingMap().get(xpathRef).get(SiblingComparator.EDGES).get(0)
                                            + " Current "
                                            + compare.getMasterSiblingMap().get(xpathCompare).get(SiblingComparator.EDGES).get(0));
                                    }

                                    break outerLoop;
                                }
                            } else {
                                if (compare.getMasterSiblingMap().get(xpathCompare).containsKey(SiblingComparator.HORIZONTAL)
                                    && reference.getMasterSiblingMap().get(xpathRef).containsKey(SiblingComparator.HORIZONTAL)) {
                                    final Iterator<Issue> itHori = compare.getMasterSiblingMap().get(xpathCompare)
                                        .get(SiblingComparator.HORIZONTAL).iterator();
                                    while (itHori.hasNext()) {
                                        final Issue nextMatch = itHori.next();
                                        if (!(reference.getMasterSiblingMap().get(xpathRef).get(SiblingComparator.HORIZONTAL)
                                            .contains(nextMatch))) {
                                            // System.out.println("Horizontal Mismatch IE does not have "
                                            // + nextMatch);
                                            SiblingComparator.logger.info("Horizontal Mismatch IE does not have " + nextMatch);
                                            check = false;
                                            break outerLoop;
                                        }
                                    }

                                    check = true;
                                }

                                if (compare.getMasterSiblingMap().get(xpathCompare).containsKey(SiblingComparator.VERTICLE)
                                    && reference.getMasterSiblingMap().get(xpathRef).containsKey(SiblingComparator.VERTICLE)) {
                                    final Iterator<Issue> itHori = compare.getMasterSiblingMap().get(xpathCompare)
                                        .get(SiblingComparator.VERTICLE).iterator();
                                    while (itHori.hasNext()) {
                                        final Issue nextMatch = itHori.next();
                                        if (!(reference.getMasterSiblingMap().get(xpathRef).get(SiblingComparator.VERTICLE)
                                            .contains(nextMatch))) {
                                            // System.out.println("Verticle Mismatch IE does not have "
                                            // + nextMatch);
                                            SiblingComparator.logger.info("Verticle Mismatch IE does not have " + nextMatch);
                                            check = false;
                                            break outerLoop;
                                        }
                                    }

                                    check = true;
                                }
                            }

                        }
                    }
                }
            } else {
                // System.out.println("IE does not have sibling map for " +
                // compare.getMasterSiblingMap().toString());
                SiblingComparator.logger.info("IE does not have sibling map for " + compare.getMasterSiblingMap().toString());
                return false;
            }
        }
        return check;
    }

}
