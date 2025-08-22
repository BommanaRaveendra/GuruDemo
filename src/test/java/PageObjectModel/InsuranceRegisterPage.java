package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class InsuranceRegisterPage  extends BasePage{
	public InsuranceRegisterPage(WebDriver driver) {
		super(driver);
	}

	    @FindBy(id = "user_title") WebElement titleDropdown;
	    @FindBy(id = "user_firstname") WebElement firstNameTxt;
	    @FindBy(id = "user_surname") WebElement surnameTxt;
	    @FindBy(id = "user_phone") WebElement phoneTxt;
	    @FindBy(id = "user_dateofbirth_1i") WebElement yearDropdown;
	    @FindBy(id = "user_dateofbirth_2i") WebElement monthDropdown;
	    @FindBy(id = "user_dateofbirth_3i") WebElement dayDropdown;
	    @FindBy(id = "licencetype_t") WebElement licenceTypeRadio;
	    @FindBy(id = "licencetype_f") WebElement licenceTypeRadioF;
	    @FindBy(id = "user_licenceperiod") WebElement licencePeriodDropdown;
	    @FindBy(id = "user_occupation_id") WebElement occupationDropdown;
	    @FindBy(id = "user_address_attributes_street") WebElement streetTxt;
	    @FindBy(id = "user_address_attributes_city") WebElement cityTxt;
	    @FindBy(id = "user_address_attributes_county") WebElement countyTxt;
	    @FindBy(id = "user_address_attributes_postcode") WebElement postcodeTxt;
	    @FindBy(id = "user_user_detail_attributes_email") WebElement emailTxt;
	    @FindBy(id = "user_user_detail_attributes_password") WebElement passwordTxt;
	    @FindBy(id = "user_user_detail_attributes_password_confirmation") WebElement confirmPasswordTxt;
	    @FindBy(name = "submit") WebElement submitBtn;

	    public void registerUser(String title, String fname, String lname, String phone, String year, 
	                             String month, String day, String licenceType, String licencePeriod, 
	                             String occupation, String street, String city, String county, 
	                             String postcode, String email, String password) {

	        new Select(titleDropdown).selectByVisibleText(title);
	        firstNameTxt.sendKeys(fname);
	        surnameTxt.sendKeys(lname);
	        phoneTxt.sendKeys(phone);

	        new Select(yearDropdown).selectByVisibleText(year);
	        new Select(monthDropdown).selectByVisibleText(month);
	        new Select(dayDropdown).selectByVisibleText(day);

	        if (licenceType.equalsIgnoreCase("Full")) {
	            licenceTypeRadio.click();
	        } else {
	            licenceTypeRadioF.click();
	        }

            new Select(licencePeriodDropdown).selectByVisibleText(licencePeriod);
	        new Select(occupationDropdown).selectByVisibleText(occupation);

	        streetTxt.sendKeys(street);
	        cityTxt.sendKeys(city);
	        countyTxt.sendKeys(county);
	        postcodeTxt.sendKeys(postcode);
	        emailTxt.sendKeys(email);
	        passwordTxt.sendKeys(password);
	        confirmPasswordTxt.sendKeys(password);

	        submitBtn.click();
	    }
	}








