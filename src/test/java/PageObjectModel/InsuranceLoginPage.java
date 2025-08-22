package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class InsuranceLoginPage extends BasePage {
	public InsuranceLoginPage(WebDriver driver) {
		super(driver);
	}
	

	@FindBy(xpath ="//a[@class='btn btn-default']")
	WebElement registerBtn;
	
	@FindBy(xpath ="//input[@id='email']")
	WebElement txtEmailFld;
	
	@FindBy(xpath ="//input[@id='password']")
	WebElement txtPassFld;
	
	@FindBy(xpath ="//input[@name='submit']")
	WebElement logInBtn;
	
	@FindBy(xpath = "//div[@class=\"cb-close\"]")
	WebElement addClose;
	
	public void clickRegisterBtn() {
		registerBtn.click();
	}
	public void enterEmail(String email) {
		txtEmailFld.sendKeys(email);
	}
	public void enterPassword(String password) {
		txtPassFld.sendKeys(password);
	}
	public void clickLogInBtn() {
		logInBtn.click();
	}
	
	public void loginUser(String email,String password) {
		txtEmailFld.sendKeys(email);
		txtPassFld.sendKeys(password);
		logInBtn.click();
	}
}
