package com.capgemini.ip.mavuno.alm.utils;

import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 * A utility class for converting between jaxb annotated objects and xml.
 *
 * @author marathod
 */
public class EntityMarshallingUtils {

    /**
     * Instantiates a new entity marshalling utils.
     */
    private EntityMarshallingUtils() {}

    /**
     * Marshal.
     *
     * @param <T>
     *            the type we want to convert our xml into
     * @param c
     *            the class of the parameterized type
     * @param xml
     *            the instance xml description
     * @return a deserialization of the xml into an object of type T of class
     *         Class<T>
     * @throws JAXBException
     *             the JAXB exception
     */
    @SuppressWarnings("unchecked")
    public static <T> T marshal(final Class<T> c, final String xml) throws JAXBException {
        T res;

        if (c == xml.getClass()) {
            res = (T) xml;
        } else {
            final JAXBContext ctx = JAXBContext.newInstance(c);
            final Unmarshaller marshaller = ctx.createUnmarshaller();
            res = (T) marshaller.unmarshal(new StringReader(xml));
        }

        return res;
    }

    /**
     * Unmarshal.
     *
     * @param <T>
     *            the type to serialize
     * @param c
     *            the class of the type to serialize
     * @param o
     *            the instance containing the data to serialize
     * @return a string representation of the data.
     * @throws Exception
     *             the exception
     */
    public static <T> String unmarshal(final Class<T> c, final Object o) throws Exception {

        final JAXBContext ctx = JAXBContext.newInstance(c);
        final Marshaller marshaller = ctx.createMarshaller();
        final StringWriter entityXml = new StringWriter();
        marshaller.marshal(o, entityXml);

        final String entityString = entityXml.toString();

        return entityString;
    }

}
