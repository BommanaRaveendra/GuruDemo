package TestClasses;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.*;

import org.testng.annotations.Parameters;

import PageObjectModel.LandingPage;
public class BaseClass {
	public static WebDriver driver;
	public static Logger log;
	public Properties prop = new Properties();

	@BeforeTest(groups= {"sanity"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException {
		ChromeOptions options = new ChromeOptions();


		// Disable popups and ads
		options.addArguments("--disable-popup-blocking");
		options.addArguments("--disable-notifications");
		// options.addArguments("--blink-settings=imagesEnabled=false"); // disables images/ads

		EdgeOptions options1 = new EdgeOptions();
		options1.addArguments("--disable-popup-blocking");
		options1.addArguments("--disable-notifications");
		
		log =LogManager.getLogger(this.getClass());
		String path ="C:\\Users\\HOME\\eclipse-workspace\\GuruDemo\\src\\test\\resources\\Config.properties";
		FileInputStream fis = new FileInputStream(path);
		prop.load(fis);
		
		//in remote
		if(prop.getProperty("execution_env").equalsIgnoreCase("remote")){
			DesiredCapabilities cap = new DesiredCapabilities();
			//os
			if(os.equalsIgnoreCase("Windows"))
			{
				cap.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				cap.setPlatform(Platform.LINUX);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				cap.setPlatform(Platform.MAC);
			}
			else 
			{
				System.out.println("invalid browser");
				return;
			}
			//browser
			switch(br.toLowerCase()) {
			case "chrome": cap.setBrowserName("chrome");break;
			case "edge": cap.setBrowserName("MicrosoftEdge");break;
			default: System.out.println("invalid browser");
			}
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"),cap);

		}
		
		
//in local
		if(prop.getProperty("execution_env").equalsIgnoreCase("local")){

			switch(br.toLowerCase()) {
			case "chrome": driver = new ChromeDriver();break;
			case "edge": driver = new EdgeDriver();break;
			default: System.out.print("invalid browser");return;
			}

		}
		driver.get(prop.getProperty("url"));



		driver.manage().window().maximize();
		LandingPage landPage = new LandingPage(driver);
		landPage.clickInsuranceProjectOpt();

	}
	@AfterTest
	public void teardown() throws InterruptedException {

		driver.quit();

	}
	public String captureScreen(String tname) throws IOException {

		String timeStamp= new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs (OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname+"_" + timeStamp+".png";
		File targetFile =new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return  targetFilePath;
	}



}
