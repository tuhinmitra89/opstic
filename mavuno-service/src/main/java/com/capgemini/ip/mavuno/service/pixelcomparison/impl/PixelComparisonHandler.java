package com.capgemini.ip.mavuno.service.pixelcomparison.impl;

import java.io.File;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.service.keyword.KeywordExecutionService;

/**
 * The Class PixelComparisonHandler.
 */
public class PixelComparisonHandler {

	/** The logger. */
	private static Logger logger = Logger.getLogger(KeywordExecutionService.class);

	/**
	 * Gets the transition difference in x format.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param targetPath
	 *            the target path
	 * @param fileName
	 *            the file name
	 * @return the transition difference in x format
	 */
	public boolean getTransitionDifferenceInXFormat(final String folderPath, final String targetPath, final String fileName) {
		try {
			final File targetImageFile = new File(targetPath);
			new PixelComparisonImpl().getDifferenceInXFormat(folderPath, targetImageFile, fileName);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Gets the difference in black.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param targetPath
	 *            the target path
	 * @param fileName
	 *            the file name
	 * @return the difference in black
	 */
	public boolean getDifferenceInBlack(final String folderPath, final String targetPath, final String fileName) {
		try {
			final File targetImageFile = new File(targetPath);
			new PixelComparisonImpl().getDifferenceImageInBlackHighlight(folderPath, targetImageFile, fileName);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Gets the transition difference and write.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param targetPath
	 *            the target path
	 * @param fileName
	 *            the file name
	 * @return the transition difference and write
	 */
	public boolean getTransitionDifferenceAndWrite(final String folderPath, final String targetPath, final String fileName) {
		try {
			final File targetImageFile = new File(targetPath);
			new PixelComparisonImpl().getTransitionImagesForRefToTarget(folderPath, targetImageFile, fileName);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
		return true;
	}

	/**
	 * Gets the difference in black for fui.
	 *
	 * @param referenceScreenshotFolderPath
	 *            the reference screenshot folder path
	 * @param imagePath
	 *            the image path
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the difference in black for fui
	 */
	public boolean getDifferenceInBlackForFUI(final String referenceScreenshotFolderPath, final String imagePath,
		final String fileName, final String targetPath) {
		try {
			final File targetImageFile = new File(imagePath);
			new PixelComparisonImpl().getDifferenceImageInBlackHighlightForFUI(referenceScreenshotFolderPath, targetImageFile,
				fileName, targetPath);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return false;
		}
		return true;
	}


	/**
	 * Gets the transition difference and write for fui.
	 *
	 * @param referenceScreenshotFolderPath
	 *            the reference screenshot folder path
	 * @param imagePath
	 *            the image path
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the transition difference and write for fui
	 */
	public void getTransitionDifferenceAndWriteForFUI(final String referenceScreenshotFolderPath, final String imagePath,
		final String fileName, final String targetPath) {
		try {
			final File targetImageFile = new File(imagePath);
			new PixelComparisonImpl().getTransitionImagesForRefToTargetForFUI(referenceScreenshotFolderPath, targetImageFile,
				fileName, targetPath);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
		}
	}

	/**
	 * Gets the transition difference in x format for fui.
	 *
	 * @param referenceScreenshotFolderPath
	 *            the reference screenshot folder path
	 * @param imagePath
	 *            the image path
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the transition difference in x format for fui
	 */
	public int getTransitionDifferenceInXFormatForFUI(final String referenceScreenshotFolderPath, final String imagePath,
		final String fileName, final String targetPath) {
		try {
			final File targetImageFile = new File(imagePath);
			return new PixelComparisonImpl().getDifferenceInXFormatForFUI(referenceScreenshotFolderPath, targetImageFile, fileName,
				targetPath);
		} catch (final Exception e) {
			logger.error(e.getMessage(), e);
			return 0;
		}
	}
}
