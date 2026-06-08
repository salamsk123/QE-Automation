package api.services;

import api.client.RestAPIClient;
import api.endpoints.Endpoints;
import io.restassured.response.Response;

public class UserService {
    private final RestAPIClient apiClient;

    public UserService() {
        this.apiClient = new RestAPIClient();
    }
    public Response getUser(String userId){
        return apiClient.get(Endpoints.USERS+"/"+userId);
    }
    public Response createUser(Object requestBody){
        return apiClient.post(Endpoints.USERS,requestBody);
    }
    public Response updateUser(String userId,Object requestBody){
        return apiClient.put(Endpoints.USERS+"/"+userId,requestBody);
    }
    public Response deleteUser(String userId) {
        return apiClient.delete(Endpoints.USERS + "/" + userId);
    }
}
