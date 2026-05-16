package com.capgemini.ip.mavuno.service.pixelcomparison;

import java.io.File;

/**
 * The Interface PixelComparison.
 */
public interface PixelComparison {

	/**
	 * Gets the transition images for ref to target.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @return the transition images for ref to target
	 */
	public void getTransitionImagesForRefToTarget(final String folderPath, final File fileNameTwo, final String fileName);

	/**
	 * Gets the difference in x format.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @return the difference in x format
	 */
	public void getDifferenceInXFormat(final String folderPath, final File fileNameTwo, final String fileName);

	/**
	 * Gets the difference image in black highlight.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @return the difference image in black highlight
	 */
	public void getDifferenceImageInBlackHighlight(final String folderPath, final File fileNameTwo, final String fileName);

	/**
	 * Gets the difference in x format for fui.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the difference in x format for fui
	 */
	public int getDifferenceInXFormatForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath);

	/**
	 * Gets the difference image in black highlight for fui.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the difference image in black highlight for fui
	 */
	public void getDifferenceImageInBlackHighlightForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath);

	/**
	 * Gets the transition images for ref to target for fui.
	 *
	 * @param folderPath
	 *            the folder path
	 * @param fileNameTwo
	 *            the file name two
	 * @param fileName
	 *            the file name
	 * @param targetPath
	 *            the target path
	 * @return the transition images for ref to target for fui
	 */
	public void getTransitionImagesForRefToTargetForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath);

}
