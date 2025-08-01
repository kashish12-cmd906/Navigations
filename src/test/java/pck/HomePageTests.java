package pck;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HomePageTests {
	WebDriver driver;
	PageHome home;//Page object reference
	
	@BeforeClass
	public void start() {
		System.setProperty("webdriver.chrome.driver", ".//Driver/chromedriver.exe");
		
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		home = new PageHome(driver);//Pass driver to page object
		
	}
	
	@Test
	
	public void homePageTest() {
		home.validateHomePage();//Call method from Page class
		
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
	

}
