package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Elements of Deals Page.
 * 
 * @author Apurva
 */
public class DealsPage {

	WebDriver driver;

	public DealsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[text()=' New Deal']")
	private WebElement newDealBtn;

	@FindBy(xpath = "//input[@name='deal-name']")
	private WebElement dealName;

	@FindBy(xpath = "//input[@name='contact-name']")
	private WebElement relatedContact;

	@FindBy(xpath = "//div[@role='menuitem']/descendant::div[@class='avatar-with-name-module__labelWithName__duZEL']")
	private WebElement contact;

	@FindBy(xpath = "//button[text()='Create New Deal']")
	private WebElement createNewDealBtn;

	@FindBy(xpath = "//div[@class='cpv-contact-card-actions-item actions-item']/descendant::div[@data-type='log']")
	private WebElement logActivity;

	@FindBy(xpath = "//input[@aria-label='Task name']")
	private WebElement taskName;

	@FindBy(xpath = "//div[text()='Save']")
	private WebElement saveBtn;

	public WebElement getNewDealBtn() {
		return newDealBtn;
	}

	public WebElement getDealName() {
		return dealName;
	}

	public WebElement getRelatedContact() {
		return relatedContact;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getCreateNewDealBtn() {
		return createNewDealBtn;
	}

	public WebElement getLogActivity() {
		return logActivity;
	}

	public WebElement getTaskName() {
		return taskName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	/**
	 * This method is used to create the Deal.
	 * 
	 * @param dname
	 * @param name
	 */
	public void createDeal(String dname, String name) {
		newDealBtn.click();
		dealName.sendKeys(dname);
		relatedContact.sendKeys(name);
		contact.click();
		createNewDealBtn.click();
	}

	/**
	 * This method is used to create the Activity in Deals Page.
	 * 
	 * @param task
	 */
	public void createActivity(String task) {
		logActivity.click();
		taskName.sendKeys(task);
		saveBtn.click();
	}
}
