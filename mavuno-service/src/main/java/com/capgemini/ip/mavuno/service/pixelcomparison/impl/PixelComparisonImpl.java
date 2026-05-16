package com.capgemini.ip.mavuno.service.pixelcomparison.impl;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;

import com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison;


/**
 * The Class PixelComparisonImpl.
 */
public class PixelComparisonImpl implements PixelComparison {

	/** The logger. */
	private static Logger logger = Logger.getLogger(PixelComparisonImpl.class);

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getTransitionImagesForRefToTarget(java.lang.String, java.io.File,
	 * java.lang.String)
	 */
	@Override
	public void getTransitionImagesForRefToTarget(final String folderPath, final File fileNameTwo, final String fileName) {
		try {
			final String referenceImagePath = folderPath + "Reference.png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage referenceImage = ImageIO.read(referenceImageFile);
			final BufferedImage targetImage = ImageIO.read(fileNameTwo);
			final int referenceImageWidth = referenceImage.getWidth();
			final int referenceImageHeight = referenceImage.getHeight();
			final int targetImageWidth = targetImage.getWidth();
			final int targetImageHeight = targetImage.getHeight();
			final int outputImageWidth = referenceImageWidth > targetImageWidth ? referenceImageWidth : targetImageWidth;
			final int outputImageHeight = referenceImageHeight > targetImageHeight ? referenceImageHeight : referenceImageHeight;
			final BufferedImage referenceImageNew = recreateImage(referenceImage, outputImageWidth, outputImageHeight);
			final BufferedImage targetImageNew = recreateImage(targetImage, outputImageWidth, outputImageHeight);
			int diff;
			int result;
			final double[] values = { 0.0, 0.01, 0.25, 0.50, 0.75, 1.0 };
			for (int count = 1; count <= 5; count++) {
				final BufferedImage imageFour = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_ARGB);
				final BufferedImage outImg = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_ARGB);
				final Graphics graphicsObj = outImg.getGraphics();
				for (int i = 0; i < outputImageHeight; i++) {
					for (int j = 0; j < outputImageWidth; j++) {
						final int rgb1 = referenceImageNew.getRGB(j, i);
						final int rgb2 = targetImageNew.getRGB(j, i);

						final int r1 = rgb1 >> 16 & 0xff;
						final int g1 = rgb1 >> 8 & 0xff;
						final int b1 = rgb1 & 0xff;

						final int r2 = rgb2 >> 16 & 0xff;
						final int g2 = rgb2 >> 8 & 0xff;
						final int b2 = rgb2 & 0xff;

						diff = Math.abs(r1 - r2);
						diff += Math.abs(g1 - g2);
						diff += Math.abs(b1 - b2);
						diff /= 3;
						result = diff << 16 | diff << 8 | diff;
						if (result != 0) {
							int targetPixel = targetImageNew.getRGB(j, i);
							final float factor = (float) values[count];
							targetPixel = (int) (factor * 255.0f) << 24 | targetPixel & 0x00ffffff;
							imageFour.setRGB(j, i, targetPixel);
						} else {
							int targetPixel = referenceImageNew.getRGB(j, i);
							final float factor = (float) 0.0;
							targetPixel = (int) (factor * 255.0f) << 24 | result & 0x00ffffff;
							imageFour.setRGB(j, i, targetPixel);
						}
					}
				}
				graphicsObj.drawImage(referenceImageNew, 0, 0, null);
				graphicsObj.drawImage(imageFour, 0, 0, null);
				final String tFormatScreenshotsFolderPath = folderPath + File.separator + "TScreenshots";
				final File tFormatScreenshotsFolder = new File(tFormatScreenshotsFolderPath);
				if (!tFormatScreenshotsFolder.exists()) {
					tFormatScreenshotsFolder.mkdirs();
				}
				final File output = new File(folderPath + File.separator + "TScreenshots" + File.separator + "TFormatScreenshot_"
					+ fileName + "_" + count + ".png");
				ImageIO.write(outImg, "png", output);
				try {
					Thread.sleep(1000);
				} catch (final InterruptedException exp) {
					exp.printStackTrace();
				}
			}
		} catch (final Exception exp) {
			exp.printStackTrace();
		}
	}


	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getDifferenceInXFormat(java.lang.String, java.io.File, java.lang.String)
	 */
	@Override
	public void getDifferenceInXFormat(final String folderPath, final File fileNameTwo, final String fileName) {
		try {
			final String referenceImagePath = folderPath + "Reference.png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage targetImage = ImageIO.read(fileNameTwo);
			final BufferedImage referenceImage = ImageIO.read(referenceImageFile);
			final int referenceImageWidth = referenceImage.getWidth();
			final int referenceImageHeight = referenceImage.getHeight();
			final int targetImageWidth = targetImage.getWidth();
			final int targetImageHeight = targetImage.getHeight();
			final int outputImageWidth = referenceImageWidth > targetImageWidth ? referenceImageWidth : targetImageWidth;
			final int outputImageHeight = referenceImageHeight > targetImageHeight ? referenceImageHeight : referenceImageHeight;
			final BufferedImage referenceImageNew = recreateImage(referenceImage, outputImageWidth, outputImageHeight);
			final BufferedImage targetImageNew = recreateImage(targetImage, outputImageWidth, outputImageHeight);
			final BufferedImage outImg = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_RGB);
			int diff;
			int result;
			for (int i = 0; i < outputImageHeight; i++) {
				for (int j = 0; j < outputImageWidth; j++) {
					final int rgb1 = referenceImageNew.getRGB(j, i);
					final int rgb2 = targetImageNew.getRGB(j, i);
					final int r1 = rgb1 >> 16 & 0xff;
					final int g1 = rgb1 >> 8 & 0xff;
					final int b1 = rgb1 & 0xff;
					final int r2 = rgb2 >> 16 & 0xff;
					final int g2 = rgb2 >> 8 & 0xff;
					final int b2 = rgb2 & 0xff;
					diff = Math.abs(r1 - r2);
					diff += Math.abs(g1 - g2);
					diff += Math.abs(b1 - b2);
					diff /= 3;
					result = diff << 16 | diff << 8 | diff;
					outImg.setRGB(j, i, result);
				}
			}
			final String xFormatScreenshotsFolder = folderPath + File.separator + "XScreenshots";
			final File xFormatScreenshotsFolderFolder = new File(xFormatScreenshotsFolder);
			if (!xFormatScreenshotsFolderFolder.exists()) {
				xFormatScreenshotsFolderFolder.mkdirs();
			}
			final File output = new File(xFormatScreenshotsFolder + File.separator + "XFormatScreenShot_" + fileName + ".png");
			ImageIO.write(outImg, "png", output);
		} catch (final Exception exp) {
			exp.printStackTrace();
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getDifferenceImageInBlackHighlight(java.lang.String, java.io.File,
	 * java.lang.String)
	 */
	@Override
	public void getDifferenceImageInBlackHighlight(final String folderPath, final File fileNameTwo, final String fileName) {
		try {
			final String referenceImagePath = folderPath + "Reference.png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage imageOne = ImageIO.read(referenceImageFile);

			final BufferedImage imageTwo = ImageIO.read(fileNameTwo);

			final int widthOne = imageOne.getWidth();
			final int heightOne = imageOne.getHeight();

			final int widthTwo = imageTwo.getWidth() > widthOne ? widthOne : imageTwo.getWidth();
			final int heightTwo = imageTwo.getHeight() > heightOne ? heightOne : imageTwo.getHeight();

			final double[] valueOne = { 0.0, 0.01, 0.20, 0.40, 0.60, 0.80, 1.0 };

			final BufferedImage outImg = new BufferedImage(widthTwo, heightTwo, BufferedImage.TYPE_INT_ARGB);

			final BufferedImage blendedImage = new BufferedImage(widthTwo, heightTwo, BufferedImage.TYPE_INT_ARGB);
			final Graphics graphicsObject = blendedImage.getGraphics();

			int diff;
			int result;

			for (int count = 1; count <= 6; count++) {
				for (int i = 0; i < heightTwo; i++) {
					for (int j = 0; j < widthTwo; j++) {
						final int rgb1 = imageOne.getRGB(j, i);
						final int rgb2 = imageTwo.getRGB(j, i);
						final int r1 = rgb1 >> 16 & 0xff;
						final int g1 = rgb1 >> 8 & 0xff;
						final int b1 = rgb1 & 0xff;
						final int r2 = rgb2 >> 16 & 0xff;
						final int g2 = rgb2 >> 8 & 0xff;
						final int b2 = rgb2 & 0xff;
						diff = Math.abs(r1 - r2);
						diff += Math.abs(g1 - g2);
						diff += Math.abs(b1 - b2);
						diff /= 3;
						result = diff << 16 | diff << 8 | diff;
						if (result == 0) {
							result = imageOne.getRGB(j, i);
						} else {
							final float factorTwo = (float) valueOne[count];
							result = (int) (factorTwo * 255.0f) << 24 | result & 0x00ffffff;
						}
						outImg.setRGB(j, i, result);
					}
				}

				graphicsObject.drawImage(imageOne, 0, 0, null);
				graphicsObject.drawImage(outImg, 0, 0, null);

				final String bhFormatScreenshotsFolderPath = folderPath + "BHScreenshots";
				final File bhFormatScreenshotsFolder = new File(bhFormatScreenshotsFolderPath);
				if (!bhFormatScreenshotsFolder.exists()) {
					bhFormatScreenshotsFolder.mkdirs();
				}

				final File outputRef = new File(folderPath + File.separator + "BHScreenshots" + File.separator
					+ "BHFormatScreenshot_" + fileName + "_" + count + ".png");
				ImageIO.write(blendedImage, "png", outputRef);

				try {
					Thread.sleep(0250);
				} catch (final InterruptedException exp) {
					logger.error(exp.getMessage(), exp);
				}
			}
		} catch (final Exception exp) {
			logger.error(exp.getMessage(), exp);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getDifferenceInXFormatForFUI(java.lang.String, java.io.File,
	 * java.lang.String, java.lang.String)
	 */
	@Override
	public int getDifferenceInXFormatForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath) {
		try {
			final String referenceImagePath = folderPath + fileName + ".png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage referenceImage = ImageIO.read(referenceImageFile);
			final BufferedImage targetImage = ImageIO.read(fileNameTwo);
			final int referenceImageWidth = referenceImage.getWidth();
			final int referenceImageHeight = referenceImage.getHeight();
			final int targetImageWidth = targetImage.getWidth();
			final int targetImageHeight = targetImage.getHeight();
			final int outputImageWidth = referenceImageWidth > targetImageWidth ? referenceImageWidth : targetImageWidth;
			final int outputImageHeight = referenceImageHeight > targetImageHeight ? referenceImageHeight : referenceImageHeight;
			final BufferedImage referenceImageNew = recreateImage(referenceImage, outputImageWidth, outputImageHeight);
			final BufferedImage targetImageNew = recreateImage(targetImage, outputImageWidth, outputImageHeight);
			final BufferedImage outImg = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_RGB);
			int diff;
			int result;
			int whiteCount = 0;
			for (int i = 0; i < outputImageHeight; i++) {
				for (int j = 0; j < outputImageWidth; j++) {
					final int rgb1 = referenceImageNew.getRGB(j, i);
					final int rgb2 = targetImageNew.getRGB(j, i);
					final int r1 = rgb1 >> 16 & 0xff;
					final int g1 = rgb1 >> 8 & 0xff;
					final int b1 = rgb1 & 0xff;
					final int r2 = rgb2 >> 16 & 0xff;
					final int g2 = rgb2 >> 8 & 0xff;
					final int b2 = rgb2 & 0xff;
					diff = Math.abs(r1 - r2);
					diff += Math.abs(g1 - g2);
					diff += Math.abs(b1 - b2);
					diff /= 3;
					result = diff << 16 | diff << 8 | diff;
					outImg.setRGB(j, i, result);
					final int r = result >> 16 & 0xff;
					final int g = result >> 8 & 0xff;
					final int b = result & 0xff;
					if (0.2126 * r + 0.7152 * g + 0.0722 * b > 64) {
						whiteCount++;
					}
				}
			}
			final String xFormatScreenshotsFolderPath = targetPath + File.separator + "XScreenshots";
			final File xFormatScreenshotsFolder = new File(xFormatScreenshotsFolderPath);
			if (!xFormatScreenshotsFolder.exists()) {
				xFormatScreenshotsFolder.mkdirs();
			}
			final File output = new File(xFormatScreenshotsFolderPath + File.separator + "XScreenshots_" + fileName + ".png");
			ImageIO.write(outImg, "png", output);
			final double finalPixelCount = outputImageWidth * outputImageHeight;
			final double diffPercentage = whiteCount / finalPixelCount;
			return (int) Math.round(diffPercentage * 100);
		} catch (final Exception exp) {
			logger.error(exp.getMessage(), exp);
			return 0;
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getDifferenceImageInBlackHighlightForFUI(java.lang.String, java.io.File,
	 * java.lang.String, java.lang.String)
	 */
	@Override
	public void getDifferenceImageInBlackHighlightForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath) {
		try {
			final String referenceImagePath = folderPath + "screenshot" + File.separator + fileName + ".png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage imageOne = ImageIO.read(referenceImageFile);

			final BufferedImage imageTwo = ImageIO.read(fileNameTwo);

			final int widthOne = imageOne.getWidth();
			final int heightOne = imageOne.getHeight();

			final int widthTwo = imageTwo.getWidth() > widthOne ? widthOne : imageTwo.getWidth();
			final int heightTwo = imageTwo.getHeight() > heightOne ? heightOne : imageTwo.getHeight();

			final double[] valueOne = { 0.0, 0.01, 0.20, 0.40, 0.60, 0.80, 1.0 };

			final BufferedImage outImg = new BufferedImage(widthTwo, heightTwo, BufferedImage.TYPE_INT_ARGB);

			final BufferedImage blendedImage = new BufferedImage(widthTwo, heightTwo, BufferedImage.TYPE_INT_ARGB);
			final Graphics graphicsObject = blendedImage.getGraphics();

			int diff;
			int result;

			for (int count = 1; count <= 6; count++) {
				for (int i = 0; i < heightTwo; i++) {
					for (int j = 0; j < widthTwo; j++) {
						final int rgb1 = imageOne.getRGB(j, i);
						final int rgb2 = imageTwo.getRGB(j, i);
						final int r1 = rgb1 >> 16 & 0xff;
						final int g1 = rgb1 >> 8 & 0xff;
						final int b1 = rgb1 & 0xff;
						final int r2 = rgb2 >> 16 & 0xff;
						final int g2 = rgb2 >> 8 & 0xff;
						final int b2 = rgb2 & 0xff;
						diff = Math.abs(r1 - r2);
						diff += Math.abs(g1 - g2);
						diff += Math.abs(b1 - b2);
						diff /= 3;
						result = diff << 16 | diff << 8 | diff;
						if (result == 0) {
							result = imageOne.getRGB(j, i);
						} else {
							final float factorTwo = (float) valueOne[count];
							result = (int) (factorTwo * 255.0f) << 24 | result & 0x00ffffff;
						}
						outImg.setRGB(j, i, result);
					}
				}

				graphicsObject.drawImage(imageOne, 0, 0, null);
				graphicsObject.drawImage(outImg, 0, 0, null);

				final String bhScreenshotsFolderPath = targetPath + File.separator + "BHScreenshots";
				final File bhScreenshotsFolder = new File(bhScreenshotsFolderPath);
				if (!bhScreenshotsFolder.exists()) {
					bhScreenshotsFolder.mkdirs();
				}

				final File outputRef = new File(bhScreenshotsFolderPath + File.separator + "BHScreenshots_" + fileName + "_"
					+ count + ".png");
				ImageIO.write(blendedImage, "png", outputRef);

				try {
					Thread.sleep(0250);
				} catch (final InterruptedException exp) {
					logger.error(exp.getMessage(), exp);
				}
			}
		} catch (final Exception exp) {
			logger.error(exp.getMessage(), exp);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.service.pixelcomparison.PixelComparison#
	 * getTransitionImagesForRefToTargetForFUI(java.lang.String, java.io.File,
	 * java.lang.String, java.lang.String)
	 */
	@Override
	public void getTransitionImagesForRefToTargetForFUI(final String folderPath, final File fileNameTwo, final String fileName,
		final String targetPath) {
		try {
			final String referenceImagePath = folderPath + fileName + ".png";
			final File referenceImageFile = new File(referenceImagePath);
			final BufferedImage referenceImage = ImageIO.read(referenceImageFile);
			final BufferedImage targetImage = ImageIO.read(fileNameTwo);
			final int referenceImageWidth = referenceImage.getWidth();
			final int referenceImageHeight = referenceImage.getHeight();
			final int targetImageWidth = targetImage.getWidth();
			final int targetImageHeight = targetImage.getHeight();
			final int outputImageWidth = referenceImageWidth > targetImageWidth ? referenceImageWidth : targetImageWidth;
			final int outputImageHeight = referenceImageHeight > targetImageHeight ? referenceImageHeight : referenceImageHeight;
			final BufferedImage referenceImageNew = recreateImage(referenceImage, outputImageWidth, outputImageHeight);
			final BufferedImage targetImageNew = recreateImage(targetImage, outputImageWidth, outputImageHeight);
			final BufferedImage imageFour = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_ARGB);
			final BufferedImage outImg = new BufferedImage(outputImageWidth, outputImageHeight, BufferedImage.TYPE_INT_ARGB);
			final Graphics graphicsObj = outImg.getGraphics();
			int diff;
			int result;
			final double[] values = { 0.0, 0.01, 0.25, 0.50, 0.75, 1.0 };
			for (int count = 1; count <= 5; count++) {
				for (int i = 0; i < outputImageHeight; i++) {
					for (int j = 0; j < outputImageWidth; j++) {
						final int rgb1 = referenceImageNew.getRGB(j, i);
						final int rgb2 = targetImageNew.getRGB(j, i);
						final int r1 = rgb1 >> 16 & 0xff;
						final int g1 = rgb1 >> 8 & 0xff;
						final int b1 = rgb1 & 0xff;
						final int r2 = rgb2 >> 16 & 0xff;
						final int g2 = rgb2 >> 8 & 0xff;
						final int b2 = rgb2 & 0xff;
						diff = Math.abs(r1 - r2);
						diff += Math.abs(g1 - g2);
						diff += Math.abs(b1 - b2);
						diff /= 3;
						result = diff << 16 | diff << 8 | diff;
						if (result != 0) {
							int targetPixel = targetImageNew.getRGB(j, i);
							final float factor = (float) values[count];
							targetPixel = (int) (factor * 255.0f) << 24 | targetPixel & 0x00ffffff;
							imageFour.setRGB(j, i, targetPixel);
						} else {
							int targetPixel = referenceImageNew.getRGB(j, i);
							final float factor = (float) 0.0;
							targetPixel = (int) (factor * 255.0f) << 24 | result & 0x00ffffff;
							imageFour.setRGB(j, i, targetPixel);
						}
					}
				}
				graphicsObj.drawImage(referenceImageNew, 0, 0, null);
				graphicsObj.drawImage(imageFour, 0, 0, null);
				final String TScreenshotsFolderPath = targetPath + File.separator + "TScreenshots";
				final File TScreenshotsFolder = new File(TScreenshotsFolderPath);
				if (!TScreenshotsFolder.exists()) {
					TScreenshotsFolder.mkdirs();
				}
				final File output = new File(TScreenshotsFolderPath + File.separator + "TScreenshots_" + fileName + "_" + count
					+ ".png");
				ImageIO.write(outImg, "png", output);
				try {
					Thread.sleep(1000);
				} catch (final InterruptedException exp) {
					logger.error(exp.getMessage(), exp);
				}
			}
		} catch (final IOException exp) {
			logger.error(exp.getMessage(), exp);
		}
	}


	/**
	 * Recreate image.
	 *
	 * @param bufferedImage
	 *            the buffered image
	 * @param outputWidthTwo
	 *            the output width two
	 * @param outputHeightTwo
	 *            the output height two
	 * @return the buffered image
	 */
	public BufferedImage recreateImage(final BufferedImage bufferedImage, final int outputWidthTwo, final int outputHeightTwo) {
		final BufferedImage newOutPutImage = new BufferedImage(outputWidthTwo, outputHeightTwo, BufferedImage.TYPE_INT_ARGB);
		for (int heightCounter = 0; heightCounter < outputHeightTwo; heightCounter++) {
			for (int widthCounter = 0; widthCounter < outputWidthTwo; widthCounter++) {
				try {
					final int sourceRGB = bufferedImage.getRGB(widthCounter, heightCounter);
					newOutPutImage.setRGB(widthCounter, heightCounter, sourceRGB);
				} catch (final ArrayIndexOutOfBoundsException e) {
					final Color color = new Color(255, 255, 255);
					newOutPutImage.setRGB(widthCounter, heightCounter, color.getRGB());
				}
			}
		}
		return newOutPutImage;
	}
}
