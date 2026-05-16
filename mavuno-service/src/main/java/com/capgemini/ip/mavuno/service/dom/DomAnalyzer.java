package com.capgemini.ip.mavuno.service.dom;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.utilities.IssueBuilder;
import com.capgemini.ip.mavuno.utilities.SiblingComparator;
import com.capgemini.ip.mavuno.utilities.SiblingGraphTest;

@Service("domAnalyzer")
public class DomAnalyzer {

    private static Logger logger = Logger.getLogger(DomAnalyzer.class);

    public void compareDomTree(final Map<String, Element> referenceMap, final Map<String, Element> comparisionMap,
        final Map<String, String> matchedMap, final Map<String, List<String>> accumulatedIssues) {
        if (referenceMap != null && matchedMap != null && matchedMap.keySet() != null) {
            final Iterator<String> it = matchedMap.keySet().iterator();
            final ArrayList<String> positionList = new ArrayList<String>();
            final ArrayList<String> dimList = new ArrayList<String>();
            while (it.hasNext()) {
                final String comparisionPath = it.next();
                final String referencePath = matchedMap.get(comparisionPath);
                final Element refElement = referenceMap.get(referencePath);
                if (comparisionMap.containsKey(comparisionPath)) {
                    final Element compElement = comparisionMap.get(comparisionPath);
                    comparePosition(compElement, refElement, comparisionPath, positionList);
                    compareDimension(compElement, refElement, comparisionPath, dimList);
                } else {
                    // DomAnalyzer.logger.info("Node not matching for IE " +
                    // comparisionPath);
                }
            }

            final Set<String> finalMisMatch = new HashSet<String>();
            for (final String comparisionPath : dimList) {
                // compareParentRelativeLayout(matchedMap, comparisionPath,
                // referenceMap, comparisionMap, finalMisMatch,
                // accumulatedIssues);
                compareDimemsionsLayout(comparisionPath, accumulatedIssues);
            }
            for (final String comparisionPath : positionList) {
                compareParentRelativeLayout(matchedMap, comparisionPath, referenceMap, comparisionMap, finalMisMatch,
                    accumulatedIssues);
            }
            compareSiblingLayout(finalMisMatch, comparisionMap, referenceMap, matchedMap, accumulatedIssues);
        }
    }

    private void compareDimemsionsLayout(final String comparisionPath, final Map<String, List<String>> accumulatedIssues) {
        // logger.info("Dimenstions mismatch : " + comparisionPath);
        // finalMisMatch.add(comparisionPath);
        IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.DIMENSIONS_MISMATCH);
    }

    private void compareParentRelativeLayout(final Map<String, String> matchedMap, final String comparisionPath,
        final Map<String, Element> referenceMap, final Map<String, Element> comparisionMap, final Set<String> finalMisMatch,
        final Map<String, List<String>> accumulatedIssues) {

        final String referencePath = matchedMap.get(comparisionPath);
        if (comparisionMap.get(comparisionPath).getParentLayout() != null
            && referenceMap.get(referencePath).getParentLayout() != null) {
            final int ieTop = comparisionMap.get(comparisionPath).getParentLayout().getShiftPerTop(), ieBottom = comparisionMap
                .get(comparisionPath).getParentLayout().getShiftPerBottom(), ieLeft = comparisionMap.get(comparisionPath)
                .getParentLayout().getShiftPerLeft(), ieRight = comparisionMap.get(comparisionPath).getParentLayout()
                .getShiftPerRight(), chromeTop = referenceMap.get(referencePath).getParentLayout().getShiftPerTop(), chromeBottom = referenceMap
                .get(referencePath).getParentLayout().getShiftPerBottom(), chromeLeft = referenceMap.get(referencePath)
                .getParentLayout().getShiftPerLeft(), chromeRight = referenceMap.get(referencePath).getParentLayout()
                .getShiftPerRight();
            /*
             * if (!isInLimits(chromeBottom, ieBottom) ||
             * !isInLimits(chromeTop, ieTop) || !isInLimits(chromeLeft, ieLeft)
             * || !isInLimits(chromeRight, ieRight) && chromeBottom >= 0 &&
             * ieBottom >= 0 && chromeTop >= 0 && ieTop >= 0 && chromeLeft >= 0
             * && chromeRight >= 0 && ieLeft >= 0 && ieRight >= 0) {
             * 
             * finalMisMatch.add(comparisionPath);
             * 
             * }
             */

            if (!isInLimits(chromeBottom, ieBottom) || !isInLimits(chromeTop, ieTop) || !isInLimits(chromeLeft, ieLeft)
                || !isInLimits(chromeRight, ieRight)) {
                finalMisMatch.add(comparisionPath);
            }

            if (comparisionMap.get(comparisionPath).getParentLayout().getEdgeList().size() > 0) {
                if (referenceMap.get(referencePath).getParentLayout().getEdgeList().size() > 0) {
                    if (!(referenceMap.get(referencePath).getParentLayout().getEdgeList()
                        .containsAll(comparisionMap.get(comparisionPath).getParentLayout().getEdgeList()) && comparisionMap
                        .get(comparisionPath).getParentLayout().getEdgeList()
                        .containsAll(referenceMap.get(referencePath).getParentLayout().getEdgeList()))) {
                        IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.PARENT_EDGE_MISMATCH);
                    }
                } else {
                    IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.PARENT_EDGE_MISSING);
                }
            } else if (referenceMap.get(referencePath).getParentLayout().getEdgeList().size() > 0) {
                IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.PARENT_EDGE_ADDED);
            }
        }
    }

    private static void compareSiblingLayout(final Set<String> misMatch, final Map<String, Element> ieMap,
        final Map<String, Element> chromeMap, final Map<String, String> matchedMap,
        final Map<String, List<String>> accumulatedIssues) {
        // System.out.println("Before sibling comparision");
        // DomAnalyzer.logger.info("Before sibling comparision");
        // for (final String s : misMatch) {
        // System.out.println(s);
        // DomAnalyzer.logger.info(s);
        // }
        for (final String comparisionPath : misMatch) {
            // while(true){
            final String referencePath = matchedMap.get(comparisionPath);
            final Element chromeEle = chromeMap.get(referencePath);
            final SiblingGraphTest chromeSG = new SiblingGraphTest(chromeEle);
            final String parentPath = chromeEle.getParentEle().getPath();

            final Iterator<String> it = chromeMap.keySet().iterator();
            int chromeCount = 0;
            while (it.hasNext()) {
                final Element nextEle = chromeMap.get(it.next());
                if (nextEle.getParentEle() != null) {
                    if (nextEle.getParentEle().getPath().equals(parentPath) && !referencePath.equals(nextEle.getPath())) {
                        chromeSG.addElement(nextEle);
                        chromeCount++;
                    }
                }
            }

            final Element ieEle = ieMap.get(comparisionPath);
            final SiblingGraphTest ieSG = new SiblingGraphTest(ieEle);
            final String parentPathIe = ieEle.getParentEle().getPath();

            final Iterator<String> itIE = ieMap.keySet().iterator();
            int ieCount = 0;
            while (itIE.hasNext()) {
                final Element nextEle = ieMap.get(itIE.next());
                if (nextEle.getParentEle() != null) {
                    if (nextEle.getParentEle().getPath().equals(parentPathIe) && !comparisionPath.equals(nextEle.getPath())) {
                        ieSG.addElement(nextEle);
                        ieCount++;
                    }
                }
            }
            if (chromeCount > 0 && ieCount > 0) {
                if (!SiblingComparator.compareSiblingsForElement(ieSG, chromeSG, matchedMap)) {
                    // System.out.println("Accumulated final mismatch " +
                    // comparisionPath);
                    DomAnalyzer.logger.info("Accumulated final mismatch " + comparisionPath);
                    IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.SIBLINGS_LAYOUT_MISMATCH);
                }
            } else if (chromeCount == 0 && ieCount == 0) {
                // Do Nothing since if parent element is also misaligned then
                // it
                // will be taken care of else parent container is allright.
            } else {
                // System.out.println("Accumulated final mismatch " +
                // comparisionPath);
                DomAnalyzer.logger.info("Accumulated final mismatch " + comparisionPath);
                IssueBuilder.buildIssueMap(accumulatedIssues, comparisionPath, KeyConstants.SIBLINGS_LAYOUT_MISMATCH);
            }

            // }
        }
    }

    private static boolean isInLimits(final int chromeVal, final int ieVal) {
        if (!(chromeVal - ieVal == 0) && chromeVal != 0) {
            if (-5 <= (chromeVal - ieVal) * 100 / chromeVal && (chromeVal - ieVal) * 100 / chromeVal <= 5) {
                return true;
            } else {
                return false;
            }
        } else if (chromeVal - ieVal == 0) {
            return true;
        } else {
            return false;
        }

    }

    private static void compareDimension(final Element compElement, final Element refElement, final String path,
        final List<String> dimList) {
        boolean dimDiff = false;

        if (!(refElement.getDimension().getH() == compElement.getDimension().getH())) {
            final int hc = refElement.getDimension().getH();
            final int hi = compElement.getDimension().getH();
            dimDiff = dimensionComparison(hc, hi, dimDiff);
            // if (diffPerH <= -10 || diffPerH >= 10) {
            // logger.info(" *** Dimension Mismatch found for Height, path= "
            // + path);
            // dimDiff = true;
            // System.out.println("diffPerH " + diffPerH + " hc " + hc +
            // " hi " + hi);
            // DomAnalyzer.logger.info("diffPerH " + diffPerH + " hc " + hc
            // + " hi " + hi);
            // }
        }

        if (!(refElement.getDimension().getW() == compElement.getDimension().getW())) {
            final int wc = refElement.getDimension().getW();
            final int wi = compElement.getDimension().getW();
            dimDiff = dimensionComparison(wc, wi, dimDiff);
            // if (diffPerW <= -10 || diffPerW >= 10) {
            // logger.info(" *** Dimension Mismatch found for Height, path= "
            // + path);
            // logger.info("wc= " + wc + ", wi= " + wi + "Difference of " +
            // diffPerW + "%");
            // dimDiff = true;
            // System.out.println("diffPerW " + diffPerW + " wc " + wc +
            // " wi " + wi);
            // DomAnalyzer.logger.info("diffPerW " + diffPerW + " wc " + wc
            // + " wi " + wi);
            // }
        }

        if (dimDiff) {
            dimList.add(path);
        }
    }

    private static void comparePosition(final Element compElement, final Element refElement, final String path,
        final List<String> positionList) {
        boolean positionMismatch = false;
        if (compElement.getPosition().getX() > 0 || compElement.getPosition().getY() > 0) {
            if (compElement.getPosition().getX() != refElement.getPosition().getX()) {
                if (compElement.getParentEle() != null && refElement.getParentEle() != null) {
                    final Element parentElementComp = compElement.getParentEle();
                    final Element parentElementRef = (Element) refElement.getParentEle();

                    if (parentElementComp.getPosition().getX() - compElement.getPosition().getX() != parentElementRef.getPosition()
                        .getX() - refElement.getPosition().getX()) {
                        final int posc = parentElementRef.getPosition().getX() - refElement.getPosition().getX();
                        final int posi = parentElementComp.getPosition().getX() - compElement.getPosition().getX();

                        if (posc != 0) {
                            final int diffPosition = (posc - posi) * 100 / posc;
                            if (diffPosition <= -5 || diffPosition >= 5) {
                                // System.out.println(" *** Positions Mismatch found for Position= x, path= "
                                // + path);
                                // logger.info("posc= " + posc + ", posi= " +
                                // posi + "Difference of " + diffPosition +
                                // "%");
                                positionMismatch = true;
                            }
                        }
                    }
                }

            }

            if (compElement.getPosition().getY() != refElement.getPosition().getY()) {
                if (compElement.getParentEle() != null && refElement.getParentEle() != null) {
                    final Element parentElementComp = compElement.getParentEle();
                    final Element parentElementRef = (Element) refElement.getParentEle();

                    if (parentElementComp.getPosition().getY() - compElement.getPosition().getY() != parentElementRef.getPosition()
                        .getY() - refElement.getPosition().getY()) {
                        final int posc = parentElementRef.getPosition().getY() - refElement.getPosition().getY();
                        final int posi = parentElementComp.getPosition().getY() - compElement.getPosition().getY();
                        if (posc != 0) {
                            final int diffPosition = (posc - posi) * 100 / posc;
                            if (diffPosition <= -5 || diffPosition >= 5) {
                                // System.out.println(" *** Positions Mismatch found for Position= y, path= "
                                // + path);
                                // logger.info("posc= " + posc + ", posi= " +
                                // posi + "Difference of " + diffPosition +
                                // "%");
                                positionMismatch = true;
                            }
                        }
                    }
                }

            }

            if (positionMismatch) {
                positionList.add(path);
            }
        }
    }

    private static boolean dimensionComparison(final int referenceDimension, final int targetDimension, boolean dimensionDifference) {
        final int diffPercentage = Math.abs((referenceDimension - targetDimension) * 100 / referenceDimension);
        if (targetDimension <= 100 && diffPercentage >= 15) {
            dimensionDifference = true;
        } else if (targetDimension > 100 && targetDimension <= 200 && diffPercentage >= 14) {
            dimensionDifference = true;
        } else if (targetDimension > 200 && targetDimension <= 300 && diffPercentage >= 13) {
            dimensionDifference = true;
        } else if (targetDimension > 300 && targetDimension <= 500 && diffPercentage >= 12) {
            dimensionDifference = true;
        } else if (targetDimension > 500 && targetDimension <= 800 && diffPercentage >= 11) {
            dimensionDifference = true;
        } else if (targetDimension > 800 && diffPercentage >= 10) {
            dimensionDifference = true;
        }
        return dimensionDifference;
    }
}
