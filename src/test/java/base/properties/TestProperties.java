package base.properties;

import java.io.IOException;
import java.util.Properties;

public class TestProperties {

    public static TestProperties PROPERTIES = new TestProperties();

    public Browser browser;
    public String baseUrl;
    public boolean headless;
    public int timeout;

    private Properties getProperties() {
        var env = System.getProperty("env", "dev");
        var properties = new Properties();
        try (var stream = getClass().getClassLoader().getResourceAsStream(env + ".properties")) {
            properties.load(stream);
            return properties;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private TestProperties() {
        var props = getProperties();
        browser = Browser.determineBrowser(System.getProperty("browser", "chrome"));
        baseUrl = props.getProperty("base.url");
        headless = Boolean.parseBoolean(props.getProperty("headless"));
        timeout = Integer.parseInt(System.getProperty("timeout", "2000"));
    }
}
