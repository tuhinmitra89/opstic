package com.capgemini.ip.mavuno.utilities;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.capgemini.ip.mavuno.exception.MavunoException;


/**
 * @author marathod
 *
 */
@Component
@Service("mavunoBeanProvider")
public class MavunoBeanProvider implements BeanProvider {

    /**
     * The logger variable.
     */
    private static final Logger logger = Logger.getLogger(MavunoBeanProvider.class);

    /**
     * The applicationContextProvider variable.
     */
    @Autowired
    private ApplicationContextProvider applicationContextProvider;


    /*
     * (non-Javadoc)
     * 
     * @see
     * com.capgemini.ip.mavuno.utilities.BeanProvider#getBean(java.lang.Class)
     */
    @Override
    public <T> T getBean(final Class<T> _class) throws MavunoException {

        final String className = _class.getName();
        try {
            logger.info("#### MavunoBeanProvider.getBean(" + className + ")");
            final T _obj = (T) applicationContextProvider.getApplicationContext().getBean(_class);
            logger.info("#### " + className + ".hashCode() : " + _obj.hashCode());
            return _obj;
        } catch (final Exception e) {
            logger.error("An exception occured while getting prototype bean of class " + className + ". " + e.getMessage());
            return null;
        }
    }
}
