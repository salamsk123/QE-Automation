package core;

import tools.jackson.databind.JsonNode;
import utils.JsonUtils;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class DataManager {
    public static final String BASE_PATH = "src/test/resources/testdata";
    private static final Map<String, JsonNode> cache = new ConcurrentHashMap<>();
    public static JsonNode getTestData(String fileName, String key){
        JsonNode root = cache.computeIfAbsent(fileName, file -> JsonUtils.readJson(BASE_PATH+fileName));
        return root.get(key);
    }

    public static <T> T getPojoData(String fileName, String key, Class<T> Tclass){
        JsonNode root = cache.computeIfAbsent(fileName,file -> JsonUtils.readJson(BASE_PATH+fileName));
        JsonNode dataNode = root.get(key);
        try{
            return JsonUtils.convertToPojo(dataNode,Tclass);
        }catch (Exception e){
            throw new RuntimeException("Failed to map JSON to POJO",e);
        }
    }

    public static void clearCache() {
        cache.clear();
    }
}