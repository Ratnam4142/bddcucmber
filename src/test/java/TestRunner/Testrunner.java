package TestRunner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		
		features = "src/main/java/FeatureFiles/Loginsoutline.feature",
		glue = "StepDefinition",
		plugin = {
				"pretty",
				"html:reprots/cucumber-reports.html",
//				"json:reprots/cucumber-reports.json",
		},
		dryRun = false,
		monochrome = true
		
		)

public class Testrunner {

}
