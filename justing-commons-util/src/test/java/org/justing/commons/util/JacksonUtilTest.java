package org.justing.commons.util;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.JsonNodeFactory;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.junit.Test;
import org.justing.commons.util.jackson.ArgConstructorModelDeserializer;
import org.justing.commons.util.model.*;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;

public class JacksonUtilTest {

    @Test
    public void objectToString(){
        ExtendHashMap extendHashMap = new ExtendHashMap();
        extendHashMap.setA("a");
        extendHashMap.setB("b");
        extendHashMap.put("c", "c");
        String s = JacksonUtil.objectToString(extendHashMap);
        System.out.println(s);

        ContainHashMap containHashMap = new ContainHashMap();
        containHashMap.setA("a");
        containHashMap.getAdditional().put("b", "b");
        containHashMap.setNestedObject(new ContainHashMap.NestedObject("k", "g"));
        System.out.println(JacksonUtil.objectToString(containHashMap));
    }

    @Test
    public void stringToObject() {
        CopySource copySource = new CopySource();
        copySource.setName("a");

        ModelHaveGenericity<CopySource> model = new ModelHaveGenericity<>();
        model.setCode(1);
        model.setData(copySource);

        String string = JacksonUtil.objectToString(model);

        ModelHaveGenericity<CopySource> object = JacksonUtil.stringToObject(string,
                new TypeReference<ModelHaveGenericity<CopySource>>() {});
        System.out.println(object);
    }

    @Test
    public void stringToInnerList(){
        String json = "{\"data\":[{\"course_id\":\"1530583\",\"partner_id\":\"19045\",\"course_name\":\"梦中的婚礼2\",\"bid\":\"469177\",\"start_time\":\"1610884800\",\"end_time\":\"1610895600\",\"add_time\":\"1610643946\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"2613\",\"admin_key\":\"4459\",\"user_key\":\"7742\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610643946\",\"scenes\":\"1\",\"liveStatus\":1,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":142,\"type\":0,\"adminNotShow\":0,\"time\":1610643946},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1530581\",\"partner_id\":\"19045\",\"course_name\":\"梦中的婚礼1\",\"bid\":\"469177\",\"start_time\":\"1610726400\",\"end_time\":\"1610733600\",\"add_time\":\"1610643941\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"1064\",\"admin_key\":\"5523\",\"user_key\":\"8317\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610643941\",\"scenes\":\"1\",\"liveStatus\":1,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":176,\"type\":0,\"adminNotShow\":0,\"time\":1610643941},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1530579\",\"partner_id\":\"19045\",\"course_name\":\"风之诗\",\"bid\":\"469177\",\"start_time\":\"1610640000\",\"end_time\":\"1610658000\",\"add_time\":\"1610641739\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"2060\",\"admin_key\":\"6143\",\"user_key\":\"7588\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610641739\",\"scenes\":\"1\",\"liveStatus\":3,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":189,\"type\":0,\"adminNotShow\":0,\"time\":1610641739},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1529839\",\"partner_id\":\"19045\",\"course_name\":\"敲\",\"bid\":\"469177\",\"start_time\":\"1610812800\",\"end_time\":\"1610881200\",\"add_time\":\"1610611837\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"1463\",\"admin_key\":\"6742\",\"user_key\":\"8852\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610611837\",\"scenes\":\"1\",\"liveStatus\":1,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":130,\"type\":0,\"adminNotShow\":0,\"time\":1610611837},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1529837\",\"partner_id\":\"19045\",\"course_name\":\"抓\",\"bid\":\"469177\",\"start_time\":\"1610737200\",\"end_time\":\"1610809200\",\"add_time\":\"1610611837\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"1673\",\"admin_key\":\"4308\",\"user_key\":\"9778\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610611837\",\"scenes\":\"1\",\"liveStatus\":1,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":105,\"type\":0,\"adminNotShow\":0,\"time\":1610611837},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1529835\",\"partner_id\":\"19045\",\"course_name\":\"抽\",\"bid\":\"469177\",\"start_time\":\"1610661600\",\"end_time\":\"1610719200\",\"add_time\":\"1610611836\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"3916\",\"admin_key\":\"5095\",\"user_key\":\"9397\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610611836\",\"scenes\":\"1\",\"liveStatus\":1,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":198,\"type\":0,\"adminNotShow\":0,\"time\":1610611836},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"},{\"course_id\":\"1529833\",\"partner_id\":\"19045\",\"course_name\":\"打\",\"bid\":\"469177\",\"start_time\":\"1610568000\",\"end_time\":\"1610625600\",\"add_time\":\"1610611835\",\"status\":\"0\",\"live_stime\":\"0\",\"live_etime\":\"0\",\"duration\":\"0\",\"chatTotal\":\"0\",\"zhubo_key\":\"1794\",\"admin_key\":\"4894\",\"user_key\":\"9268\",\"questionTotal\":\"0\",\"voteTotal\":\"0\",\"flowerTotal\":\"0\",\"lotteryTotal\":\"0\",\"livePv\":\"0\",\"liveUv\":\"0\",\"liveUvPeak\":\"0\",\"pbPv\":\"0\",\"pbUv\":\"0\",\"clipid\":\"0\",\"departmentID\":\"0\",\"sid\":\"0\",\"updateTime\":\"1610611835\",\"scenes\":\"1\",\"liveStatus\":3,\"modetype\":\"3\",\"smallType\":\"3\",\"barrage\":\"0\",\"robot\":{\"number\":173,\"type\":0,\"adminNotShow\":0,\"time\":1610611835},\"nickname\":\"流程\",\"playbackUrl\":\"\",\"playback\":0,\"filesize\":0,\"videoThumb\":\"\"}],\"total\":7,\"code\":0}";
        TalkfunResp<ArrayList<TalkfunCourseListResp>> talkfunResp = JacksonUtil.stringToObject(json,
                new TypeReference<TalkfunResp<ArrayList<TalkfunCourseListResp>>>() {
                });
        System.out.println(talkfunResp);
    }

    @Test
    public void stringToList(){
        String value = "[{\"phone\":\"18942275959\",\"name\":\"谢女士\"},{\"phone\":\"13426559549\",\"name\":\"黎女士\"}]";
        List<AppConfigResp.CustomerInfo> customerInfos = JacksonUtil.stringToList(value, AppConfigResp.CustomerInfo.class);
        System.out.println(customerInfos);

        AppConfigResp.CustomerInfo[] array = JacksonUtil.stringToArray(value, AppConfigResp.CustomerInfo.class);
        System.out.println(array);
    }

    @Test
    public void stringToArray(){
        String value = "[{\"phone\":\"18942275959\",\"name\":\"谢女士\"},{\"phone\":\"13426559549\",\"name\":\"黎女士\"}]";
        AppConfigResp.CustomerInfo[] array = JacksonUtil.stringToArray(value, AppConfigResp.CustomerInfo.class);
        System.out.println(array);
    }

    @Test
    public void deserializeArgConstructor1(){
        ArgConstructorModel argConstructorModel = new ArgConstructorModel(1L, "liu");
        String json = JacksonUtil.objectToString(argConstructorModel);
        JacksonUtil.getObjectMapper().enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES).addMixIn(ArgConstructorModel.class, ArgConstructorModelMixIn.class);
        ArgConstructorModel target = JacksonUtil.stringToObject(json, ArgConstructorModel.class);
        System.out.println(target);
    }

    @Test
    public void deserializeArgConstructor2(){
        ArgConstructorModel argConstructorModel = new ArgConstructorModel(1L, "liu");
        String json = JacksonUtil.objectToString(argConstructorModel);
        SimpleModule simpleModule = new SimpleModule();
        simpleModule.addDeserializer(ArgConstructorModel.class, new ArgConstructorModelDeserializer());
        JacksonUtil.getObjectMapper().enable(JsonParser.Feature.ALLOW_UNQUOTED_FIELD_NAMES).registerModule(simpleModule);
        ArgConstructorModel target = JacksonUtil.stringToObject(json, ArgConstructorModel.class);
        System.out.println(target);
    }

    @Test
    public void testStringToJsonNode() {
        String json = "[{\"id\":1,\"name\":\"liu\"}]";
        ArrayNode arrayNode = (ArrayNode) JacksonUtil.stringToJsonNode(json);
        System.out.println(arrayNode.isArray());
        System.out.println(arrayNode);
        for (JsonNode node : arrayNode) {
            ObjectNode objectNode = (ObjectNode) node;
            for (Iterator<Map.Entry<String, JsonNode>> it = node.fields(); it.hasNext(); ) {
                Map.Entry<String, JsonNode> entry = it.next();
                System.out.println(entry.getKey() + " - " + entry.getValue());
                ObjectNode valueNode = new ObjectNode(new JsonNodeFactory(false));
                valueNode.putPOJO(entry.getKey(), entry.getValue() + "go");
                objectNode.setAll(valueNode);
            }
            System.out.println(objectNode);
        }
    }
}