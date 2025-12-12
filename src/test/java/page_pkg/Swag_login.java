package page_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Swag_login 
{

		WebDriver driver;

		//obj repository without page factory
		By swaguser=By.id("user-name");
		By swagpass=By.id("password");
		By swaglogin=By.name("login-button");

		//constructor -used to get browser details from the test class
		public Swag_login(WebDriver driver)
		{
			this.driver=driver;//this value is assigned to the instance variable
		}

		public void login(String User,String Pass)
		{
			driver.findElement(swaguser).sendKeys(User);
			driver.findElement(swagpass).sendKeys(Pass);
			driver.findElement(swaglogin).click();
			

		}
		
		public String url_validation()
		{
			return(driver.getCurrentUrl());		
		}
		
		
		
}
