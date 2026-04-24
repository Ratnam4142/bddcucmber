package locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;


import CommenUtils.Waits;
import CucumberBaseClass.CucumberBaseclass;

public class Locators extends CucumberBaseclass{
	
	static By HomePageText = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]");
	static By image = By.xpath("//img[@alt=\"company-branding\"]");
	static By username = By.name("username");
	static By password = By.name("password");
	static By LoginButton = By.xpath("//button[text()=' Logi ']");
	static By admin = By.xpath("//span[text()='Admin']//parent::a");
	static By pim = By.xpath("//span[text()='PIM']//parent::a");
	static By leave = By.xpath("//span[text()='Leave']//parent::a");
	static By time = By.xpath("//span[text()='Time']//parent::a");
	//static By adminButton = By.xpath("//span[text()='Admin']//parent::a");

	static By userRole = By.xpath("//div[text()='Admin']/following-sibling::div/child::i");
	static By adminone = By.xpath("//i[@class=\"oxd-icon bi-caret-down-fill oxd-select-text--arrow\"]//parent::div/parent::div/div[text()='Admin']");
	static By search = By.xpath("//button[text()=' Search ']");
	
	
	public static void homePageText() {
		Waits.waitForVisibilityOfAllElemets(HomePageText);
		WebElement element = driver.findElement(HomePageText);
		String text = element.getText();
		System.out.println(text);
		
	}
	public static void image() {
		Waits.waitForVisibilityOfAllElemets(image);
		WebElement element = driver.findElement(image);
		boolean b = element.isDisplayed();
		if(b) {
			System.out.println("The image is displayed");
		}else {
			System.out.println("The image is not displayed");
		}
	}
	
	public static void username(String value) throws Exception {
		Waits.waitForVisibilityOfAllElemets(username);
		WebElement element = driver.findElement(username);
		element.sendKeys(value);
		//System.out.println(element.getAttribute("value"));
		//System.out.println(element.getAttribute("type"));
		Thread.sleep(10000);
	}
	public static void password(String value) throws Exception {
		Waits.waitForVisibilityOfAllElemets(password);
		WebElement element = driver.findElement(password);
		element.sendKeys(value);
		System.out.println(element.getAttribute("value"));
		System.out.println(element.getAttribute("type"));
		//String text = element.getText();
		//System.out.println(text);
		Thread.sleep(10000);
	}
	public static void loginButton() throws Exception {
		Waits.waitForVisibilityOfAllElemets(LoginButton);
		WebElement element = driver.findElement(LoginButton);
		String text = element.getText();
		System.out.println(text);
		element.click();
		Thread.sleep(10000);
		
	}
	public static void admin() throws Exception {
		Waits.waitForVisibilityOfAllElemets(admin);
		WebElement element = driver.findElement(admin);
		element.click();
		Thread.sleep(2000);
		
	}
	public static void pim() throws Exception {
		Waits.waitForVisibilityOfAllElemets(pim);
		WebElement element = driver.findElement(pim);
		element.click();
		Thread.sleep(2000);
		
	}
	public static void leave() throws Exception {
		Waits.waitForVisibilityOfAllElemets(leave);
		WebElement element = driver.findElement(leave);
		element.click();
		Thread.sleep(2000);
		
	}
	public static void time() throws Exception {
		Waits.waitForVisibilityOfAllElemets(time);
		WebElement element = driver.findElement(time);
		element.click();
		Thread.sleep(2000);
		
	}
	public static void userRole() throws Exception {
		//Waits.waitForVisibilityOfAllElemets(userRole);
		WebElement element = driver.findElement(userRole);
		element.click();
		Thread.sleep(5000);
	}
	public static void adminone() throws Exception {
		Waits.waitForVisibilityOfAllElemets(adminone);
		WebElement element = driver.findElement(adminone);
		element.click();
		Thread.sleep(5000);
	}
	public static void search() throws Exception {
		Waits.waitForVisibilityOfAllElemets(search);
		WebElement element = driver.findElement(search);
		element.click();
		Thread.sleep(5000);
	}
	
	
}
