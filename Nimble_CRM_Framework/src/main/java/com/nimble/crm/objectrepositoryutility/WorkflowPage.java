package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.nimble.crm.generic.webdriverutility.WebdriverUtility;

/**
 * This class is used to get the Workflow Page Elements.
 * 
 * @author Apurva
 */
public class WorkflowPage {

	WebDriver driver;

	public WorkflowPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[contains(@class,'leads-menu__btn-wrapper')]/descendant::button")
	private WebElement addNewWorkflowBtn;

	@FindBy(xpath = "//div[@class='styles-module__addButtonContainer__9iH9A']")
	private WebElement createFromScratchBtn;

	@FindBy(xpath = "//input[@aria-label='Workflow Name']")
	private WebElement workflowName;

	@FindBy(xpath = "//div[text()='Add Stage']")
	private WebElement addStageBtn;

	@FindBy(xpath = "//input[@aria-label='Stage Name']")
	private WebElement stageName;

	@FindBy(xpath = "//button[text()='Save Stage']")
	private WebElement saveStage;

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

	public WebElement getAddStageBtn() {
		return addStageBtn;
	}

	public WebElement getStageName() {
		return stageName;
	}

	public WebElement getSaveStage() {
		return saveStage;
	}

	public WebElement getCreateWorkflowBtn() {
		return createWorkflowBtn;
	}

	/**
	 * This method is used to create the Workflow.
	 * 
	 * @param wname
	 */
	public void createWorkflow(String wname) {
		WebdriverUtility wutility = new WebdriverUtility();
		wutility.waitForTheElementToLoad(driver, addNewWorkflowBtn);
		wutility.clickAction(driver, addNewWorkflowBtn);
		//addNewWorkflowBtn.click();
		createFromScratchBtn.click();
		workflowName.sendKeys(wname);
		createWorkflowBtn.click();
	}
}
