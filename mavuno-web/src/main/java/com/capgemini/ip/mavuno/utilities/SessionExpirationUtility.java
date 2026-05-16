package com.capgemini.ip.mavuno.utilities;

import java.util.concurrent.ConcurrentHashMap;

/**
 * The Class SessionExpirationUtility.
 */
public class SessionExpirationUtility {

    /** The session expiration utility. */
    static SessionExpirationUtility sessionExpirationUtility = null;

    /** The expiration map. */
    private ConcurrentHashMap<String, String> expirationMap = null;
    
    private SessionExpirationUtility(){
        expirationMap = new  ConcurrentHashMap<String, String>();
    }
    
    public static SessionExpirationUtility getInstance(){
        if (sessionExpirationUtility == null){
            sessionExpirationUtility = new SessionExpirationUtility();
        }
        return sessionExpirationUtility;
    }
    
    public synchronized String add(String userName, String sessionId){
        return expirationMap.put(userName, sessionId);
    }
    
    public synchronized boolean isNeedToExpire(String userName, String sessionId){
        String oldSessionId = expirationMap.get(userName);
        if(oldSessionId == null || oldSessionId.isEmpty()){
            return false;
        } else {
            return sessionId.equals(oldSessionId);
        }
    }
    
    public synchronized String remove(String userName){
        return expirationMap.remove(userName);
    }
}
