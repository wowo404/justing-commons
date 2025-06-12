package org.justing.commons.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.type.ArrayType;
import com.fasterxml.jackson.databind.type.CollectionType;
import com.fasterxml.jackson.databind.type.MapType;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class JacksonUtil {

    @Getter
    private static ObjectMapper objectMapper = new ObjectMapper();

    static {
        //取消默认转换timestamps形式
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        //忽略空Bean转json的错误
        objectMapper.disable(SerializationFeature.FAIL_ON_EMPTY_BEANS);
        //所有的日期格式都统一为以下的样式，即yyyy-MM-dd HH:mm:ss
        objectMapper.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
        //忽略在json字符串中存在，但是在java对象中不存在对应属性的情况。防止错误
        objectMapper.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        //接受单引号
        objectMapper.enable(JsonParser.Feature.ALLOW_SINGLE_QUOTES);
        //空字符串可以转为null object
        objectMapper.enable(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT);
        //单值可以转集合或者数组
        objectMapper.enable(DeserializationFeature.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        //空array可以转为一个null object
        objectMapper.enable(DeserializationFeature.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT);
    }

    /**
     * 此方法主要用在通过spring获取到ObjectMapper实例，然后替换当前的ObjectMapper实例
     */
    public static void setObjectMapper(ObjectMapper objectMapper) {
        JacksonUtil.objectMapper = objectMapper;
    }

    public static <T> String objectToString(T obj) {
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.OBJECT_TO_JSON_ERROR, e);
        }
    }

    public static <T> byte[] objectToBytes(T obj) {
        try {
            return objectMapper.writeValueAsBytes(obj);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.OBJECT_TO_JSON_BYTES_ERROR, e);
        }
    }

    public static <T> T bytesToObject(byte[] bytes, Class<T> clazz) {
        try {
            return objectMapper.readValue(bytes, clazz);
        } catch (IOException e) {
            throw new CommonException(CommonCodeEnum.JSON_BYTES_TO_OBJECT_ERROR, e);
        }
    }

    public static <T> T inputStreamToObject(InputStream is, Class<T> clazz) {
        try {
            return objectMapper.readValue(is, clazz);
        } catch (IOException e) {
            throw new CommonException(CommonCodeEnum.JSON_INPUT_STREAM_TO_OBJECT_ERROR);
        }
    }

    public static <T> void objectToOutputStream(T obj, OutputStream os) {
        try {
            objectMapper.writeValue(os, obj);
        } catch (IOException e) {
            throw new CommonException(CommonCodeEnum.OBJECT_TO_JSON_OUTPUT_STREAM_ERROR);
        }
    }

    public static <T> T stringToObject(String json, Class<T> clazz) {
        try {
            return objectMapper.readValue(json, clazz);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_OBJECT_ERROR, e);
        }
    }

    public static <T> T stringToObject(String json, TypeReference<T> typeReference) {
        try {
            return objectMapper.readValue(json, typeReference);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_OBJECT_ERROR, e);
        }
    }

    public static <T> T[] stringToArray(String json, Class<T> clazz) {
        ArrayType arrayType = objectMapper.getTypeFactory().constructArrayType(clazz);
        try {
            return objectMapper.readValue(json, arrayType);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_ARRAY_ERROR, e);
        }
    }

    public static <T> List<T> stringToList(String json, Class<T> clazz) {
        CollectionType collectionType = objectMapper.getTypeFactory().constructCollectionType(ArrayList.class, clazz);
        try {
            return objectMapper.readValue(json, collectionType);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_LIST_ERROR, e);
        }
    }

    public static <T> List<List<T>> stringToListInList(String text, Class<T> clazz) {
        try {
            JavaType innerType = objectMapper.getTypeFactory().constructParametricType(List.class, clazz);
            return objectMapper.readValue(text, objectMapper.getTypeFactory().constructCollectionType(List.class, innerType));
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_LIST_ERROR, e);
        }
    }

    public static <T, C> List<Map<T, C>> stringToMapInList(String text, Class<T> clazz1, Class<C> clazz2) {
        try {
            JavaType innerType = objectMapper.getTypeFactory().constructParametricType(Map.class, clazz1, clazz2);
            return objectMapper.readValue(text, objectMapper.getTypeFactory().constructCollectionType(List.class, innerType));
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_LIST_ERROR, e);
        }
    }

    public static <K, V> Map<K, V> stringToMap(String json, Class<K> keyClass, Class<V> valueClass) {
        MapType mapType = objectMapper.getTypeFactory().constructMapType(HashMap.class, keyClass, valueClass);
        try {
            return objectMapper.readValue(json, mapType);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_MAP_ERROR, e);
        }
    }

    public static JsonNode stringToJsonNode(String json) {
        try {
            return objectMapper.readTree(json);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_TO_JSON_NODE_ERROR, e);
        }
    }

    public static <T> T jsonNodeToObject(JsonNode jsonNode, Class<T> clazz) {
        try {
            return objectMapper.treeToValue(jsonNode, clazz);
        } catch (JsonProcessingException e) {
            throw new CommonException(CommonCodeEnum.JSON_NODE_TO_OBJECT_ERROR, e);
        }
    }
}
