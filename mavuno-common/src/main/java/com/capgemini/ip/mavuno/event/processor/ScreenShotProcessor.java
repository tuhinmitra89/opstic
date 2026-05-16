package com.capgemini.ip.mavuno.event.processor;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;

/**
 * @author marathod
 *
 */
public interface ScreenShotProcessor {

	/**
	 * @param eventContext
	 * @throws MavunoException
	 */
	void captureScreenShot(final EventContext eventContext) throws MavunoException;
}
