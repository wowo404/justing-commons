package org.justing.commons.util;

import org.justing.commons.exception.CommonException;

import javax.xml.bind.*;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import java.io.StringReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class XmlUtil {

    private static final Charset DEFAULT_CHARSET = StandardCharsets.UTF_8;

    /**
     * 获取JAXBContext实例。
     */
    private static final JAXBContext getJAXBContext(Class<?> clazz) throws JAXBException {
        return JAXBContext.newInstance(clazz);
    }

    /**
     * xml字符串转换成好java对象
     */
    public static <T> T XmlToObject(String xmlStr, Class<T> clazz) {
        try {
            Unmarshaller unm = getJAXBContext(clazz).createUnmarshaller();
            StreamSource xml = new StreamSource(new StringReader(xmlStr));
            JAXBElement<T> element = unm.unmarshal(xml, clazz);
            return element.getValue();
        } catch (Exception e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * java对象转成xml字符串
     */
    public static String ObjectToXml(Object source) {
        try {
            return ObjectToXml(source, null);
        } catch (Exception e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * java对象转成xml字符串
     */
    public static String ObjectToXml(Object source, Charset charset) {
        try {
            charset = null == charset ? DEFAULT_CHARSET : charset;
            Marshaller mar = getJAXBContext(source.getClass()).createMarshaller();
            //设置XML的格式
            mar.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);
            mar.setProperty(Marshaller.JAXB_ENCODING, charset.name());
            StringWriter sw = new StringWriter();
            StreamResult sr = new StreamResult(sw);
            mar.marshal(source, sr);
            return sw.toString();
        } catch (JAXBException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

}
