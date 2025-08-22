package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver) {
		super(driver);
	}


	@FindBy(xpath ="//a[@id='ui-id-2']")
	WebElement requestQuotationOpt;

	public void clickrequestQuotationOpt() {
		requestQuotationOpt.click();
	}
}	