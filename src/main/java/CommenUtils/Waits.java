package CommenUtils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import CucumberBaseClass.CucumberBaseclass;


public class Waits extends CucumberBaseclass {
	
	public static int waits =40;
	
	public static void waitForVisibilityOfAllElemets(By element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waits));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(element));
	}
	public static void waitForPresenseLocator(By element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(waits));
		wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(element));
	}

}
