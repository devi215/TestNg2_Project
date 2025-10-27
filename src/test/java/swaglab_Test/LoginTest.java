package swaglab_Test;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import swaglab_Pages.LoginPage;

public class LoginTest  extends BaseClass {
	@Test
	public void LoginSuccessTest() {
		
	LoginPage lp=new LoginPage();
	lp.LoginFunction("standard_user","secret_sauce");
	WebElement ProductTitle=driver.findElement(By.className("title"));
	Assert.assertEquals(ProductTitle.getText(),"Products");
	}
	@Test
	public void LoginFailureTest() {
		LoginPage lp=new LoginPage();
		lp.LoginFunction("standard_user","secret_test");
		WebElement ErrorMsg=driver.findElement(By.tagName("h3"));
		Assert.assertEquals(ErrorMsg.getText(),"Epic sadface: Username and password do not match any user in this service");
		
		
	}
	@Test
	public void LockedOutUser() {
		LoginPage lp=new LoginPage();
		lp.LoginFunction("locked_out_user","secret_sauce");
		WebElement ErrorMsg=driver.findElement(By.tagName("h3"));
		Assert.assertEquals(ErrorMsg.getText(),"Epic sadface: Sorry, this user has been locked out.");
		
		
		
	}
}
