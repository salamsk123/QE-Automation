package database;

import org.testng.Assert;
import utils.reporting.ReportManager;

import java.util.List;
import java.util.Map;

public final class DBValidator {
    private DBValidator() {
    }
    public static <T> void validateEquals(T actual, T expected) {
        try {
            Assert.assertEquals(actual, expected);
            ReportManager.pass("DB Validation Passed. Expected: " + expected + ", Actual: " + actual);
        } catch (AssertionError e) {
            ReportManager.fail("DB Validation Failed. Expected: " + expected + ", Actual: " + actual);
            throw e;
        }
    }

    public static void validateRecordExists(String query) {
        try {
            Map<String, Object> row = DBUtils.getRow(query);
            Assert.assertFalse(row.isEmpty());
            ReportManager.pass("Record exists in database");
        } catch (AssertionError e) {
            ReportManager.fail("Record does not exist in database");
            throw e;
        }
    }

    public static void validateRecordNotExists(String query) {
        try {
            Map<String, Object> row = DBUtils.getRow(query);
            Assert.assertTrue(row.isEmpty());
            ReportManager.pass("Record does not exist in database");

        } catch (AssertionError e) {
            ReportManager.fail("Record exists in database");
            throw e;
        }
    }

    public static void validateRecordCount(String query, int expectedCount) {
        try {
            List<Map<String, Object>> rows = DBUtils.getRows(query);
            Assert.assertEquals(rows.size(), expectedCount);
            ReportManager.pass("Record count validation passed. Expected: " + expectedCount + ", Actual: " + rows.size());
        } catch (AssertionError e) {
            ReportManager.fail("Record count validation failed. Expected: " + expectedCount + ", Actual: " + DBUtils.getRows(query).size());
            throw e;
        }
    }
}
