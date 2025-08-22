package Utils;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	@DataProvider(name = "registerData")	    
	public Object[][] getRegisterData() throws IOException {
		String excelPath = "C:\\Users\\HOME\\eclipse-workspace\\GuruDemo\\Data\\registrationdata.xlsx"; 
		return ExcelUtils.getTestData(excelPath, "Sheet1");
	}
	@DataProvider(name = "loginData")	    
	public Object[][] getLoginData() throws IOException {
		String excelPath = "C:\\Users\\HOME\\eclipse-workspace\\GuruDemo\\Data\\registrationdata.xlsx"; 
		return ExcelUtils.getTestData(excelPath, "Sheet2");
	}
	@DataProvider(name = "requestQuotationData")	    
	public Object[][] getRequestQuotationData() throws IOException {
		String excelPath = "C:\\Users\\HOME\\eclipse-workspace\\GuruDemo\\Data\\registrationdata.xlsx"; 
		return ExcelUtils.getTestData(excelPath, "Sheet3");
	}

}
