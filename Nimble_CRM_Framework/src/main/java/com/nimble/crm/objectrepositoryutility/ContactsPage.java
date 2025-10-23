package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Elements of Contacts Page.
 * 
 * @author Apurva
 */
public class ContactsPage {

	WebDriver driver;

	public ContactsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='ico ico-add-contact']")
	private WebElement addpersonbtn;

	@FindBy(xpath = "//button[contains(text(),'Add Company')]")
	private WebElement addcompanybtn;

	public WebElement getAddpersonbtn() {
		return addpersonbtn;
	}

	public WebElement getAddcompanybtn() {
		return addcompanybtn;
	}

}
