package com.nimble.crm.baseclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import com.nimble.crm.generic.webdriverutility.UtilityClassObject;
import com.nimble.crm.generic.fileutility.ExcelFileUtility;
import com.nimble.crm.generic.fileutility.PropertiesFileUtility;
import com.nimble.crm.generic.webdriverutility.JavaUtility;
import com.nimble.crm.generic.webdriverutility.WebdriverUtility;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.LoginPage;

/**
 * This Base Class is used for Launching the Browser, Login to the Application,
 * Logout of the Application and Closing the Browser.
 * 
 * @author Apurva
 * 
 */
public class BaseClass {

	/**
	 * Object Creation
	 */
	public WebDriver driver;
	public PropertiesFileUtility pfile = new PropertiesFileUtility();
	public WebdriverUtility wutility = new WebdriverUtility();
	public ExcelFileUtility eutility = new ExcelFileUtility();
	public JavaUtility jutility = new JavaUtility();
	public static WebDriver sdriver = null;

	/**
	 * This method is used to Launch the Browser.
	 * 
	 * @throws Throwable
	 */
	@Parameters ("BROWSER")
	@BeforeClass(groups = { "SmokeTest", "IntegrationTest", "SystemTest" })
	public void launchBrowser(@Optional("Chrome")String browser) throws Throwable {
		Reporter.log("======OPEN THE BROWSER======");
		//String browser = pfile.readDataFromPropertiesFile("Browser");
		String BROWSER = browser;
		if (BROWSER.equals("Chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("Firefox")) {
			driver = new FirefoxDriver();
		} else {
			driver = new EdgeDriver();
		}
		wutility.maximizeBrowser(driver);
		wutility.waitForPageToLoad(driver);
		sdriver = driver;
		UtilityClassObject.setDriver(driver);
	}

	/**
	 * This method is used to Login to the Application.
	 * 
	 * @throws Throwable
	 */
	@Parameters({"URL", "USERNAME", "PASSWROD"})
	@BeforeMethod(groups = { "SmokeTest", "IntegrationTest", "SystemTest" })
	public void loginToTheApplication(@Optional("https://app.nimble.com")String url, @Optional("apurva110497@gmail.com")String username, @Optional("Pqrst@12345")String password) throws Throwable {
		Reporter.log("======LOGIN TO THE APPLICATION======");
		//String url = pfile.readDataFromPropertiesFile("URL");
		String URL = url;
		driver.get(URL);
		LoginPage lpage = new LoginPage(driver);
		//String username = pfile.readDataFromPropertiesFile("Username");
		String USERNAME = username;
		//String password = pfile.readDataFromPropertiesFile("Password");
		String PASSWROD = password;
		lpage.loginToApplication(USERNAME, PASSWROD);
	}

	/**
	 * This method is used to Logout of the Application.
	 */
	@AfterMethod(groups = { "SmokeTest", "IntegrationTest", "SystemTest" })
	public void logoutFromApplication() {
		Reporter.log("======LOGOUT OF THE APPLICATION======");
		HomePage hpage = new HomePage(driver);
		hpage.getProfile().click();
		hpage.getSignOut().click();
	}

	/**
	 * This method is used to Close the Browser.
	 */
	@AfterClass(groups = { "SmokeTest", "IntegrationTest", "SystemTest" })
	public void closeBrowser() {
		Reporter.log("======CLOSE THE BROWSER======");
		driver.quit();
	}
}
