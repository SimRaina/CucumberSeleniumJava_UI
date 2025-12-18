package testRunner;

import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
// @SelectFile("C:\\Users\\simra\\Desktop\\CucumberUITests\\Features\\Hooks.feature")
@SelectClasspathResource("/features")
// @ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "stepDefinitions")
// @ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@End2End")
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
