package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "/home/paresh/IdeaProjects/Automation_Project/features/Login.feature",
        glue = "StepDefinetions",
        plugin = {"pretty", "html:Reports/cucumber-report.html"},
        dryRun = false,
        monochrome = true
)
public class TestRunner {
}
