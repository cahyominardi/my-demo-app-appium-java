package runner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/java/features",
        glue = {"stepdefinitions", "hooks"}, // Ensure these match your package names
        plugin = {"pretty", "html:target/cucumber-reports.html"}
)
public class TestRunner {
}