package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.nimble.crm.generic.fileutility.PropertiesFileUtility;

/**
 * This class is used to get the Login Page Elements.
 * 
 * @author Apurva
 */
public class LoginPage {

	WebDriver driver;
	PropertiesFileUtility pfile = new PropertiesFileUtility();

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@aria-label='Email']")
	private WebElement emailField;

	@FindBy(xpath = "//input[@aria-label='Password']")
	private WebElement passwordField;

	@FindBy(xpath = "//button[text()='Sign in']")
	private WebElement signinBtn;

	public WebElement getEmailField() {
		return emailField;
	}

	public WebElement getPasswordField() {
		return passwordField;
	}

	public WebElement getSigninBtn() {
		return signinBtn;
	}

	/**
	 * This method is used to Login to the Application.
	 * 
	 * @param email
	 * @param password
	 * @throws Throwable
	 */
	public void loginToApplication(String email, String password) throws Throwable {
		emailField.sendKeys(email);
		passwordField.sendKeys(password);
		signinBtn.click();
	}
}
