package base;

import base.properties.TestProperties;
import com.codeborne.selenide.Configuration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BaseTest {

    final protected Logger log = LoggerFactory.getLogger(getClass().getName());

    protected BaseTest() {
        Configuration.browser = TestProperties.PROPERTIES.browser.browserName;
        Configuration.baseUrl = TestProperties.PROPERTIES.baseUrl;
        Configuration.headless = TestProperties.PROPERTIES.headless;
        Configuration.timeout = TestProperties.PROPERTIES.timeout;
    }
}
