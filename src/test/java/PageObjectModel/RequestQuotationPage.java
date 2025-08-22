package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RequestQuotationPage extends BasePage{
	  // ============== Constructor ==============

    public RequestQuotationPage(WebDriver driver) {
       super(driver);
    }



    // ============== Locators ==============

    @FindBy(id = "quotation_incidents")
    WebElement incidentsTxt;

    @FindBy(id = "quotation_vehicle_attributes_registration")
    WebElement registrationTxt;

    @FindBy(id = "quotation_vehicle_attributes_mileage")
    WebElement mileageTxt;

    @FindBy(id = "quotation_vehicle_attributes_value")
    WebElement vehicleValueTxt;

    @FindBy(id = "quotation_vehicle_attributes_parkinglocation")
    WebElement parkingLocationDropdown;

    @FindBy(id = "quotation_vehicle_attributes_policystart_1i")
    WebElement policyYearDropdown;

    @FindBy(id = "quotation_vehicle_attributes_policystart_2i")
    WebElement policyMonthDropdown;

    @FindBy(id = "quotation_vehicle_attributes_policystart_3i")
    WebElement policyDayDropdown;

    @FindBy(xpath = "//input[@value='Save Quotation']")
    WebElement saveQuotationBtn;

    @FindBy(xpath = "//input[@value='Reset Quotation']")
    WebElement resetQuotationBtn;
    
    @FindBy(xpath = "//input[@value='Calculate Premium']")
    WebElement calculatePremiumBtn;
  
@FindBy(xpath ="//p[@id='calculatedpremium']")
WebElement premiumText;


  
    // ============== Actions/Methods ==============

    public void enterIncidents(String incident) {
        incidentsTxt.clear();
        incidentsTxt.sendKeys(incident);
    }

    public void enterRegistration(String registration) {
        registrationTxt.clear();
        registrationTxt.sendKeys(registration);
    }

    public void enterMileage(String mileage) {
        mileageTxt.clear();
        mileageTxt.sendKeys(mileage);
    }

    public void enterVehicleValue(String value) {
        vehicleValueTxt.clear();
        vehicleValueTxt.sendKeys(value);
    }

    public void selectParkingLocation(String location) {
        new Select(parkingLocationDropdown).selectByVisibleText(location);
    }

    public void selectPolicyStartDate(String year, String month, String day) {
        new Select(policyYearDropdown).selectByVisibleText(year);
        new Select(policyMonthDropdown).selectByVisibleText(month);
        new Select(policyDayDropdown).selectByVisibleText(day);
    }

    public void clickSaveQuotation() {
        saveQuotationBtn.click();
    }

    public void clickResetQuotation() {
        resetQuotationBtn.click();
    }
    public void clickCalculatePremiumBtn() {
    	calculatePremiumBtn.click();
    }
    
    public String getPremiumText() {
    	return premiumText.getText();
    }
    
}
