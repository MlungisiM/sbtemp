package utility;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    // Existing context map
    private static final ThreadLocal<Map<String, Object>> scenarioContext = ThreadLocal.withInitial(HashMap::new);

    // New thread-local field to store scenario name
    private static final ThreadLocal<String> scenarioName = new ThreadLocal<>();

    // Set key-value pair in context map
    public static void set(String key, Object value) {
        scenarioContext.get().put(key, value); // Removed .clear() so other keys persist
    }
    //set vin if absent
    public void setContextIfAbsent(String key, Object value) {
        if (!scenarioContext.get().containsKey(key)) {
            scenarioContext.get().put(key, value);
        }
    }

    // Retrieve a value by key
    public static Object get(String key) {
        return scenarioContext.get().get(key);
    }

    // Store scenario name separately
    public static void setScenarioName(String name) {
        scenarioName.set(name);
    }

    // Retrieve scenario name
    public static String getScenarioName() {
        return scenarioName.get();
    }

    // Clear all thread-local data
//    public static void clear() {
//        scenarioContext.get().clear();
//        scenarioName.remove();
//

//    @After
//    public void afterScenario() {
//        Object vin = scenarioContext.getContext("VIN"); // backup
//        scenarioContext.clear(); // clear everything
//        if (vin != null) {
//            scenarioContext.setContext("VIN", vin); // restore VIN
//        }
//    }
}
