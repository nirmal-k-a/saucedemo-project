package pagepackage;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;
	
	@FindBy(id="user-name")
	WebElement username;
	
	@FindBy(id="password")
	WebElement password;
	
	@FindBy(id="login-button")
	WebElement loginBtn;

	public LoginPage(WebDriver driver) {
		
		 this.driver = driver;
		 PageFactory.initElements(driver,this);
	}
	
public void setValues(String standard_user,String secret_sauce ) {
	
	username.sendKeys(standard_user);
	password.sendKeys(secret_sauce);
	loginBtn.click();
	
	//Actions actions = new Actions(driver);
	//actions.sendKeys(Keys.ESCAPE).perform();
	
	
}
	
	//public void login() {
	//loginBtn.click();
	
}


