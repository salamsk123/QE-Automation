package utils.reporting;

public interface Reporter {
    void info(String message);

    void pass(String message);

    void fail(String message);

    void fail(Throwable throwable);

    void skip(String message);

    void retry(String message);

    void attachScreenshot(String path);

    void startTest(String testName);

    void endTest();

    void flush();
}
