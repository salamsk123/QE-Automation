package api.client;

import api.config.APIConfig;
import api.utils.APILogger;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import core.ConfigReader;


public class RestAPIClient {
    public Response get(String endpoint, RequestBuilder apiRequest){
        String fullUrl = buildFullUrl(endpoint);
        APILogger.logRequest("GET", fullUrl, apiRequest.getBody() != null ? apiRequest.getBody().toString() : null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).headers(apiRequest.getHeaders()).pathParams(apiRequest.getPathParams()).queryParams(apiRequest.getQueryParams()).when().get(endpoint);
        APILogger.logResponse(response);
        return response;
    }

    public Response post(String request,Object body){
        String fullUrl = buildFullUrl(request);
        APILogger.logRequest("POST", fullUrl, body != null ? body.toString() : null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).body(body).when().post(request);
        APILogger.logResponse(response);
        return response;
    }

    public Response post(String endpoint, RequestBuilder apiRequest){
        String fullUrl = buildFullUrl(endpoint);
        APILogger.logRequest("POST", fullUrl, apiRequest.getBody() != null ? apiRequest.getBody().toString() : null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).headers(apiRequest.getHeaders()).pathParams(apiRequest.getPathParams()).queryParams(apiRequest.getQueryParams()).body(apiRequest.getBody()).when().post(endpoint);
        APILogger.logResponse(response);
        return response;
    }

    public Response put(String request,Object body){
        String fullUrl = buildFullUrl(request);
        APILogger.logRequest("PUT", fullUrl, body != null ? body.toString() : null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).body(body).when().put(request);
        APILogger.logResponse(response);
        return response;
    }

    public Response put(String endpoint, RequestBuilder apiRequest){
        String fullUrl = buildFullUrl(endpoint);
        APILogger.logRequest("PUT", fullUrl, apiRequest.getBody() != null ? apiRequest.getBody().toString() : null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).headers(apiRequest.getHeaders()).pathParams(apiRequest.getPathParams()).queryParams(apiRequest.getQueryParams()).body(apiRequest.getBody()).when().put(endpoint);
        APILogger.logResponse(response);
        return response;
    }

    public Response delete(String request, RequestBuilder requestParams){
        String fullUrl = buildFullUrl(request);
        APILogger.logRequest("DELETE", fullUrl, null);
        Response response = RestAssured.given().spec(APIConfig.getRequestSpec()).headers(requestParams.getHeaders()).pathParams(requestParams.getPathParams()).queryParams(requestParams.getQueryParams()).when().delete(request);
        APILogger.logResponse(response);
        return response;
    }

    private String buildFullUrl(String endpoint){
        try{
            String base = ConfigReader.getProperty("apiBaseUrl");
            if(base.endsWith("/") && endpoint.startsWith("/")){
                return base.substring(0, base.length()-1) + endpoint;
            } else if(!base.endsWith("/") && !endpoint.startsWith("/")){
                return base + "/" + endpoint;
            } else {
                return base + endpoint;
            }
        }catch(Exception e){
            return endpoint;
        }
    }
}
