package api.utils;

import io.restassured.response.Response;
import utils.reporting.ReportManager;


public class APILogger {
    private APILogger() {
    }

    public static void logRequest(String method, String url, String body) {
        try {
            ReportManager.info("Request Method: " + method);
            ReportManager.info("Request URL: " + url);
            if (body != null && !body.isEmpty()) {
                System.out.println("Request Body: " + body);
                ReportManager.info("Request Body:\n " + body.toString());
            }
        } catch (Exception e) {
            System.out.println("[APILogger] Unable to write request details to report: " + e.getMessage());
        }
    }

    public static void logResponse(Response response) {
        System.out.println("Response Status Code: " + response.getStatusCode());
        try {
            if(response.getStatusCode() >= 200 && response.getStatusCode() < 300  ){
                ReportManager.pass("Response Status Code: " + response.getStatusCode());
                if (response.getBody().asString() != null && !response.getBody().asString().isEmpty()) {
                    ReportManager.pass("Response Body:\n " + response.getBody().asString());
                    ReportManager.pass("Response Time: " + response.time() + " ms");
                }
            } else {
                ReportManager.fail("Response Status Code: " + response.getStatusCode());
                if (response.getBody().asString() != null && !response.getBody().asString().isEmpty()) {
                    ReportManager.fail("Response Body:\n " + response.getBody().asString());
                }
            }

        } catch (Exception e) {
            System.out.println("[APILogger] Unable to write response details to report: " + e.getMessage());
        }
    }
}
