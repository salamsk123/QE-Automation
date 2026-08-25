package api.responseUtils;

import io.restassured.response.Response;
import org.testng.Assert;
import utils.reporting.ReportManager;
import java.util.List;
import java.util.Map;

public final class ResponseValidator {

    private ResponseValidator() {
    }

    public static void validateResponseCode(int actual, int expected){
        try {
            Assert.assertEquals(actual, expected);
            ReportManager.pass("Status Code Validation Passed. Expected: " + expected + ", Actual: " + actual);
        } catch (AssertionError e){
            ReportManager.fail("Status Code Validation Failed. Expected: " + expected + ", Actual: " + actual);
            throw e;
        }
    }

    public static void validateBodyContains(Response response, String expectedSubstring){
        String body = response.getBody() != null ? response.getBody().asString() : "";
        try{
            Assert.assertTrue(body.contains(expectedSubstring));
            ReportManager.pass("Response body contains expected text: " + expectedSubstring);
        } catch (AssertionError e){
            ReportManager.fail("Response body does not contain expected text: " + expectedSubstring);
            throw e;
        }
    }

    public static <T> void validateEquals(T actual, T expected) {

        Assert.assertEquals(actual, expected);
    }

    public static <T> void validateNotNull(T actual) {
        Assert.assertNotNull(actual);
    }

    public static <T> void validateNull(T actual) {
        Assert.assertNull(actual);
    }

    public static void validateTrue(boolean condition) {
        Assert.assertTrue(condition);
    }

    public static void validateFalse(boolean condition) {
        Assert.assertFalse(condition);
    }

    public static void validateDataEquals(Map<String, Object> actual, List<Map<String, Object>> expected, int callNumber) {
        for (Map.Entry<String, Object> data : expected.get(callNumber).entrySet()) {
            Assert.assertEquals(actual.get(data.getKey()), data.getValue());
        }
    }
}