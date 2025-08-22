package TestClasses;

import org.testng.annotations.Test;

import PageObjectModel.InsuranceLoginPage;
import Utils.DataProviders;

public class LoginTestClass extends BaseClass {
	@Test(dataProvider = "loginData", dataProviderClass = DataProviders.class,groups={"sanity","data driven"})
	public void loginUserTest(String email,String password) {
		InsuranceLoginPage loginPage = new InsuranceLoginPage(driver);
		loginPage.loginUser(email, password);
		log.info("username and password are entered");
	}
	
}
