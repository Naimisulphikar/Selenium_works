package page_pkg;

import java.io.File;
import java.io.IOException;
import org.openqa.selenium.io.FileHandler;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cart_page
{
WebDriver driver;
@FindBy(xpath="//*[@id=\"checkout\"]")WebElement checkout;
@FindBy(xpath="//*[@id=\"first-name\"]")WebElement firstname;
@FindBy(xpath="//*[@id=\"last-name\"]")WebElement lastname;
@FindBy(xpath="//*[@id=\"postal-code\"]")WebElement zipcode;
@FindBy(xpath="//*[@id=\"continue\"]")WebElement continu;
@FindBy(xpath="//*[@id=\"finish\"]")WebElement finish;

	public Cart_page(WebDriver driver)
	{
		this.driver=driver;//this value is assigned to the instance variable
		PageFactory.initElements(driver, this);

	}
	
	public void check()
	{
		checkout.click();
		System.out.println("check button clicked");

	}
	
	
	public  void form(String Username,String Password,String Zipcode)
	{
		firstname.sendKeys("FName");
		lastname.sendKeys("LName");
		zipcode.sendKeys("code");
		continu.click();
		finish.click();
		System.out.println("Form submission completed");
	}
	
	
public void screeshot() throws IOException
{
	File s = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	FileHandler.copy(s, new File("C:\\Users\\Lenovo\\Desktop\\SELENIUM WORKS\\Screenshot\\Thankyou.png"));
    System.out.println("Successfully saved");
}
}
//locate and click checkout button
	//form submission and click on continue button
	//locate and click finish button
	//create  a method for screenshot
	

