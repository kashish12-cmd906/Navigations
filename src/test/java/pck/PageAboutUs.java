package pck;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PageAboutUs {
WebDriver driver;
	
	//Define locators once
	By aboutUsTab = By.xpath("//*[@id=\"menu\"]/ul/li[2]/a");
	By headingText = By.xpath("//*[@id=\"full\"]/h2");
	
	public PageAboutUs(WebDriver driver) {
		this.driver = driver;
		
		
		
	}
	
	
	public void validateAboutUsPage() {
		driver.get("https://sifysolutions.in/");
		driver.findElement(aboutUsTab).click();
		
		String actualText = "About Us";
		String expectedText = driver.findElement(headingText).getText();
		
		Assert.assertEquals(expectedText, actualText);
		
	}
	

}
