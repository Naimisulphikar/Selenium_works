package test_pkg;

import java.io.IOException;

import org.testng.annotations.Test;

import base_pkg.Base_class;
import page_pkg.Cart_page;
import page_pkg.Home_page;
import page_pkg.Swag_login;

public class Cart_Test extends Base_class
{
	@Test(priority=1)
	public void setvalue()
	{
		obj.login("standard_user","secret_sauce");
		homeobj.drop();
		homeobj.addtocart();
		homeobj.cart();

	}

	@Test(priority=2)
	public void checkout() throws IOException
	{
		
		cartobj.check();	
		cartobj.form("Naimi","Sulphikar","691307");
		 cartobj.screeshot();
	}
	
}
