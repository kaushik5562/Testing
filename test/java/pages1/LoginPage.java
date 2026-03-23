package pages1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	protected WebDriver dr;
	private By uid = By.name("username"); //object
	private By pwd = By.name("password"); //object
	
	public LoginPage(WebDriver dr) {
		this.dr=dr;
	}
	
	
	public void enterUserName(String username) {
		dr.findElement(uid).sendKeys(username);
	}
	
	public void enterPassword(String password)
	{
		 dr.findElement(pwd).sendKeys(password);
	}
	
	

}
