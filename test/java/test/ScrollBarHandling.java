package test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class ScrollBarHandling {
	@Test
	public void f() throws InterruptedException {
		WebDriver dr = new ChromeDriver();
		dr.get("https://practice.expandtesting.com/scrollbars");
		JavascriptExecutor j = (JavascriptExecutor) dr;
//		j.executeScript("window.scrollBy(0,500)"); // inside quotes "" is the javascript code..
//		j.executeScript("window.scrollBy(0,200)");
//		Thread.sleep(1000);
//		j.executeScript("window.scrollBy(0,-200)"); // scrolls up (-)

		WebElement link = dr.findElement(By.xpath("//*[@id=\"version\"]/a"));
		j.executeScript("arguments[0].scrollIntoView();", link);
		Thread.sleep(1000);
		link.click();
	}
}

