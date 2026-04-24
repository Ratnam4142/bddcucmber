package CommenUtils;

import org.openqa.selenium.JavascriptExecutor;

import CucumberBaseClass.CucumberBaseclass;


public class PageScrolling extends CucumberBaseclass {
	
	public static void page_Down() {
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,100)", "");
	}
	
	public static void page_two() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(100,200)", "");
		
	}
	public static void page_three() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(200,300)", "");
		
	}
	public static void page_four() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(300,400)", "");
		
	}
	public static void page_up() {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(400,-300)", "");
		
	}
	
	
	
	
	

}
