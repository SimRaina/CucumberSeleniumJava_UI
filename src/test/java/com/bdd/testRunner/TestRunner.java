package com.bdd.testRunner;

import org.junit.platform.suite.api.*;

import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.bdd")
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
