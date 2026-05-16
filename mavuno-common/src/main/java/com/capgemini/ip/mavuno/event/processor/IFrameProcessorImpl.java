package com.capgemini.ip.mavuno.event.processor;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.springframework.beans.factory.annotation.Autowired;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.constants.KeyConstants;
import com.capgemini.ip.mavuno.service.enums.ElementAttributeEnum;
import com.capgemini.ip.mavuno.utilities.MavunoUtilities;
import com.capgemini.ip.mavuno.utilities.MavunoUtilitiesImpl;

/**
 * @author marathod
 *
 */
public class IFrameProcessorImpl implements IFrameProcessor {

    /**
     *
     */
    @Autowired
    MavunoUtilities mavunoUtilities;

    @Override
    public void switchToIFrame(final EventContext eventContext) throws MavunoException {
        String searchValue = eventContext.getSearchValue();

        if (searchValue.startsWith("IFRAME")
            && (eventContext.getElementAttributeEnum().equals(ElementAttributeEnum.xpath) || eventContext.getElementAttributeEnum()
                .equals(ElementAttributeEnum.path))) {
            eventContext.setFrameFlag(true);
            final String[] formattedXpath = this.mavunoUtilities.buildXpathForIFrame(searchValue);
            final String iframePath = formattedXpath[0];
            final String elementPath = formattedXpath[1];
            switchMultipleIframe(iframePath, eventContext);
            searchValue = elementPath;
            eventContext.setSearchValue(searchValue);
        }
    }

    @Override
    public String[] switchToIFrame(final String xpath, final WebDriver driver, final MavunoUtilitiesImpl mavunoUtilitiesImpl)
        throws MavunoException {
        final String[] formattedXpath = mavunoUtilitiesImpl.buildXpathForIFrame(xpath);
        return formattedXpath;
    }

    @Override
    public void switchToDefaultContent(final EventContext eventContext) throws MavunoException {
        if (eventContext.isFrameFlag()) {
            eventContext.getWebDriver().switchTo().defaultContent();
        }
    }

    /*
     * (non-Javadoc)
     *
     * @see com.capgemini.ip.mavuno.event.processor.IFrameProcessor#
     * switchToDefaultContent(java.lang.String, org.openqa.selenium.WebDriver)
     */
    @Override
    public void switchToDefaultContent(final WebDriver driver) throws MavunoException {
        driver.switchTo().defaultContent();
    }

    /**
     * @param mavunoUtilities
     *            the mavunoUtilities to set
     */
    public void setMavunoUtilities(final MavunoUtilities mavunoUtilities) {
        this.mavunoUtilities = mavunoUtilities;
    }

    private void switchMultipleIframe(final String searchValue, final EventContext eventContext) throws MavunoException {
        final RemoteWebDriver driver = eventContext.getWebDriver();
        final String[] iframePaths = searchValue.split(KeyConstants.MAVUNO_XPATH_DIVIDER);
        final List<String> iframeXpaths = new ArrayList<String>();
        if (iframePaths != null && iframePaths.length > 1) {
            final String[] absIframePaths = iframePaths[0].split("~");
            final String[] relIframePaths = iframePaths[1].split("~");
            for (int i = 0; i < absIframePaths.length; i++) {
                iframeXpaths.add(absIframePaths[i] + KeyConstants.MAVUNO_XPATH_DIVIDER + relIframePaths[i]);
            }
        } else {
            final String[] absIframePaths = iframePaths[0].split("~");
            for (int i = 0; i < absIframePaths.length; i++) {
                iframeXpaths.add(absIframePaths[i]);
            }
        }

        for (final String iframeXpath : iframeXpaths) {
            final WebElement element = this.mavunoUtilities.findElementByXpath(iframeXpath, driver, eventContext);
            driver.switchTo().frame(element);
        }
    }
}
