package testRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features = (".\\src\\test\\java\\featureFiles\\Login.feature"),
		glue = "stepDefinitions",
		dryRun = false
		
		
		)

public class RunnerIO extends AbstractTestNGCucumberTests{

}
