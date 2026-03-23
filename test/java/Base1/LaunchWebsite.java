package Base1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LaunchWebsite {
	protected WebDriver dr;
	@BeforeMethod
	  public void setUp() {
		  dr= new ChromeDriver();
		  dr.get("https://practice.expandtesting.com/login");
		  dr.manage().window().maximize();
	  }
	 
	  @AfterMethod
	  public void tearDown() {
		  dr.quit();
	  }
}