package test_pkg;

import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import base_pkg.Base_class;
import page_pkg.Cart_page;
import page_pkg.Home_page;

public class Home_Test extends Base_class	//extends base class
{

	
	@Test(priority=1)
	public void calls()
	{
		obj.login("standard_user","secret_sauce");
		
	}
	@Test(priority=2)
		public void titleverification()
		{
			String Expected_Title="Swag Labs";
			String Actual_Title=driver.getTitle();
			
			if(Expected_Title.equals(Actual_Title))
			{
				System.out.println("Success");
			}
			else
			{
				System.out.println("Failed");

			}
		}
		@Test(priority=3)
		public void dropdown() throws Exception
		{
		//Home_page ob=new Home_page(driver);
			homeobj.drop();
			Thread.sleep(2000);
		}
			
		@Test(priority=4)
		public void addcart() throws Exception
		{
		//	Home_page ob=new Home_page(driver);
			homeobj.addtocart();
			Thread.sleep(3000);

			homeobj.cart();
			
			cartobj.check();
			cartobj.form("Naimi","Sulphikar","675434");
			cartobj.screeshot();
		}
		
		
}
			
	
	
	
	
	
	
	
	
	//@test(priority=1),method for title verification
	//@test(priority=2),method for drop down
	//@test(priority=3),method for add to cart 
	
