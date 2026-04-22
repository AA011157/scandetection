package pages;

import org.openqa.selenium.By;

import utils.DriverFactory;

public class LoginPage {

	public LoginPage() {
		// TODO Auto-generated constructor stub
	}
	public void open() {
	    DriverFactory.getDriver().get(
	        "file:///C:/Users/Aaditi%20Bedarkar/Desktop/capg/codes/projects/M1_practice/scam/scam.html"
	    );
	}
	public void login() {

	    DriverFactory.getDriver().findElement(By.id("username")).sendKeys("admin");
	    DriverFactory.getDriver().findElement(By.id("password")).sendKeys("admin");
	    DriverFactory.getDriver().findElement(By.id("loginBtn")).click();

	    // FIX: handle alert
	    try {
	        DriverFactory.getDriver().switchTo().alert().accept();
	    } catch (Exception e) {}

	    try {
	        Thread.sleep(1000); 
	    } catch (Exception e) {}
	}
}