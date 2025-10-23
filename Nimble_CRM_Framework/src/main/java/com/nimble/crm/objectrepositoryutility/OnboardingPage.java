package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Elements of Onboarding Page.
 * 
 * @author Apurva
 */
public class OnboardingPage {

	WebDriver driver;

	public OnboardingPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//span[text()='Add New Workflow']")
	private WebElement addNewWorkflowBtn;

	@FindBy(xpath = "//button[text()='Create from Scratch']")
	private WebElement createFromScratchBtn;

	@FindBy(xpath = "//input[@aria-label='Workflow Name']")
	private WebElement workflowName;

	@FindBy(xpath = "//button[text()='Create Workflow']")
	private WebElement createWorkflowBtn;

	public WebElement getAddNewWorkflowBtn() {
		return addNewWorkflowBtn;
	}

	public WebElement getCreateFromScratchBtn() {
		return createFromScratchBtn;
	}

	public WebElement getWorkflowName() {
		return workflowName;
	}

	public WebElement getCreateWorkflowBtn() {
		return createWorkflowBtn;
	}

	/**
	 * This method is used to Create the Workflow.
	 * 
	 * @param wname
	 * @throws InterruptedException
	 */
	public void createWorkflow(String wname) throws InterruptedException {
		addNewWorkflowBtn.click();
		createFromScratchBtn.click();
		workflowName.sendKeys(wname);
		createWorkflowBtn.click();
	}

}
