package api.services;

import api.client.RequestBuilder;
import api.client.RestAPIClient;
import api.endpoints.Endpoints;
import io.restassured.response.Response;
import tools.jackson.databind.JsonNode;

public class EmployeeService {
    private final RestAPIClient apiClient;
    private RequestBuilder requestParams;

    public EmployeeService() {
        this.apiClient = new RestAPIClient();
        this.requestParams = new RequestBuilder();
    }

    public Response createEmployee(String token, JsonNode employeeData) {
        requestParams = new RequestBuilder();
        requestParams.setBody(employeeData.toString());
        if (token != null && token.contains("=")) {
            requestParams.setCookie(token);
        } else {
            requestParams.setBearerToken(token);
        }
        return apiClient.post(Endpoints.EMPLOYEES, requestParams);
    }
}

