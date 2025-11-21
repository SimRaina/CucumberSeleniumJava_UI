package testRunner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.SelectFile;
import org.junit.platform.suite.api.Suite;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;

@Suite
@SelectFile("C:\\Users\\simra\\Desktop\\CucumberSeleniumJava_UI\\Features\\OrangeHRM.feature")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinitions")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@End2End")
@ConfigurationParameter(
        key = PLUGIN_PROPERTY_NAME, 
        value = "pretty, "
              + "html:target/cucumber.html, "
              + "json:target/cucumber.json, "
              + "junit:target/cucumber.xml, "
              + "rerun:target/rerun.txt"
)
public class TestRunner {
}
