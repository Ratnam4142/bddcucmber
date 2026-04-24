package StepDefinition;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import CucumberBaseClass.CucumberBaseclass;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends CucumberBaseclass{

	@Before
	public void testcaseRun() {
		System.out.println("welcome to cucmber framework");
	}
	@After
	public void closewindow(Scenario Result) {
	     if(Result.isFailed()) {
	    	 final byte[] ratnam = ((TakesScreenshot)CucumberBaseclass.driver).getScreenshotAs(OutputType.BYTES);
	    	 Result.attach(ratnam, "image/png", Result.getName());
	     }


		teardown();
	}

}
