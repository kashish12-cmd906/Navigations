package pck;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PageHome {

	WebDriver driver;

//Define locators once
By homeTab = By.xpath("//*[@id=\"menu\"]/ul/li[1]/a");
By headingText = By.xpath("//*[@id=\"left_content\"]/h2");

public PageHome(WebDriver driver) {
	this.driver = driver;
	
	
	
}


public void validateHomePage() {
	driver.get("https://sifysolutions.in/");
	driver.findElement(homeTab).click();
	
	String actualText = "Welcome to Sify Solutions";
	String expectedText = driver.findElement(headingText).getText();
	
	Assert.assertEquals(expectedText, actualText);
	
}


}

