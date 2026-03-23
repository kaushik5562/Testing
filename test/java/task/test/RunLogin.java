package task.test;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import task.base.LaunchWebsite;
import task.pages.LoginPage;


public class RunLogin extends LaunchWebsite {
	 @Test
	  public void run() throws InterruptedException {
		  LoginPage lp = new LoginPage(dr);
		  Thread.sleep(1000);
		  lp.enterFirstName("Kaushik");
		  lp.enterLastName("Kumar");
		  lp.enterEmail("kaushik@gmail.com");
		  lp.enterPassword("123456");
		  Thread.sleep(1000);
		  dr.findElement(By.xpath("//*[@id=\"create_customer\"]/div[7]/input")).click();
		  
		  
	  }
}