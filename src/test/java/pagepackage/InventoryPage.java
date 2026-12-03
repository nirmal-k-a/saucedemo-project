package pagepackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class InventoryPage {
WebDriver driver;

@FindBy(className ="title")
WebElement pageTitle;

public  InventoryPage(WebDriver driver) {
	    this.driver=driver;
	    PageFactory.initElements(driver, this);
}
public String getPageTitleText() 
{
	return pageTitle.getText();
}

public boolean isProductsTitleDispayed() {
	return pageTitle.isDisplayed() && pageTitle.getText().equals("Products");
	
	
}

			
	


}
