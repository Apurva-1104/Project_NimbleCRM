package com.nimble.crm.contacttest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.CompanyInfoPage;
import com.nimble.crm.objectrepositoryutility.ContactsPage;
import com.nimble.crm.objectrepositoryutility.CreatingCompany;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.WorkflowPage;
import com.nimble.crm.objectrepositoryutility.WorkflowsInfoPage;

/**
 * This class is used to Create Company with Workflow.
 * 
 * @author Apurva
 */
public class CreateCompanyWithWorkflow extends BaseClass {

	@Test(groups = "SystemTest")
	public void createCompanyWithWorkflow() throws EncryptedDocumentException, IOException {
		HomePage hpage = new HomePage(driver);
		hpage.getWorkflowsPage().click();

		/* Create Workflows */
		String wname = eutility.getDataFromExcel("Company", 1, 2) + jutility.getRandomNumber();
		WorkflowPage wpage = new WorkflowPage(driver);
		wpage.createWorkflow(wname);
		Reporter.log("====Workflow is Created Successfully====", true);

		/* Verify Worflow */
		hpage.getWorkflowsPage().click();
		WorkflowsInfoPage info = new WorkflowsInfoPage(driver);
		String header = info.getWorkflowHeader().getText();
		Assert.assertEquals(header, wname, "Workflow is not Verified");
		Reporter.log("====Workflow is Verified Successfully====", true);

		/* Create Company */
		hpage.getContactPage().click();
		ContactsPage cpage = new ContactsPage(driver);
		WebElement companyBtn = cpage.getAddcompanybtn();
		wutility.waitForTheElementToLoad(driver, companyBtn);
		//wutility.clickAction(driver, companyBtn);
		companyBtn.click();
		String company = eutility.getDataFromExcel("Company", 1, 4);
		CreatingCompany create = new CreatingCompany(driver);
		create.createCompany(company, wname);
		Reporter.log("====Company is Created Successfully====", true);

		/* Verify Company */
		CompanyInfoPage cInfo = new CompanyInfoPage(driver);
		String companyHeader = cInfo.getCompanyHeader().getText();
		Assert.assertEquals(companyHeader, company, "Company is not Verified");
		Reporter.log("====Company is Verified Successfully====", true);

	}
}
