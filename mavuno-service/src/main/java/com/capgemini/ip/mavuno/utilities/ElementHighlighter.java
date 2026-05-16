package com.capgemini.ip.mavuno.utilities;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;

import javax.imageio.ImageIO;

import org.apache.log4j.Logger;
import org.json.JSONException;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.capgemini.ip.mavuno.service.bean.node.Element;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;

public class ElementHighlighter {

	private static Logger logger = Logger.getLogger(ElementHighlighter.class);

	static String SCRIPT_GET_ELEMENT_BORDER;
	static String SCRIPT_UNHIGHLIGHT_ELEMENT;

	// static private WebElement lastElem = null;
	// static private String lastBorder = null;

	public JSONObject markXpath(final Element ele, final String imagePath, final List<String> issueList) {
		final JSONObject elejs = new JSONObject();
		if (ele != null) {
			drawrect(ele, imagePath, issueList);
		}
		return elejs;
	}

	public JSONObject markXpathSeperately(final Element ele, final String imagePath, final List<String> issueList) {
		final JSONObject elejs = new JSONObject();
		if (ele != null) {
			drawSeperateRect(ele, imagePath, issueList);
		}
		return elejs;
	}

	public static JSONObject highlightElement(final WebElement elem, final WebDriver driver) {

		ElementHighlighter.SCRIPT_GET_ELEMENT_BORDER = "var elem = arguments[0];" + "if (elem.currentStyle) {"
			+ "var style = elem.currentStyle;" + "var border = style['borderTopWidth']" + "+ ' ' + style['borderTopStyle']"
			+ "+ ' ' + style['borderTopColor']" + "+ ';' + style['borderRightWidth']" + "+ ' ' + style['borderRightStyle']"
			+ "+ ' ' + style['borderRightColor']" + "+ ';' + style['borderBottomWidth']" + "+ ' ' + style['borderBottomStyle']"
			+ "+ ' ' + style['borderBottomColor']" + "+ ';' + style['borderLeftWidth']" + "+ ' ' + style['borderLeftStyle']"
			+ "+ ' ' + style['borderLeftColor'];" + "} else if (window.getComputedStyle) {"
			+ "var style = document.defaultView.getComputedStyle(elem);"
			+ "var border = style.getPropertyValue('border-top-width')" + "+ ' ' + style.getPropertyValue('border-top-style')"
			+ "+ ' ' + style.getPropertyValue('border-top-color')" + "+ ';' + style.getPropertyValue('border-right-width')"
			+ "+ ' ' + style.getPropertyValue('border-right-style')" + "+ ' ' + style.getPropertyValue('border-right-color')"
			+ "+ ';' + style.getPropertyValue('border-bottom-width')" + "+ ' ' + style.getPropertyValue('border-bottom-style')"
			+ "+ ' ' + style.getPropertyValue('border-bottom-color')" + "+ ';' + style.getPropertyValue('border-left-width')"
			+ "+ ' ' + style.getPropertyValue('border-left-style')" + "+ ' ' + style.getPropertyValue('border-left-color');" + "}"
			+ "elem.style.border = '2px solid red';" + "return border;";

		final String border = (String) ((JavascriptExecutor) driver).executeScript(ElementHighlighter.SCRIPT_GET_ELEMENT_BORDER,
			elem);
		final JSONObject elejs = new JSONObject();
		try {
			elejs.put("element", elem);
			elejs.put("border", border);
		} catch (final JSONException e) {
			// TODO Auto-generated catch block
			// e.printStackTrace();
			ElementHighlighter.logger.error(e);
		}
		return elejs;
	}

	public static void unhighlightLast(final WebDriver driver, final WebElement ele, final String border) {
		ElementHighlighter.SCRIPT_UNHIGHLIGHT_ELEMENT = "var elem = arguments[0];" + "var borders = arguments[1].split(';');"
			+ "elem.style.borderTop = borders[0];" + "elem.style.borderRight = borders[1];"
			+ "elem.style.borderBottom = borders[2];" + "elem.style.borderLeft = borders[3];";
		// if (lastElem != null) {
		try {
			// if there already is a highlighted element, unhighlight it
			((JavascriptExecutor) driver).executeScript(ElementHighlighter.SCRIPT_UNHIGHLIGHT_ELEMENT, ele, border);
		} catch (final StaleElementReferenceException ignored) {
			// the page got reloaded, the element isn't there
			ElementHighlighter.logger.error(ignored);
		} finally {
			// element either restored or wasn't valid, nullify in both
			// cases
			// lastElem = null;
			// }
		}
	}

	public synchronized void drawrect(final Element elem, final String imagePath, final List<String> issueList) {


		final File img = new File(imagePath);
		BufferedImage in = null;
		try {
			in = ImageIO.read(img);
		} catch (final IOException e) {
			// TODO Auto-generated catch block
			ElementHighlighter.logger.error(e.getMessage(), e);
		}

		final Graphics2D g2d = in.createGraphics();

		if (issueList != null && issueList.size() > 0) {
			for (final String issue : issueList) {
				if (issue.equals(KeyConstants.PARENT_EDGE_MISMATCH)) {
					g2d.setStroke(new BasicStroke(1));
					g2d.setColor(Color.red);

				} else if (issue.equals(KeyConstants.PARENT_EDGE_MISSING)) {
					g2d.setStroke(new BasicStroke(2));
					g2d.setColor(Color.blue);

				} else if (issue.equals(KeyConstants.PARENT_EDGE_ADDED)) {
					g2d.setStroke(new BasicStroke(3));
					g2d.setColor(Color.green);

				} else if (issue.equals(KeyConstants.SIBLINGS_LAYOUT_MISMATCH)) {
					g2d.setStroke(new BasicStroke(4));
					g2d.setColor(Color.yellow);

				} else if (issue.equals(KeyConstants.TEXT_MISMATCH)) {
					g2d.setStroke(new BasicStroke(5));
					g2d.setColor(Color.orange);

				} else if (issue.equals(KeyConstants.TEXT_SIZEMISMATCH)) {
					g2d.setStroke(new BasicStroke(6));
					g2d.setColor(Color.pink);

				} else if (issue.equals(KeyConstants.DIMENSIONS_MISMATCH)) {
					g2d.setStroke(new BasicStroke(7));
					g2d.setColor(Color.cyan);

				}

			}
		}

		g2d.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem.getDimension().getH()));
		g2d.dispose();

		final File outputfile = new File(imagePath);
		try {
			ImageIO.write(in, "png", outputfile);
		} catch (final IOException e) {
			ElementHighlighter.logger.error(e.getMessage(), e);
		}
	}

	public synchronized void drawSeperateRect(final Element elem, final String imagePath, final List<String> issueList) {

		final String imagePathNew = imagePath.split(".png")[0];

		final int lastIndexOfBackSlash = imagePathNew.lastIndexOf("\\");
		final String imageName = imagePathNew.substring(lastIndexOfBackSlash + 1, imagePathNew.length());
		String folderPath = imagePathNew.substring(0, lastIndexOfBackSlash);
		folderPath = folderPath + File.separator + "DomImages";

		final File file = new File(folderPath);
		if (!file.exists()) {
			file.mkdir();
		}

		final String outputImagePath = folderPath + File.separator + imageName;

		try {

			if (issueList != null && issueList.size() > 0) {
				for (final String issue : issueList) {
					if (issue.equals(KeyConstants.PARENT_EDGE_MISMATCH)) {

						final String finalImagePath = outputImagePath + "_PAR_EDG_MAT" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D parentMismatchG2D = in.createGraphics();
						parentMismatchG2D.setStroke(new BasicStroke(4));
						parentMismatchG2D.setColor(Color.red);
						parentMismatchG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem
							.getDimension().getH()));
						parentMismatchG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);

					} else if (issue.equals(KeyConstants.PARENT_EDGE_MISSING)) {

						final String finalImagePath = outputImagePath + "_PAR_EDG_MIS" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D parentMissingG2D = in.createGraphics();
						parentMissingG2D.setStroke(new BasicStroke(4));
						parentMissingG2D.setColor(Color.blue);
						parentMissingG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem
							.getDimension().getH()));
						parentMissingG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);


					} else if (issue.equals(KeyConstants.PARENT_EDGE_ADDED)) {

						final String finalImagePath = outputImagePath + "_PAR_EDG_ADD" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D parentEdgeAddG2D = in.createGraphics();
						parentEdgeAddG2D.setStroke(new BasicStroke(4));
						parentEdgeAddG2D.setColor(Color.green);
						parentEdgeAddG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem
							.getDimension().getH()));
						parentEdgeAddG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);

					} else if (issue.equals(KeyConstants.SIBLINGS_LAYOUT_MISMATCH)) {

						final String finalImagePath = outputImagePath + "_SIB_MISS" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D siblingG2D = in.createGraphics();
						siblingG2D.setStroke(new BasicStroke(4));
						siblingG2D.setColor(Color.yellow);
						siblingG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem.getDimension()
							.getH()));
						siblingG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);

					} else if (issue.equals(KeyConstants.TEXT_MISMATCH)) {

						final String finalImagePath = outputImagePath + "_TEXT_MIS" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D textG2D = in.createGraphics();
						textG2D.setStroke(new BasicStroke(4));
						textG2D.setColor(Color.orange);
						textG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem.getDimension()
							.getH()));
						textG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);


					} else if (issue.equals(KeyConstants.TEXT_SIZEMISMATCH)) {
						final String finalImagePath = outputImagePath + "_TEXT_SIZ" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D textSizeG2D = in.createGraphics();
						textSizeG2D.setStroke(new BasicStroke(4));
						textSizeG2D.setColor(Color.pink);
						textSizeG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem.getDimension()
							.getH()));
						textSizeG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);

					} else if (issue.equals(KeyConstants.DIMENSIONS_MISMATCH)) {
						final String finalImagePath = outputImagePath + "_DIM_MIS" + ".jpg";
						final File outputfile = new File(finalImagePath);
						if (!outputfile.exists()) {
							final BufferedImage bufferedImage = ImageIO.read(new File(imagePath));
							final BufferedImage newBufferedImage = new BufferedImage(bufferedImage.getWidth(),
								bufferedImage.getHeight(), BufferedImage.TYPE_INT_RGB);
							newBufferedImage.createGraphics().drawImage(bufferedImage, 0, 0, Color.WHITE, null);
							ImageIO.write(newBufferedImage, "jpg", outputfile);
						}

						final File inputImage = new File(finalImagePath);
						final BufferedImage in = ImageIO.read(inputImage);

						final Graphics2D dimensionG2D = in.createGraphics();
						dimensionG2D.setStroke(new BasicStroke(4));
						dimensionG2D.setColor(Color.cyan);
						dimensionG2D.draw(new Rectangle(elem.getX1(), elem.getY1(), elem.getDimension().getW(), elem.getDimension()
							.getH()));
						dimensionG2D.dispose();

						final BufferedImage resultNewBufferedImage = new BufferedImage(in.getWidth(), in.getHeight(),
							BufferedImage.TYPE_INT_RGB);
						resultNewBufferedImage.createGraphics().drawImage(in, 0, 0, Color.WHITE, null);
						ImageIO.write(resultNewBufferedImage, "jpg", outputfile);
					}
				}
			}
		} catch (final IOException e) {
			ElementHighlighter.logger.error(e.getMessage(), e);
		}
	}
}
