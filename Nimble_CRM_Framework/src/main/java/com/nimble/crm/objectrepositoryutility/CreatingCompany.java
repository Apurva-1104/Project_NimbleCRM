package com.nimble.crm.objectrepositoryutility;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * This class is used to get the Elements to Create the Company.
 * 
 * @author Apurva
 */
public class CreatingCompany {

	WebDriver driver;

	public CreatingCompany(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@aria-label='Company Name']")
	private WebElement companyName;

	@FindBy(xpath = "//div[@class='btn btn-whiteblue __with-icon-left']")
	private WebElement addToWorkflowBtn;

	@FindBy(xpath = "//div[text()='Save']")
	private WebElement saveBtn;

	@FindBy(xpath = "//label[text()='Select Workflow']/..//div[@class='styles-module__selectWrapper__9-U8V']")
	private WebElement workflow;

	public WebElement getCompanyName() {
		return companyName;
	}

	public WebElement getAddToWorkflowBtn() {
		return addToWorkflowBtn;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getWorkflow() {
		return workflow;
	}

	/**
	 * This method is used to Create the Company.
	 * 
	 * @param company
	 * @param value
	 */
	public void createCompany(String company, String value) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(companyName));
		companyName.clear();
		companyName.sendKeys(company);
		addToWorkflowBtn.click();
		saveBtn.click();
	}
}
