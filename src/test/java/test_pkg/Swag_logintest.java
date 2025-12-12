package test_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base_pkg.Base_class;
import page_pkg.Swag_login;

public class Swag_logintest extends Base_class
{	
//		@BeforeTest 
//		public void setup()
//		{
//			driver=new ChromeDriver();
	//		driver.get("https://www.saucedemo.com/");
//			driver.manage().window().maximize();
//		}
		@Test(priority=1)
		public void loginvalidation()
		{
			obj.login("standard_user","secret_sauce");
		}
		@Test(priority=2)
		
		public void logincheck()
		{
			String Expct_url="https://www.saucedemo.com/";	//home page
			String Actl_url=obj.url_validation();
			
			if(Expct_url.equals(Actl_url))
			{
				System.out.println("Login Failed");
			}
			else
			{
				System.out.println("Login Success");

			}
		}
	}

