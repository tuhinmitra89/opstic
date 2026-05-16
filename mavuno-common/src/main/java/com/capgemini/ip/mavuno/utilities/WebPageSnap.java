package com.capgemini.ip.mavuno.utilities;

import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;

import sun.misc.BASE64Decoder;

import com.capgemini.ip.mavuno.service.bean.executor.MavunoWebDriver;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.google.common.io.Files;

/**
 * The Class WebPageSnap.
 */
public class WebPageSnap {

	/** The logger. */
	private final Logger logger = Logger.getLogger(WebPageSnap.class);

	@Autowired
	ApplicationContextProvider applicationContextProvider;

	/** The mavuno utilities impl. */
	private final MavunoUtilitiesImpl mavunoUtilitiesImpl = new MavunoUtilitiesImpl();

	/**
	 * Gets the entire screenshot.
	 *
	 * @param chromedriver
	 *            the chromedriver
	 * @param imageFileName
	 *            the image file name
	 */
	public void GetEntireScreenshot(final WebDriver chromedriver, final String imageFileName) {
		boolean flag = true;
		final int totalWidth = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return document.body.scrollWidth"))
			.intValue();
		final int totalHeight = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return document.body.scrollHeight"))
			.intValue();
		final int viewportWidth = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return document.body.clientWidth"))
			.intValue();
		final int viewportHeight = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return window.innerHeight"))
			.intValue();

		final int remainderHeight = totalHeight % viewportHeight;
		final int remainderWidth = totalWidth % viewportWidth;
		final int residueHeight = -(remainderHeight - viewportHeight);
		final int residueWidth = -(remainderWidth - viewportWidth);

		final List<BufferedImage> verticalImages = new ArrayList<BufferedImage>();
		final BufferedImage entireImage = new BufferedImage(totalWidth, totalHeight, BufferedImage.TYPE_INT_RGB);
		BufferedImage horizontalImages = null;

		if (totalHeight >= viewportHeight || totalWidth >= viewportWidth) {
			for (int verticalScrollLength = 0; verticalScrollLength < totalHeight; verticalScrollLength += viewportHeight) {
				final List<BufferedImage> partialHorizontalImages = new ArrayList<BufferedImage>();
				if (verticalScrollLength + viewportHeight + remainderHeight <= totalHeight) {
					horizontalImages = new BufferedImage(totalWidth, viewportHeight, BufferedImage.TYPE_INT_RGB);
				} else {
					horizontalImages = new BufferedImage(totalWidth, remainderHeight, BufferedImage.TYPE_INT_RGB);
				}
				((JavascriptExecutor) chromedriver).executeScript("window.scrollTo(0," + verticalScrollLength + ");");
				mavunoUtilitiesImpl.delay(KeyConstants.WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL, TimeUnit.MILLISECONDS);
				for (int horizontalScrollLength = 0; horizontalScrollLength < totalWidth; horizontalScrollLength += viewportWidth) {
					if (horizontalScrollLength + viewportWidth + remainderWidth <= totalWidth) {
						((JavascriptExecutor) chromedriver)
						.executeScript("try{document.getElementById('msorShellMenu').className = 'ng-scope ng-isolate-scope appNav';;}catch(e){}");
						final byte[] partImages = ((MavunoWebDriver) chromedriver).getScreenshotAs(OutputType.BYTES);
						final InputStream inputStream = new ByteArrayInputStream(partImages);
						BufferedImage bufferedImage = null;
						try {
							bufferedImage = ImageIO.read(inputStream);
							if (!(verticalScrollLength + viewportHeight + remainderHeight <= totalHeight)) {
								bufferedImage = bufferedImage.getSubimage(0, residueHeight, viewportWidth, remainderHeight);
							}
							partialHorizontalImages.add(bufferedImage);
						} catch (final IOException ioEx) {
							logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
						}
						((JavascriptExecutor) chromedriver).executeScript("window.scrollBy(" + viewportWidth + ",0);");
						mavunoUtilitiesImpl.delay(KeyConstants.WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL, TimeUnit.MILLISECONDS);
					} else {
						((JavascriptExecutor) chromedriver)
						.executeScript("try{document.getElementById('msorShellMenu').className = 'ng-scope ng-isolate-scope appNav';;}catch(e){}");
						final byte[] partImages = ((MavunoWebDriver) chromedriver).getScreenshotAs(OutputType.BYTES);
						final InputStream in = new ByteArrayInputStream(partImages);
						BufferedImage fullImg = null;
						BufferedImage nextpart = null;
						try {
							fullImg = ImageIO.read(in);
						} catch (final IOException ioEx) {
							logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
						}
						try {
							if (!(verticalScrollLength + viewportHeight + remainderHeight <= totalHeight)) {
								fullImg = fullImg.getSubimage(0, residueHeight, viewportWidth, remainderHeight);
								nextpart = fullImg.getSubimage(residueWidth, 0, remainderWidth, remainderHeight);
							} else {
								nextpart = fullImg.getSubimage(residueWidth, 0, remainderWidth, viewportHeight);
							}

							if (partialHorizontalImages != null) {
								partialHorizontalImages.add(nextpart);
							}
						} catch (final Exception exp) {
							logger.error("Exception occured. The error is " + exp.getMessage(), exp);
						}
					}
				}
				if (partialHorizontalImages != null) {
					int width = 0;
					for (final BufferedImage img : partialHorizontalImages) {
						horizontalImages.createGraphics().drawImage(img, width, 0, null);
						width = width + img.getWidth();
					}
					verticalImages.add(horizontalImages);
				}
			}
			((JavascriptExecutor) chromedriver).executeScript("window.scrollTo(0,0)");
		} else {
			logger.error("Screen Shot failed : view port sizes mismatch, switching to secondary screenshot");
			flag = false;
		}
		if (verticalImages != null) {
			int height = 0;
			for (final BufferedImage img : verticalImages) {
				entireImage.createGraphics().drawImage(img, 0, height, null);
				height = height + img.getHeight();
			}
		}
		try {

			final File imageFile = new File(imageFileName);
			final File parentDir = imageFile.getParentFile();
			if (!parentDir.exists()) {
				parentDir.mkdirs();
			}
			if (flag) {
				ImageIO.write(entireImage, "png", new File(imageFileName));
			} else {
				final File screenShotFile = new File(imageFileName);
				if (!screenShotFile.getParentFile().exists()) {
					screenShotFile.getParentFile().mkdirs();
				}
				final byte[] srcFile = ((TakesScreenshot) chromedriver).getScreenshotAs(OutputType.BYTES);
				Files.write(srcFile, new File(imageFileName));
			}

		} catch (final IOException ioEx) {
			logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
		}
	}

	/**
	 * Gets the full screen shot.
	 *
	 * @param chromedriver
	 *            the chromedriver
	 * @param imageFileName
	 *            the image file name
	 * @return the full screen shot
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 * @throws InterruptedException
	 *             the interrupted exception
	 */
	public void getFullScreenShot(final WebDriver chromedriver, final String imageFileName) throws IOException,
		InterruptedException {
		String injectionScript = "";
		String returnString = "";
		final Resource template = applicationContextProvider.getApplicationContext().getResource(
			"classpath:com/capgemini/ip/mavuno/scripts/html2canvas.js");
		final BufferedReader reader = new BufferedReader(new InputStreamReader(template.getInputStream()));
		final StringBuilder out = new StringBuilder();
		String line;
		while ((line = reader.readLine()) != null) {
			out.append(line);
		}
		injectionScript = out.toString();
		reader.close();

		((JavascriptExecutor) chromedriver).executeScript(injectionScript);

		returnString = (String) ((JavascriptExecutor) chromedriver)
			.executeScript("return document.getElementsByTagName('body')[0].getAttribute('data-imgurl');");

		((JavascriptExecutor) chromedriver).executeScript("document.getElementsByTagName('body')[0].removeAttribute('class');");
		if (returnString == null) {
			Thread.sleep(3000);
			((JavascriptExecutor) chromedriver).executeScript(injectionScript);

			returnString = (String) ((JavascriptExecutor) chromedriver)
				.executeScript("return document.getElementsByTagName('body')[0].getAttribute('data-imgurl');");

			((JavascriptExecutor) chromedriver).executeScript("document.getElementsByTagName('body')[0].removeAttribute('class');");
		}
		if (returnString != null && returnString.length() > 0) {
			final String imageDataBytes = returnString.substring(returnString.indexOf(",") + 1);

			final BASE64Decoder decoder = new BASE64Decoder();
			final byte[] imageByte = decoder.decodeBuffer(imageDataBytes);
			final OutputStream stream = new FileOutputStream(imageFileName);
			stream.write(imageByte);
			stream.close();
		}
	}

	/**
	 * Gets the entire screenshot for mobile.
	 *
	 * @param chromedriver
	 *            the chromedriver
	 * @param imageFileName
	 *            the image file name
	 * @throws InterruptedException
	 *             the interrupted exception
	 * @throws IOException
	 *             Signals that an I/O exception has occurred.
	 */
	public void GetEntireScreenshotForMobile(final WebDriver chromedriver, final String imageFileName) throws InterruptedException,
		IOException {
		boolean flag = true;
		final byte[] dummyPartImages = ((MavunoWebDriver) chromedriver).getScreenshotAs(OutputType.BYTES);
		final InputStream dummyInputStream = new ByteArrayInputStream(dummyPartImages);
		BufferedImage dummyBufferedImage = null;
		dummyBufferedImage = ImageIO.read(dummyInputStream);
		final double aspectRatio = (double) dummyBufferedImage.getWidth()
			/ ((Long) ((JavascriptExecutor) chromedriver).executeScript("return document.body.scrollWidth")).intValue();

		final int totalWidth = (int) Math.floor(((Long) ((JavascriptExecutor) chromedriver)
			.executeScript("return document.body.scrollWidth")).intValue() * aspectRatio);
		final int totalHeight = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return document.body.scrollHeight"))
			.intValue();
		final int viewportWidth = (int) Math.floor(((Long) ((JavascriptExecutor) chromedriver)
			.executeScript("return document.body.clientWidth")).intValue() * aspectRatio);
		final int viewportHeight = ((Long) ((JavascriptExecutor) chromedriver).executeScript("return window.innerHeight"))
			.intValue();

		final int remainderHeight = totalHeight % viewportHeight;
		final int remainderWidth = totalWidth % viewportWidth;
		final int residueHeight = -(remainderHeight - viewportHeight);
		final int residueWidth = -(remainderWidth - viewportWidth);
		final int actualResidueHeight = (int) Math.floor(residueHeight * aspectRatio);

		final List<BufferedImage> verticalImages = new ArrayList<BufferedImage>();
		final BufferedImage entireImage = new BufferedImage(totalWidth, (int) Math.floor(totalHeight * aspectRatio),
			BufferedImage.TYPE_INT_RGB);
		BufferedImage horizontalImages = null;
		if (totalHeight >= viewportHeight || totalWidth >= viewportWidth) {
			for (int verticalScrollLength = 0; verticalScrollLength < totalHeight; verticalScrollLength += viewportHeight) {
				final List<BufferedImage> partialHorizontalImages = new ArrayList<BufferedImage>();
				if (verticalScrollLength + viewportHeight + remainderHeight <= totalHeight) {
					horizontalImages = new BufferedImage(totalWidth, (int) Math.floor(viewportHeight * aspectRatio),
						BufferedImage.TYPE_INT_RGB);
				} else {
					horizontalImages = new BufferedImage(totalWidth, (int) Math.floor(remainderHeight * aspectRatio),
						BufferedImage.TYPE_INT_RGB);
				}
				((JavascriptExecutor) chromedriver).executeScript("window.scrollTo(0," + verticalScrollLength + ");");
				mavunoUtilitiesImpl.delay(KeyConstants.WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL, TimeUnit.MILLISECONDS);
				for (int horizontalScrollLength = 0; horizontalScrollLength < totalWidth; horizontalScrollLength += viewportWidth) {
					if (horizontalScrollLength + viewportWidth + remainderWidth <= totalWidth) {
						final byte[] partImages = ((MavunoWebDriver) chromedriver).getScreenshotAs(OutputType.BYTES);
						final InputStream inputStream = new ByteArrayInputStream(partImages);
						BufferedImage bufferedImage = null;
						try {
							bufferedImage = ImageIO.read(inputStream);
							if (!(verticalScrollLength + viewportHeight + remainderHeight <= totalHeight)) {
								bufferedImage = bufferedImage.getSubimage(0, actualResidueHeight, viewportWidth,
									bufferedImage.getHeight() - actualResidueHeight);
							}
							partialHorizontalImages.add(bufferedImage);
						} catch (final IOException ioEx) {
							logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
						}
						((JavascriptExecutor) chromedriver).executeScript("window.scrollBy(" + viewportWidth + ",0);");
						mavunoUtilitiesImpl.delay(KeyConstants.WAITTIME_AFTER_PERFORMING_JAVASCRIPT_SCROLL, TimeUnit.MILLISECONDS);
					} else {
						final byte[] partImages = ((MavunoWebDriver) chromedriver).getScreenshotAs(OutputType.BYTES);
						final InputStream in = new ByteArrayInputStream(partImages);
						BufferedImage fullImg = null;
						BufferedImage nextpart = null;
						try {
							fullImg = ImageIO.read(in);
						} catch (final IOException ioEx) {
							logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
						}
						try {
							if (!(verticalScrollLength + viewportHeight + remainderHeight <= totalHeight)) {
								fullImg = fullImg.getSubimage(0, actualResidueHeight, viewportWidth, remainderHeight);
								nextpart = fullImg.getSubimage(residueWidth, 0, remainderWidth, remainderHeight);
							} else {
								nextpart = fullImg.getSubimage(residueWidth, 0, remainderWidth, viewportHeight);
							}

							if (partialHorizontalImages != null) {
								partialHorizontalImages.add(nextpart);
							}

						} catch (final Exception exp) {
							logger.error("Exception occured. The error is " + exp.getMessage(), exp);
						}
					}
				}

				if (partialHorizontalImages != null) {
					int width = 0;
					for (final BufferedImage img : partialHorizontalImages) {
						horizontalImages.createGraphics().drawImage(img, width, 0, null);
						width = width + img.getWidth();
					}
					verticalImages.add(horizontalImages);
				}
			}
			((JavascriptExecutor) chromedriver).executeScript("window.scrollTo(0,0)");
		} else {
			logger.error("Screen Shot failed : view port sizes mismatch, switching to secondary screenshot");
			flag = false;
		}
		if (verticalImages != null) {
			int height = 0;
			for (final BufferedImage img : verticalImages) {
				entireImage.createGraphics().drawImage(img, 0, height, null);
				height = height + img.getHeight();
			}
		}
		try {

			final File imageFile = new File(imageFileName);
			final File parentDir = imageFile.getParentFile();
			if (!parentDir.exists()) {
				parentDir.mkdirs();
			}
			if (flag) {
				ImageIO.write(entireImage, "png", new File(imageFileName));
			} else {
				final File screenShotFile = new File(imageFileName);
				if (!screenShotFile.getParentFile().exists()) {
					screenShotFile.getParentFile().mkdirs();
				}
				final byte[] srcFile = ((TakesScreenshot) chromedriver).getScreenshotAs(OutputType.BYTES);
				Files.write(srcFile, new File(imageFileName));
			}

		} catch (final IOException ioEx) {
			logger.error("IO Exception occured. The error is " + ioEx.getMessage(), ioEx);
		}
	}
}
