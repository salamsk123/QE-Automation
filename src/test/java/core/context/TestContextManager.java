package core.context;

public final class TestContextManager {

    private static final ThreadLocal<TestContext> contextThread = ThreadLocal.withInitial(TestContext::new);

    private TestContextManager() {
    }

    public static TestContext getContext() {
        return contextThread.get();
    }

    public static void clearContext() {
        TestContext context = contextThread.get();
        context.clearContext();
        contextThread.remove();
    }
}
