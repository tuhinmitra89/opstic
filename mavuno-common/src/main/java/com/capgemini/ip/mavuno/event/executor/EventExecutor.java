/**
 *
 */
package com.capgemini.ip.mavuno.event.executor;

import com.capgemini.ip.mavuno.event.handler.EventContext;
import com.capgemini.ip.mavuno.exception.MavunoException;


/**
 * The Interface EventExecutor.
 *
 * @author sohamukh
 */
public interface EventExecutor {

	/**
	 * Execute before event.
	 *
	 * @param eventContext
	 *            the event context
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	void executeBeforeEvent(EventContext eventContext) throws MavunoException;

	/**
	 * Execute.
	 *
	 * @param eventContext
	 *            the event context
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	void execute(EventContext eventContext) throws MavunoException;

	/**
	 * Execute after event.
	 *
	 * @param eventContext
	 *            the event context
	 * @throws MavunoException
	 *             the mavuno exception
	 */
	void executeAfterEvent(EventContext eventContext) throws MavunoException;
}
