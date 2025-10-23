package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Elements for Contact Verification Purpose.
 * 
 * @author Apurva
 */
public class ContactInfo {

	WebDriver driver;

	public ContactInfo(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='cpv-contact-card-info-name']")
	private WebElement nameinfo;

	public WebElement getNameinfo() {
		return nameinfo;
	}
}
