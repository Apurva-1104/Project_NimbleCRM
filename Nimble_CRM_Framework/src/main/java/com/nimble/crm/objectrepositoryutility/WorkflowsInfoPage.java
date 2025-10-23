package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Workflow Page Header.
 * 
 * @author Apurva
 */
public class WorkflowsInfoPage {

	WebDriver driver;

	public WorkflowsInfoPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//h2[@class='header-pipeline-name-label']")
	private WebElement workflowHeader;

	public WebElement getWorkflowHeader() {
		return workflowHeader;
	}

}
