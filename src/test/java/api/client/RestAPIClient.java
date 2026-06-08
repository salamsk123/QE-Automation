package api.client;

import api.config.APIConfig;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.apiguardian.api.API;

public class RestAPIClient {
    public Response get(String request){
        return RestAssured.given().spec(APIConfig.getRequestSpec()).when().get(request);
    }

    public Response post(String request,Object body){
        return RestAssured.given().spec(APIConfig.getRequestSpec()).body(body).when().post(request);
    }

    public Response put(String request,Object body){
        return RestAssured.given().spec(APIConfig.getRequestSpec()).body(body).when().put(request);
    }

    public Response delete(String request){
        return RestAssured.given().spec(APIConfig.getRequestSpec()).when().delete(request);
    }
}
