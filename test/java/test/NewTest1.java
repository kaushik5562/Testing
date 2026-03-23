package test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class NewTest1 {
	@Test
	public void f() {
		WebDriver dr = new ChromeDriver();
		dr.get("https://practicetestautomation.com/practice-test-login/");
		WebElement we = dr.findElement(By.id("username"));
		Actions a = new Actions(dr);
		a.moveToElement(we).contextClick().build().perform();
//		a.contextClick(we).build().perform(); // rightclick
		we.sendKeys("abcd");
		a.doubleClick(we).build().perform(); // doubleclick

	}
}
