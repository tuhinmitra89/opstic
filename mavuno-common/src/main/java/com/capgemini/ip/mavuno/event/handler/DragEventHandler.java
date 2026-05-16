package com.capgemini.ip.mavuno.event.handler;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebElement;

import com.capgemini.ip.mavuno.exception.MavunoException;
import com.capgemini.ip.mavuno.service.bean.node.Result;
import com.capgemini.ip.mavuno.service.enums.EventEnum;

public class DragEventHandler implements EventHandler {

	/** The logger. */
	private static final Logger logger = Logger.getLogger(DragEventHandler.class);

	/** The common err message. */
	private final String commonErrMessage = "Unable to drag element";

	/*
	 * (non-Javadoc)
	 * 
	 * @see
	 * com.capgemini.ip.mavuno.event.handler.EventHandler#handleEvent(com.capgemini
	 * .ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public void handleEvent(final EventContext eventContext) throws MavunoException {
		try {
			eventContext.setTakeScreenShot(eventContext.isScreenshotRequired());
			boolean flag = false;
			final WebElement sourceElement = eventContext.getWebElement();
			if (sourceElement != null) {
				eventContext.getEleClipboard().put("drag", sourceElement);
				flag = true;
			}
			if (flag) {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Pass", "Element dragged successfully"));
			} else {
				eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
				logger.error(commonErrMessage);
			}
		} catch (final Exception e) {
			logger.error(commonErrMessage);
			eventContext.getResultMap().put(eventContext.getStep(), new Result("Fail", commonErrMessage));
			throw new MavunoException(e);
		}
	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see com.capgemini.ip.mavuno.event.handler.EventHandler#isExecutableEvent
	 * (com.capgemini.ip.mavuno.event.handler.EventContext)
	 */
	@Override
	public boolean isExecutableEvent(final EventContext eventContext) throws MavunoException {
		if (eventContext.getEventEnum().equals(EventEnum.drag)) {
			return true;
		}
		return false;
	}
}
