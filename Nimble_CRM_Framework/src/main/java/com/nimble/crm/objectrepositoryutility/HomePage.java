package com.nimble.crm.objectrepositoryutility;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.nimble.crm.generic.webdriverutility.WebdriverUtility;

/**
 * This class is used to get the Elements of Home or Dashboard or Today Page.
 * 
 * @author Apurva
 */
public class HomePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@title='Onboarding']")
	private WebElement onboardingPage;

	@FindBy(xpath = "//a[@title='Today']")
	private WebElement todayPage;

	@FindBy(xpath = "//a[@title='Contacts']")
	private WebElement contactPage;

	@FindBy(xpath = "//a[@title='Workflows']")
	private WebElement workflowsPage;

	@FindBy(xpath = "//a[@title='Outbound']")
	private WebElement outboundPage;

	@FindBy(xpath = "//a[@title='Activities']")
	private WebElement activitiesPage;

	@FindBy(xpath = "//a[@title='Deals']")
	private WebElement dealsPage;

	@FindBy(xpath = "//a[@title='Reports']")
	private WebElement reportsPage;

	@FindBy(xpath = "//a[@title='Settings']")
	private WebElement settingsPage;

	@FindBy(xpath = "//div[@class='avatar avatar-s __color-4']")
	private WebElement profile;

	@FindBy(xpath = "//span[text()='Sign out']")
	private WebElement signOut;

	@FindBy(xpath = "//div[@class='page-today-details-userinfo-title']")
	private WebElement company;

	@FindBy(xpath = "//div[text()='Events']")
	private WebElement event;

	@FindBy(xpath = "//button[text()='Create Event']")
	private WebElement createEvent;

	@FindBy(xpath = "//input[@aria-label='Title']")
	private WebElement eventTitle;

	@FindBy(xpath = "//div[@class='form-field form-field-deals']")
	private WebElement dealsField;

	@FindBy(xpath = "//div[@id='react-select-3-option-0']")
	private WebElement dealName;

	@FindBy(xpath = "//label[text()='From']/..//div[text()='Today']")
	private WebElement fromDate;

	@FindBy(xpath = "//div[@class='form-field form-field-emails']")
	private WebElement attendees;

	@FindBy(xpath = "//div[@id='react-select-21-option-0']")
	private WebElement attendeesName;

	@FindBy(xpath = "//button[text()='Save']")
	private WebElement saveBtn;

	@FindBy(xpath = "//input[@placeholder='Search contacts']")
	private WebElement searchField;

	@FindBy(xpath = "//div[text()='contacts']")
	private WebElement searchContact;

	public WebElement getOnboardingPage() {
		return onboardingPage;
	}

	public WebElement getTodayPage() {
		return todayPage;
	}

	public WebElement getContactPage() {
		return contactPage;
	}

	public WebElement getWorkflowsPage() {
		return workflowsPage;
	}

	public WebElement getOutboundPage() {
		return outboundPage;
	}

	public WebElement getActivitiesPage() {
		return activitiesPage;
	}

	public WebElement getDealsPage() {
		return dealsPage;
	}

	public WebElement getReportsPage() {
		return reportsPage;
	}

	public WebElement getSettingsPage() {
		return settingsPage;
	}

	public WebElement getProfile() {
		return profile;
	}

	public WebElement getSignOut() {
		return signOut;
	}

	public WebElement getCompany() {
		return company;
	}

	public WebElement getEvent() {
		return event;
	}

	public WebElement getCreateEvent() {
		return createEvent;
	}

	public WebElement getEventTitle() {
		return eventTitle;
	}

	public WebElement getDealsField() {
		return dealsField;
	}

	public WebElement getDealName() {
		return dealName;
	}

	public WebElement getFromDate() {
		return fromDate;
	}

	public WebElement getAttendees() {
		return attendees;
	}

	public WebElement getAttendeesName() {
		return attendeesName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getSearchField() {
		return searchField;
	}

	public WebElement getSearchContact() {
		return searchContact;
	}

	/**
	 * This method is used to create the Event in Today or Home or Dasboard.
	 * 
	 * @param title
	 * @param deal
	 * @param name
	 * @throws InterruptedException
	 * @throws IOException
	 * @throws EncryptedDocumentException
	 */
	public void createEvent(String title, String deal, String name)
			throws InterruptedException, EncryptedDocumentException, IOException {
		WebdriverUtility wutility = new WebdriverUtility();
		Actions action = new Actions(driver);
		action.scrollToElement(createEvent).perform();
		wutility.clickAction(driver, createEvent);
		eventTitle.sendKeys(title);
		wutility.waitForTheElementToLoad(driver, dealsField);
		wutility.clickAction(driver, dealsField);
		action.sendKeys(dealsField, deal).perform();
		wutility.waitForTheElementToLoad(driver, dealName);
		wutility.clickAction(driver, dealName);
		wutility.clickAction(driver, saveBtn);
	}

}
