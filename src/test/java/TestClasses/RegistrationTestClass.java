package TestClasses;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageObjectModel.InsuranceLoginPage;
import PageObjectModel.InsuranceRegisterPage;
import PageObjectModel.LandingPage;
import Utils.DataProviders;
import Utils.ExcelUtils;

public class RegistrationTestClass extends BaseClass {
	

	

	@Test(dataProvider = "registerData", dataProviderClass = DataProviders.class,groups={"sanity"})
	public void registerUserTest(String title, String fname, String lname, String phone, String year, 
			String month, String day, String licenceType, String licencePeriod, 
			String occupation, String street, String city, String county, 
			String postcode, String email, String password) {
		//Landing to Landing page
		
		InsuranceLoginPage lnPage = new InsuranceLoginPage(driver);
		lnPage.clickRegisterBtn();
		
		//Filling the registered details
		InsuranceRegisterPage registerPage = new InsuranceRegisterPage(driver);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.titleContains("Insurance Broker System - Register"));
		registerPage.registerUser(title, fname, lname, phone, year, month, day, 
				licenceType, licencePeriod, occupation, 
				street, city, county, postcode, email, password);
		log.info("All the registered details are entered");
	}
	

}


