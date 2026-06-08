package api.config;

import core.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

public class APIConfig {
    private APIConfig(){

    }
    public static RequestSpecification getRequestSpec(){
        return new RequestSpecBuilder().setBaseUri(ConfigReader.getProperty("apiBaseUrl")).setContentType(ContentType.JSON).build();
    }
}
