package core.context;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private Map<ContextKey,Object> data = new HashMap<>();

    public void set(ContextKey key, Object value){
        data.put(key,value);
    }

    public Object get(ContextKey key){
        return data.get(key);
    }

    public void clear(){
        data.clear();
    }
}