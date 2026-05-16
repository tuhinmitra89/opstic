package com.capgemini.ip.mavuno.alm.utils;

import java.text.ParseException;
import java.util.Comparator;
import java.util.Date;

import org.apache.commons.lang3.time.DateUtils;

import com.capgemini.ip.mavuno.alm.utils.Entities.Entity;
import com.capgemini.ip.mavuno.alm.utils.Entities.Entity.Fields.Field;

/**
 * The Class LatestEntityComparator.
 *
 * @author marathod
 */
public class LatestEntityComparator implements Comparator<Entities.Entity> {

    /*
     * (non-Javadoc)
     * 
     * @see java.util.Comparator#compare(java.lang.Object, java.lang.Object)
     */
    @Override
    public int compare(final Entity entityOne, final Entity entityTwo) {
        String lastModifiedOne = "";
        for (final Field field : entityOne.getFields().getField()) {
            if (field.getName().equalsIgnoreCase("last-modified")) {
                lastModifiedOne = field.getValue().get(0);
                break;
            }
        }

        String lastModifiedTwo = "";
        for (final Field field : entityTwo.getFields().getField()) {
            if (field.getName().equalsIgnoreCase("last-modified")) {
                lastModifiedTwo = field.getValue().get(0);
                break;
            }
        }

        try {
            final Date dateOne = DateUtils.parseDate(lastModifiedOne, "yyyy-MM-dd HH:mm:ss");
            final Date dateTwo = DateUtils.parseDate(lastModifiedTwo, "yyyy-MM-dd HH:mm:ss");
            if (dateOne.after(dateTwo)) {
                return -1;
            } else if (dateOne.before(dateTwo)) {
                return 1;
            } else {
                return 0;
            }
        } catch (final ParseException e) {
            return 0;
        }


    }


}
