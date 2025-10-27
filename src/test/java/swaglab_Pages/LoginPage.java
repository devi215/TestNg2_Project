package swaglab_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import swaglab_Test.BaseClass;

public class LoginPage {
	
	WebDriver driver = BaseClass.driver;
              /////////////   // Locators//////////////////    
    @FindBy(xpath="//input[@id='user-name']")
	WebElement UserName;
	@FindBy(xpath="//input[@id='password']")
	WebElement Password;
	@FindBy(xpath="//input[@id='login-button']")
	WebElement LoginBtn;		
			
	
	
///////////////	Methods/////////////  
	// constructor to initialize all the web elements 
		public LoginPage() {
			
			PageFactory.initElements(driver, this);

		}


	
	
public   void LoginFunction(String Usernameval,String passwordval) {
	UserName.sendKeys(Usernameval);
	Password.sendKeys(passwordval);
	LoginBtn.click();
	
}
}
