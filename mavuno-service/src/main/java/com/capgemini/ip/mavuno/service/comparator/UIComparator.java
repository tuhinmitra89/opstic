package com.capgemini.ip.mavuno.service.comparator;


import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.service.bean.executor.SingleThreadExecutionBean;
import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.execution.ExecutionDetailsBO;
import com.capgemini.ip.mavuno.service.pixelcomparison.impl.PixelComparisonHandler;
import com.capgemini.ip.mavuno.utilities.ElementBuilder;
import com.capgemini.ip.mavuno.utilities.ElementHighlighter;

/**
 * The Class UIComparator.
 */
@Component
@Scope("prototype")
public class UIComparator implements Runnable {

	/** The logger. */
	private static Logger logger = Logger.getLogger(UIComparator.class);

	/** The ui comparision service. */
	@Autowired
	UIComparisionService uiComparisionService;

	/** The element highlighter. */
	@Autowired
	ElementHighlighter elementHighlighter;

	/** The execution details bo. */
	@Autowired
	private ExecutionDetailsBO executionDetailsBO;

	/** The single thread execution bean. */
	SingleThreadExecutionBean singleThreadExecutionBean;

	/** The event context. */
	EventContext eventContext;

	/** The target dom list. */
	List<String> targetDomList;

	/** The reference dom list. */
	List<String> referenceDomList;

	/**
	 * Gets the single thread execution bean.
	 *
	 * @return the single thread execution bean
	 */
	public SingleThreadExecutionBean getSingleThreadExecutionBean() {
		return singleThreadExecutionBean;
	}

	/**
	 * Sets the single thread execution bean.
	 *
	 * @param singleThreadExecutionBean
	 *            the new single thread execution bean
	 */
	public void setSingleThreadExecutionBean(final SingleThreadExecutionBean singleThreadExecutionBean) {
		this.singleThreadExecutionBean = singleThreadExecutionBean;
	}

	/**
	 * Gets the event context.
	 *
	 * @return the event context
	 */
	public EventContext getEventContext() {
		return eventContext;
	}

	/**
	 * Sets the event context.
	 *
	 * @param eventContext
	 *            the new event context
	 */
	public void setEventContext(final EventContext eventContext) {
		this.eventContext = eventContext;
	}

	/**
	 * Gets the target dom list.
	 *
	 * @return the target dom list
	 */
	public List<String> getTargetDomList() {
		return targetDomList;
	}

	/**
	 * Sets the target dom list.
	 *
	 * @param targetDomList
	 *            the new target dom list
	 */
	public void setTargetDomList(final List<String> targetDomList) {
		this.targetDomList = targetDomList;
	}

	/**
	 * Gets the reference dom list.
	 *
	 * @return the reference dom list
	 */
	public List<String> getReferenceDomList() {
		return referenceDomList;
	}

	/**
	 * Sets the reference dom list.
	 *
	 * @param referenceDomList
	 *            the new reference dom list
	 */
	public void setReferenceDomList(final List<String> referenceDomList) {
		this.referenceDomList = referenceDomList;
	}

	/**
	 * Compare.
	 *
	 * @param eventContext
	 *            the event context
	 * @param targetDomList
	 *            the target dom list
	 * @param referenceDomList
	 *            the reference dom list
	 * @param singleThreadExecutionBean
	 *            the single thread execution bean
	 */
	public void compare(final EventContext eventContext, final List<String> targetDomList, final List<String> referenceDomList,
		final SingleThreadExecutionBean singleThreadExecutionBean) {
		final String uiHtmlPath = eventContext.getScreenshotpath() + "/results/";
		int domDifferences = 0;
		int indivudualDomDifferences = 0;
		int xrayPer = 0;
		try {

			synchronized (singleThreadExecutionBean) {
				singleThreadExecutionBean.setUiStepsCount(singleThreadExecutionBean.getUiStepsCount() + 1);
			}

			List<Map<String, List<String>>> resultList;
			resultList = uiComparisionService.compare(referenceDomList, targetDomList);

			final Map<String, List<String>> accumulatedDOMIssues = resultList.get(0);
			final Map<String, List<String>> accumulatedTextIssues = resultList.get(1);
			final Map<String, List<String>> accumulatedTextSizeIssues = resultList.get(2);

			final JSONObject json = new JSONObject();
			json.put("comList", targetDomList);
			final Map<String, Element> compareMap = ElementBuilder.buildDOMMap(json.getJSONArray("comList"));
			final Map<String, Element> compareTextMap = ElementBuilder.buildTextMap(json.getJSONArray("comList"));

			String fileName = eventContext.getTestcaseName() + "_step"
				+ (eventContext.getStep() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS) + ".png";
			if ("scroll".equals(eventContext.getKeyWord())) {
				final int stepnum = eventContext.getStep() - KeyConstants.TESTCASE_INFORMATIVE_TOTAL_ROWS;
				final File dir = new File(uiHtmlPath + "/screenshot/");
				final String[] FileNameList = dir.list(new FilenameFilter() {
					@Override
					public boolean accept(final File dir, final String name) {
						return name.matches(".*" + stepnum + "_Scroll_.*.png$");
					}
				});

				for (int k = 0; k < FileNameList.length; k++) {
					fileName = FileNameList[k];
				}
			}

			String referenceScreenshotFolderPath = eventContext.getFolderPathForPixelComparisonFUIRef();
			referenceScreenshotFolderPath = referenceScreenshotFolderPath + File.separator + "Reference" + File.separator
				+ "results" + File.separator;

			final String imagePath = uiHtmlPath + "uiScreenShots" + File.separator + fileName;

			if (new File(uiHtmlPath + "screenshot" + File.separator + fileName).isFile()) {
				FileUtils.copyFile(new File(uiHtmlPath + "screenshot" + File.separator + fileName), new File(imagePath));

				// Pixel ComparisonFor FUI START
				final String targetPath = uiHtmlPath + "screenshot";
				final PixelComparisonHandler pixelCompHandler = new PixelComparisonHandler();

				final String folderName = singleThreadExecutionBean.getOs() + "_" + singleThreadExecutionBean.getBrowser() + "_"
					+ singleThreadExecutionBean.getVersion() + "_" + singleThreadExecutionBean.getExecutionId();

				String referenceScreenshotFolderPathForFUIRef = "";
				if (singleThreadExecutionBean.isHasBenchMarkReference()) {
					referenceScreenshotFolderPathForFUIRef = referenceScreenshotFolderPath + "screenshot" + File.separator
						+ folderName + File.separator;
				} else {
					referenceScreenshotFolderPathForFUIRef = referenceScreenshotFolderPath + "screenshot" + File.separator;
				}

				pixelCompHandler.getTransitionDifferenceAndWriteForFUI(referenceScreenshotFolderPathForFUIRef, imagePath,
					fileName.split(".png")[0], targetPath);

				xrayPer = pixelCompHandler.getTransitionDifferenceInXFormatForFUI(referenceScreenshotFolderPathForFUIRef,
					imagePath, fileName.split(".png")[0], targetPath);

				for (final String entry : accumulatedDOMIssues.keySet()) {
					final List<String> issueList = accumulatedDOMIssues.get(entry);
					final Element ele = compareMap.get(entry);
					elementHighlighter.markXpathSeperately(ele, imagePath, issueList);
					indivudualDomDifferences++;
				}

				for (final String entry : accumulatedTextIssues.keySet()) {
					final List<String> issueList = accumulatedTextIssues.get(entry);
					final Element ele = compareTextMap.get(entry);
					elementHighlighter.markXpathSeperately(ele, imagePath, issueList);
					indivudualDomDifferences++;
				}

				for (final String entry : accumulatedTextSizeIssues.keySet()) {
					final List<String> issueList = accumulatedTextSizeIssues.get(entry);
					final Element ele = compareTextMap.get(entry);
					elementHighlighter.markXpathSeperately(ele, imagePath, issueList);
					indivudualDomDifferences++;
				}

				for (final String entry : accumulatedDOMIssues.keySet()) {
					final List<String> issueList = accumulatedDOMIssues.get(entry);
					final Element ele = compareMap.get(entry);
					elementHighlighter.markXpath(ele, imagePath, issueList);
					domDifferences++;
				}

				for (final String entry : accumulatedTextIssues.keySet()) {
					final List<String> issueList = accumulatedTextIssues.get(entry);
					final Element ele = compareTextMap.get(entry);
					elementHighlighter.markXpath(ele, imagePath, issueList);
					domDifferences++;
				}

				for (final String entry : accumulatedTextSizeIssues.keySet()) {
					final List<String> issueList = accumulatedTextSizeIssues.get(entry);
					final Element ele = compareTextMap.get(entry);
					elementHighlighter.markXpath(ele, imagePath, issueList);
					domDifferences++;
				}
			}
		} catch (final IOException e) {
			logger.error(e.getMessage(), e);
		} catch (final Throwable e) {
			logger.error(e.getMessage(), e);
		} finally {
			executionDetailsBO.updateDiffPercentage(singleThreadExecutionBean.getExecutionId(), eventContext.getStep(), xrayPer,
				xrayPer, domDifferences);
			synchronized (singleThreadExecutionBean) {
				singleThreadExecutionBean.setUiStepsCount(singleThreadExecutionBean.getUiStepsCount() - 1);
			}
		}
	}

	/*
	 * (non-Javadoc)
	 *
	 * @see java.lang.Runnable#run()
	 */
	@Override
	public void run() {
		compare(eventContext, targetDomList, referenceDomList, singleThreadExecutionBean);
	}
}
