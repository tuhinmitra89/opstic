package com.capgemini.ip.mavuno.event.processor;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;
/**
 * The Interface AlertProcessor.
 */
public interface AlertProcessor {
	
	/**
	 * Process.
	 *
	 * @param eventContext the event context
	 * @throws MavunoException the mavuno exception
	 */
	void process(EventContext eventContext) throws MavunoException;
}
