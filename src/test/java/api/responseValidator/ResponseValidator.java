package api.responseValidator;

import io.restassured.response.Response;
import org.testng.Assert;

public class ResponseValidator {
    private ResponseValidator(){}

    public static void verifyStatusCode(Response response, int expected){
        Assert.assertEquals(response.getStatusCode(), expected);
    }

    public static void verifyResponseField(Response response, String field, Object expected){
        Assert.assertEquals(response.jsonPath().get(field), expected);
    }
}
