package com.capgemini.ip.mavuno.event.handler;

import com.capgemini.ip.mavuno.exception.MavunoException;

/**
 * @author marathod
 * 
 */
public interface EventHandler {

    /**
     * @param eventContext
     * @throws Exception
     */
    void handleEvent(EventContext eventContext) throws MavunoException;

    /**
     * @param eventContext
     * @return
     * @throws Exception
     */
    boolean isExecutableEvent(EventContext eventContext) throws MavunoException;

}
