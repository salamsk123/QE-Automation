package utils;

import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.io.File;

public class JsonUtils {
    private static final ObjectMapper mapper = new ObjectMapper();

    public static JsonNode readJson(String filePath){
        try{
            return mapper.readTree(new File(filePath));
        }catch (Exception e){
            throw new RuntimeException("Failed to read Json: "+filePath, e);
        }
    }

    public static <T> T convertToPojo(JsonNode node, Class<T> Tclass) {
        try {
            return mapper.treeToValue(node, Tclass);
        }
        catch (Exception e) {
            throw new RuntimeException("Unable to convert json to " + Tclass.getSimpleName(),e);
        }
    }
}
