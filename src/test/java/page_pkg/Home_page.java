package page_pkg;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Home_page 
{
WebDriver driver;
@FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select/option[3]")WebElement dropdown;
@FindBy(xpath="//*[@id=\"add-to-cart-test.allthethings()-t-shirt-(red)\"]")WebElement addcart;
@FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement carticon;

	

public Home_page(WebDriver driver) 
	{
		
		this.driver=driver;//this value is assigned to the instance variable
		PageFactory.initElements(driver, this);

	}


	public String url_validation()
	{
			return(driver.getCurrentUrl());		

		}//to click the OK button

	
		
	public void drop()
	{
		dropdown.click();
		System.out.println("Dropdown button clicked");

	}
	
	public void addtocart()
	{
	addcart.click();
	System.out.println("item added to cart");

	}
	
	public void cart()
	{
		carticon.click();
		System.out.println(" cart button is clicked");

	}
	
	//handle drop down
	//addto cart
	//cart icon click 
}
