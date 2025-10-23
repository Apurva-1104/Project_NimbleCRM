package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.nimble.crm.generic.webdriverutility.WebdriverUtility;

/**
 * This class is used to get the Elements of Deals Pipeline Page.
 * 
 * @author Apurva
 */
public class DealsPipelinePage {

	WebDriver driver;

	public DealsPipelinePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@class='btn btn-whiteblue']")
	private WebElement dealPipelinBtn;

	@FindBy(xpath = "//button[@class='btn btn-whiteblue' and text()='Create from Scratch']")
	private WebElement createBtn;

	@FindBy(xpath = "//input[@aria-label='Pipeline Name']")
	private WebElement pipelineName;

	@FindBy(xpath = "//button[text()='Modify Stages']")
	private WebElement modifyStageBtn;

	@FindBy(xpath = "//div[@class='add-stage-here-btn']")
	private WebElement addStageBtn;

	@FindBy(xpath = "//input[@aria-label='Stage Name']")
	private WebElement stageName;

	@FindBy(xpath = "//button[text()='Save Stage']")
	private WebElement saveBtn;

	@FindBy(xpath = "//div[@class='save-pipeline-btn-wrapper']")
	private WebElement createPipelinBtn;

	public WebElement getDealPipelinBtn() {
		return dealPipelinBtn;
	}

	public WebElement getCreateBtn() {
		return createBtn;
	}

	public WebElement getPipelineName() {
		return pipelineName;
	}

	public WebElement getModifyStageBtn() {
		return modifyStageBtn;
	}

	public WebElement getAddStageBtn() {
		return addStageBtn;
	}

	public WebElement getStageName() {
		return stageName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	public WebElement getCreatePipelinBtn() {
		return createPipelinBtn;
	}

	/**
	 * This method is used to create the Deal Pipeline.
	 * 
	 * @param pname
	 * @param sname
	 */
	public void createDealPipeline(String pname, String sname) {
		WebdriverUtility wutility = new WebdriverUtility();
		dealPipelinBtn.click();
		createBtn.click();
		pipelineName.sendKeys(pname);
		wutility.clickAction(driver, createPipelinBtn);
		wutility.waitForElementPresent(driver, modifyStageBtn);
		//wutility.clickAction(driver, modifyStageBtn);
		modifyStageBtn.click();
		wutility.waitForTheElementToLoad(driver, addStageBtn);
		wutility.clickAction(driver, addStageBtn);
		stageName.sendKeys(sname);
		saveBtn.click();
	}
}
