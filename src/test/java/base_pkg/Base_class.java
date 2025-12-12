package base_pkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import page_pkg.Cart_page;
import page_pkg.Home_page;
import page_pkg.Swag_login;

public class Base_class 
{
	public static WebDriver driver;
	public Swag_login obj;
	public Home_page homeobj;
	public Cart_page cartobj;
	
	@BeforeClass 
	public void setup()
	{
		ChromeOptions options =new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	
	@BeforeMethod
	public void objmethod()
	{
		 obj=new Swag_login(driver);
		 homeobj=new Home_page(driver);
		 cartobj=new Cart_page(driver);
		 
	}
}
