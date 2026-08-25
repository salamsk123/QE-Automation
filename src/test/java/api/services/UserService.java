package api.services;

import api.client.RequestBuilder;
import api.client.RestAPIClient;
import api.endpoints.Endpoints;
import io.restassured.response.Response;

public class UserService {
    private final RestAPIClient apiClient;
    RequestBuilder requestParams = new RequestBuilder();
    public UserService() {
        this.apiClient = new RestAPIClient();
    }
//    public Response getUser(String userId){
//        return apiClient.get(Endpoints.USERS+"/"+userId);
//    }
    public Response createUser(Object requestBody){
        return apiClient.post(Endpoints.USERS,requestBody);
    }
    public Response updateUser(String userId,Object requestBody){
        return apiClient.put(Endpoints.USERS+"/"+userId,requestBody);
    }
    public Response deleteUser(String userId) {
        return apiClient.delete(Endpoints.USERS + "/" + userId, requestParams);
    }

    public Response createUser(String token, Object user){
        requestParams.setBody(user);
        requestParams.setBearerToken(token);
        return apiClient.post(Endpoints.USERS, requestParams);
    }

    public Response getUser(String token, String userId){
        requestParams.setBearerToken(token);
        requestParams.getPathParams().put("id", userId);
        return apiClient.get(Endpoints.USER_BY_ID, requestParams);
    }
}
