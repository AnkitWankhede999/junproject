package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
		
		features= {"AllFeatureFiles"},
		glue= {"StepDefination"},
		dryRun=true,
		tags="@LoginPage",
		plugin= {"pretty","com.avenstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
	
		
		
		)

public class RunnerTest extends AbstractTestNGCucumberTests{

}
