package com.nimble.crm.objectrepositoryutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Elements to Create the Contact.
 * 
 * @author Apurva
 */
public class CreatingContact {

	WebDriver driver;

	public CreatingContact(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@aria-label='First Name']")
	private WebElement firstNameField;

	@FindBy(xpath = "//button[contains(text(),'Add Company')]")
	private WebElement companyField;

	@FindBy(xpath = "//div[text()='Save']")
	private WebElement saveBtn;

	public WebElement getFirstNameField() {
		return firstNameField;
	}

	public WebElement getCompanyField() {
		return companyField;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	/**
	 * This method is used to Create the Contact.
	 * 
	 * @param name
	 * @param company
	 * @throws Throwable
	 * @throws IOException
	 */
	public void createContact(String name, String company) throws Throwable, IOException {
		firstNameField.sendKeys(name);
		companyField.sendKeys(company);
		saveBtn.click();
	}
}
