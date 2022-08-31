package org.justing.commons.util.jackson;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.TreeNode;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.deser.std.StdDeserializer;
import com.fasterxml.jackson.databind.node.IntNode;
import com.fasterxml.jackson.databind.node.LongNode;
import com.fasterxml.jackson.databind.node.TextNode;
import org.justing.commons.util.model.ArgConstructorModel;

import java.io.IOException;

/**
 * @Author lzs
 * @Date 2022/8/31 16:03
 **/
public class ArgConstructorModelDeserializer extends StdDeserializer<ArgConstructorModel> {
    public ArgConstructorModelDeserializer() {
        super(ArgConstructorModel.class);
    }

    /**
     * 此方法就是手动解析
     *
     * @param p
     * @param ctxt
     * @return
     * @throws IOException
     * @throws JsonProcessingException
     */
    @Override
    public ArgConstructorModel deserialize(JsonParser p, DeserializationContext ctxt) throws IOException, JsonProcessingException {
        TreeNode treeNode = p.getCodec().readTree(p);//此步骤拿到json字符串解析成TreeNode对象结果，可能是ObjectNode,ArrayNode等
        TreeNode idTreeNode = treeNode.get("id");
        Long id = null;
        if (idTreeNode instanceof IntNode) {
            IntNode intNode = (IntNode) idTreeNode;
            id = intNode.longValue();
        } else if (idTreeNode instanceof LongNode) {
            LongNode longNode = (LongNode) idTreeNode;
            id = longNode.asLong();
        }
        TreeNode nameTreeNode = treeNode.get("name");
        String name = null;
        if (nameTreeNode instanceof TextNode) {
            name = ((TextNode) nameTreeNode).asText();
        }
        return new ArgConstructorModel(id, name);
    }
}
