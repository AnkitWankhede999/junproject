package StepDefination;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import BaseLayer.BaseClass;
import PageLayer.LoginPage;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginPageStep extends BaseClass{
	

	@Given("user on cogmento Login page")
	public void user_on_cogmento_login_page() {
		
		initialization();
	    
	}

	@When("user enter the valid username and password and click on login")
	public void user_enter_the_valid_username_and_password_and_click_on_login() {
		LoginPage loginpage=new LoginPage();
		loginpage.loginfuctionality(prop.getProperty("username"),prop.getProperty("password"));
	    
	}
	
	
	@After
	public static void tearDown(Scenario scenario)
	{
		if(scenario.isFailed()) {
			byte[] ts=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
			
			scenario.attach(ts,"image/png", scenario.getName());
		}
			else 
			{
				byte[] ts=((TakesScreenshot)driver).getScreenshotAs(OutputType.BYTES);
				
				scenario.attach(ts,"image/png", scenario.getName());
			}

		}
	}

