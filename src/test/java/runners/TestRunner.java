package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/Features/InventoryOrder.feature",
        glue = {"stepDefinitions", "utils"},
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber-html-report.html",
                "json:target/cucumber-reports/cucumber-json-report.json",
                "junit:target/cucumber-reports/cucumber-junit-report.xml"
        },
//        monochrome = true,
        tags = "@InventoryTest"
)
public class TestRunner extends AbstractTestNGCucumberTests {
}
