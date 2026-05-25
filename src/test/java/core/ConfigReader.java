package core;

import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties = new Properties();
    static {
        try {
            String env = System.getProperty("env", "qa");
            String path = "src/test/resources/config/config-" + env + ".properties";
            FileInputStream fis = new FileInputStream(path);
            properties.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file", e);
        }
    }
    public static String getProperty(String key){
        String value = System.getProperty(key);
        if (value == null || value.isEmpty()) {
            value = properties.getProperty(key);
        }
        if (value == null) {
            throw new IllegalArgumentException("Property not found: " + key);
        }
        return value;
    }
}

/* ------- This is an Alternative way -------
--------Bill Pugh Singleton class, This approach is lazy-loaded, thread-safe, and highly efficient. ---------
public class ConfigReaderAlternative {
    private Properties properties = new Properties();
    private ConfigReaderAlternative() {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config/config-qa.properties");
            properties.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load config file");
        }
    }
    private static class Holder {
        private static final ConfigReaderAlternative INSTANCE = new ConfigReaderAlternative();
    }
    public static ConfigReaderAlternative getInstance() {
        return Holder.INSTANCE;
    }
    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
*/