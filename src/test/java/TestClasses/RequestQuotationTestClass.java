package TestClasses;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import PageObjectModel.HomePage;
import PageObjectModel.InsuranceLoginPage;
import PageObjectModel.RequestQuotationPage;
import Utils.DataProviders;

public class RequestQuotationTestClass extends BaseClass{
	
	
	RequestQuotationPage quotationPage;	
	
	@Test(dataProvider = "requestQuotationData", dataProviderClass = DataProviders.class,groups={"sanity","data driven"},dependsOnMethods="loginUserTest")
	public void testRequestQuotationForm(String incidents, String registration, String mileage, String vehicleValue,
			String parkingLocation, String year, String month, String day) {
		
		
//		InsuranceLoginPage lnpage = new InsuranceLoginPage(driver);
//			lnpage.enterEmail("bommana.ravi@gmail.com");
//			lnpage.enterPassword("Ravi@123");
//			lnpage.clickLogInBtn();
	
		
		HomePage hmPage = new HomePage(driver);
		hmPage.clickrequestQuotationOpt();
		
		quotationPage = new RequestQuotationPage(driver);
		log.info("entering the details");
		quotationPage.enterIncidents(incidents);
		quotationPage.enterRegistration(registration);
		quotationPage.enterMileage(mileage);
		quotationPage.enterVehicleValue(vehicleValue);
		quotationPage.selectParkingLocation(parkingLocation);
		quotationPage.selectPolicyStartDate(year, month, day);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		List<WebElement> popups = driver.findElements(By.xpath("//div[@class='cb-close']"));
	    if (!popups.isEmpty()) {
	        popups.get(0).click();
	    }
		quotationPage.clickCalculatePremiumBtn();
		String text =quotationPage.getPremiumText();
		log.info("Calculated premium is "+text);
		System.out.println(text);
	}
}