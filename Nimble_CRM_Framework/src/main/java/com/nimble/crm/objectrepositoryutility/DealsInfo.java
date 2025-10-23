package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get Deals Page Elements for Verification Purpose.
 * 
 * @author Apurva
 */
public class DealsInfo {

	WebDriver driver;

	public DealsInfo(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h3[@class='deals-header__name-label']")
	private WebElement dealPipelinName;

	@FindBy(xpath = "//h3[@class='deal-name-view-label ']")
	private WebElement dealName;

	@FindBy(xpath = "//div[@class='top-summary']/descendant::b")
	private WebElement taskName;

	public WebElement getDealPipelinName() {
		return dealPipelinName;
	}

	public WebElement getDealName() {
		return dealName;
	}

	public WebElement getTaskName() {
		return taskName;
	}

}
