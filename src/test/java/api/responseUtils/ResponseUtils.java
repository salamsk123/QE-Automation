package api.responseUtils;

import io.restassured.response.Response;

public class ResponseUtils {
    private ResponseUtils(){}

    public static int getStatusCode(Response response){
        return response.getStatusCode();
    }
    public static String getString(Response response, String path){
        return response.jsonPath().getString(path);
    }
    public static int getInt(Response response, String path){
        return response.jsonPath().getInt(path);
    }
    public static boolean getBoolean(Response response, String path){
        return response.jsonPath().getBoolean(path);
    }
    public static <T> T getObject(Response response, String path){
        return (T) response.jsonPath().get(path);
    }
    public static String prettyPrint(Response response){
        return response.getBody().asPrettyString();
    }

}
