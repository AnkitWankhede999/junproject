package UtilityLayer;

import org.openqa.selenium.WebElement;

import BaseLayer.BaseClass;

public class UtilsClass extends BaseClass {
	
	
	public static void click(WebElement wb)
	{
		if(wb.isDisplayed()&& wb.isEnabled());
		{
			wb.click();
		}
	}
	public static void sendKey(WebElement wb, String value)
	{
		if(wb.isDisplayed()&&wb.isEnabled());
		{
			wb.sendKeys(value);
		}
	}
	

}
