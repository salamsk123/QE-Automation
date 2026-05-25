package core.context;

public class TestContext {
    private final ScenarioContext scenarioContext;
    public TestContext(){
        scenarioContext = new ScenarioContext();
    }
    public void storeData(ContextKey key, Object value){
        scenarioContext.set(key, value);
    }
    @SuppressWarnings("unchecked")
    public <T> T getStoredData(ContextKey key){return (T) scenarioContext.get(key);}
    public void clearContext(){
        scenarioContext.clear();
    }
    public ScenarioContext getScenarioContext(){
        return scenarioContext;
    }
}