package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LandingPage extends BasePage {
	public LandingPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath ="//a[normalize-space()='Insurance Project']")
	WebElement insuranceProjectOpt;
	
	public void clickInsuranceProjectOpt() {
		insuranceProjectOpt.click();
	}

}
