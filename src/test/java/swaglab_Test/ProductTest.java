package swaglab_Test;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import swaglab_Pages.LoginPage;
import swaglab_Pages.ProductPage;

public class ProductTest extends BaseClass {
	
	@Test
	public void AddToCartTest() {
		
		LoginPage lp=new LoginPage();
		lp.LoginFunction("standard_user","secret_sauce");
		ProductPage pp=new ProductPage();
		pp.AddToCart("Sauce Labs Backpack");
		WebElement Cart=driver.findElement(By.xpath("//span[@data-test='title']"));
		System.out.println(Cart.getText());
		Assert.assertEquals(Cart.getText(), "Products");
		
		
	}
	
	

}
