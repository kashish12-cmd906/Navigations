package pck;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class RegressionTestsUI {
	WebDriver driver;
	PageHome home;
	PageAboutUs about;//Page object reference
	
	@BeforeClass
	public void start() {
		System.setProperty("webdriver.chrome.driver", ".//Driver/chromedriver.exe");
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		home = new PageHome(driver);//Pass driver to page object
		about = new PageAboutUs(driver);
	}
	
	@Test
	
	public void homePageTest() {
		home.validateHomePage();
		about.validateAboutUsPage();//Call method from Page class
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	

}
