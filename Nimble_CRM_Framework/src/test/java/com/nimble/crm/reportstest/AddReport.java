package com.nimble.crm.reportstest;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.ReportsPage;

/**
 * This class is used to Add the Report.
 * 
 * @author Apurva
 */
public class AddReport extends BaseClass {

	@Test(groups = "SmokeTest")
	public void addingReport() {
		HomePage hpage = new HomePage(driver);
		hpage.getReportsPage().click();

		/* Add Report */
		ReportsPage report = new ReportsPage(driver);
		WebElement addReport = report.getAddReportBtn();
		wutility.waitForTheElementToLoad(driver, addReport);
		addReport.click();
		WebElement option = report.getOption();
		option.click();
		Reporter.log("====Report Added Successfully====", true);

		/* Verifying the addition of Report */
		//String option = report.getOption().getText();
		String title= option.getText();
		String header = report.getChartheader().getText();
		Assert.assertEquals(header, title, "Report is not Verified");
		Reporter.log("====Report is Verified Successfully====", true);

	}
}
