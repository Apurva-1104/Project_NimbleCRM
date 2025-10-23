package com.nimble.crm.objectrepositoryutility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * This class is used to get the Reports Page Elements.
 * 
 * @author Apurva
 */
public class ReportsPage {

	WebDriver driver;

	public ReportsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[@class='btn btn-blue __with-icon-left add-report-btn __thick']")
	private WebElement addReportBtn;

	@FindBy(xpath = "//div[text()='Deal progress']")
	private WebElement option;

	@FindBy(xpath = "//div[text()='Deal progress' and @class='chart-container-header-title']")
	private WebElement chartHeader;

	public WebElement getAddReportBtn() {
		return addReportBtn;
	}

	public WebElement getOption() {
		return option;
	}

	public WebElement getChartheader() {
		return chartHeader;
	}

}
