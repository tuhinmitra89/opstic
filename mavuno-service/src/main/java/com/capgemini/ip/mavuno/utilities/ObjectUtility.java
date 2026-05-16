package com.capgemini.ip.mavuno.utilities;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import org.apache.log4j.Logger;

public class ObjectUtility {

    static Logger logger = Logger.getLogger(ObjectUtility.class);

    // converting SimpleExample object to byte[].
    public static byte[] getByteArrayObject(final Object object) {

        byte[] byteArrayObject = null;
        try {

            final ByteArrayOutputStream bos = new ByteArrayOutputStream();
            final ObjectOutputStream oos = new ObjectOutputStream(bos);
            oos.writeObject(object);

            oos.close();
            bos.close();
            byteArrayObject = bos.toByteArray();
        } catch (final Exception e) {
            ObjectUtility.logger.error(e.getMessage(), e);
            return byteArrayObject;
        }
        return byteArrayObject;
    }

    // converting byte[] to SimpleExample
    public static Object getJavaObject(final byte[] convertObject) {
        Object object = null;

        ByteArrayInputStream bais;
        ObjectInputStream ins;
        try {

            bais = new ByteArrayInputStream(convertObject);

            ins = new ObjectInputStream(bais);
            object = ins.readObject();

            ins.close();

        } catch (final Exception e) {
            ObjectUtility.logger.error(e.getMessage(), e);
        }
        return object;
    }

}