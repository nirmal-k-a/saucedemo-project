package testpackage;


import static org.testng.Assert.assertSame;

import org.openqa.selenium.Keys;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import basicpackage.BaseClass;
import pagepackage.InventoryPage;
import pagepackage.LoginPage;

public class LoginTest extends BaseClass {
@Test 
public void logintests() {
	LoginPage ob = new LoginPage(driver);
	ob.setValues("standard_user","secret_sauce");			
	//driver.navigate().back();
	//String currentUrl = driver.getCurrentUrl();
	//Assert.assertTrue(currentUrl.contains("https://www.saucedemo.com/inventory.html"),"login failed" );
	Actions actions = new Actions(driver);
	actions.sendKeys(Keys.ESCAPE).perform();
	
	InventoryPage inv=new InventoryPage(driver);
	String titleText = inv.getPageTitleText();
	System.out.println(titleText);
	
	Assert.assertTrue(inv.isProductsTitleDispayed(),"no title");
	
	
}
}
