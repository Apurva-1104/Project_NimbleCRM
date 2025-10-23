package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.nimble.crm.generic.webdriverutility.WebdriverUtility;

/**
 * This class is used to get the Outbound Page Elements.
 * 
 * @author Apurva
 */
public class OutboundPage {

	WebDriver driver;

	public OutboundPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//p[text()='Email Templates']")
	private WebElement emailTemplates;

	@FindBy(xpath = "//div[@class='styles-module__addTemplateButtons__6A0kJ']")
	private WebElement addTemplate;

	@FindBy(xpath = "//p[text()='Sales (5)']")
	private WebElement sales;

	@FindBy(xpath = "//div[@class='styles-module__nameText__M5CQ- typography__text-md-medium__lGFRo typography__truncate__QYRoP' and text()='Re-Engagement']")
	private WebElement reEngagement;

	@FindBy(xpath = "//div[@class='styles-module__nameText__M5CQ- typography__text-md-medium__lGFRo typography__truncate__QYRoP' and text()='Re-Engagement']/../../../..//button[text()='Use Template']")
	private WebElement useTemplateBtn;

	@FindBy(xpath = "//input[@aria-label='Template Name']")
	private WebElement templateName;

	@FindBy(xpath = "//button[text()='Save' and @class='btn btn-blue ']")
	private WebElement saveBtn;

	public WebElement getEmailTemplates() {
		return emailTemplates;
	}

	public WebElement getAddTemplate() {
		return addTemplate;
	}

	public WebElement getSales() {
		return sales;
	}

	public WebElement getReEngagement() {
		return reEngagement;
	}

	public WebElement getUseTemplateBtn() {
		return useTemplateBtn;
	}

	public WebElement getTemplateName() {
		return templateName;
	}

	public WebElement getSaveBtn() {
		return saveBtn;
	}

	/**
	 * This method is used to Create the Template.
	 * 
	 * @param tname
	 */
	public void creatingtemplate(String tname) {
		emailTemplates.click();
		WebdriverUtility wutility = new WebdriverUtility();
		wutility.waitForTheElementToLoad(driver, addTemplate);
		//wutility.clickAction(driver, addTemplate);
	    addTemplate.click();
		sales.click();
		wutility.mouseHoverAction(driver, reEngagement);
		useTemplateBtn.click();
		wutility.waitForTheElementToLoad(driver, templateName);
		templateName.sendKeys(tname);
		wutility.clickAction(driver, saveBtn);
		// saveBtn.click();
	}

}
