package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Settings Page Elements.
 * 
 * @author Apurva
 */
public class SettingsPage {

	WebDriver driver;

	public SettingsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[text()='My Account']")
	private WebElement account;

	@FindBy(xpath = "//input[@aria-label='Company']")
	private WebElement companyName;

	@FindBy(xpath = "(//div[@class='styles-module__selectWrapper__9-U8V'])[1]")
	private WebElement industryDropdown;

	@FindBy(xpath = "//button[text()='Save Changes']")
	private WebElement saveChanges;

	public WebElement getAccount() {
		return account;
	}

	public WebElement getCompanyName() {
		return companyName;
	}

	public WebElement getIndustryDropdown() {
		return industryDropdown;
	}

	public WebElement getSaveChanges() {
		return saveChanges;
	}

	/**
	 * This method is used to make the Changes to the Acount.
	 * 
	 * @param company
	 * @param value
	 */
	public void makeChanges(String company, String value) {
		account.click();
		companyName.clear();
		companyName.sendKeys(company);
		industryDropdown.click();
		WebElement option = driver.findElement(By.xpath("//option[text()='"+value+"']"));
		option.click();
		saveChanges.click();
	}

}
