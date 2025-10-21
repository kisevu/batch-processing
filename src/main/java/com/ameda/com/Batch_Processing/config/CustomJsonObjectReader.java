package com.ameda.com.Batch_Processing.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.batch.item.json.JsonObjectReader;
import org.springframework.core.io.Resource;

import java.io.IOException;
import java.util.Iterator;

public class CustomJsonObjectReader <T> implements JsonObjectReader<T> {

    private ObjectMapper objectMapper;
    private final Class<T> targetType;
    private Iterator<JsonNode>  dataIterator;

    public CustomJsonObjectReader(Resource resource, Class<T> targetType) throws IOException {
        this.targetType = targetType;
        this.objectMapper = new ObjectMapper();
        // read entire json tree from the resource
        JsonNode rootNode =  objectMapper.readTree(resource.getInputStream());
        JsonNode dataNode = rootNode.get("data");
        if( dataNode == null || !dataNode.isArray() ){
            throw new IllegalArgumentException("Expected  'data' field with array in json");
        }

        this.dataIterator = dataNode.elements();
    }

    @Override
    public  T read() throws  Exception {
        if (dataIterator.hasNext()){
            JsonNode nextNode = dataIterator.next();
            return objectMapper.treeToValue(nextNode,targetType);
        }
        return null;
    }

    @Override
    public void open(Resource resource) throws Exception {}

    @Override
    public void close() throws Exception {}
}
