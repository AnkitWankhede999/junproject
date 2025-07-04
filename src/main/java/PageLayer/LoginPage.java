package PageLayer;

import static UtilityLayer.UtilsClass.*;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;

public class LoginPage extends BaseClass {
	
	@FindBy(name="email")
	private WebElement username;
	
	@FindBy(name="password")
	private WebElement password;
	
	@FindBy(xpath="//div[text()=' Login ']")
	private WebElement loginBtn;
	
	public LoginPage()
	{
		PageFactory.initElements(driver, this);
	}
	public void loginfuctionality(String uname, String pword)
	{
		sendKey(username,uname);
		sendKey(password,pword);
		click(loginBtn);
		
	}
	
	
	
 
}
