package CucumberBaseClass;


import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class CucumberBaseclass {
	
	public static WebDriver driver;
	public static Properties pro;
	
	public CucumberBaseclass() {
		try {
			pro = new Properties();
			FileInputStream ip=new FileInputStream("./Config/Configs.properties");
			pro.load(ip);
			ip.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	public void installation() {
		String browserName = pro.getProperty("Browser");
		if(browserName.equals("chrome")) {
			System.setProperty("webdriver.chrome.driver", "./drivers/chromedriver.exe");
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--remote-allow-origins=*");
		   driver = new ChromeDriver(options);
			
			
			//driver=new ChromeDriver();
//			System.setProperty("webdriver.driver.chrome", "C:\\Users\\varsh\\eclipse-workspace\\AutomationDemo\\Chrome");
//			driver = new ChromeDriver();
			System.out.println("chrome is open");
		}else {
			System.out.println("chrome is not open");
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(pro.getProperty("URL"));
        System.out.println(driver.getClass());
	}
	
 public void teardown() {
	 driver.close();
	 System.out.println("chrome is close");
 }
}
