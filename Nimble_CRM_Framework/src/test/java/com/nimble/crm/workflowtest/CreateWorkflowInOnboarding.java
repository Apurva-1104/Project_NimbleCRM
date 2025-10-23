package com.nimble.crm.workflowtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.OnboardingPage;
import com.nimble.crm.objectrepositoryutility.WorkflowsInfoPage;

/**
 * This class is used to Create the Workflow in Onboarding Module.
 * 
 * @author Apurva
 */
public class CreateWorkflowInOnboarding extends BaseClass {

	@Test(groups = "IntegrationTest")
	public void creatingWorkflow() throws EncryptedDocumentException, IOException, InterruptedException {
		HomePage hpage = new HomePage(driver);
		hpage.getOnboardingPage().click();

		/* Creating Workflow in Onboarding Page */
		String wname = eutility.getDataFromExcel("Workflows", 1, 2) + jutility.getRandomNumber();
		OnboardingPage opage = new OnboardingPage(driver);
		opage.createWorkflow(wname);
		Reporter.log("====Workflow is Created Successfully====", true);

		/* Verifying Workflow Creation */
		hpage.getWorkflowsPage().click();
		WorkflowsInfoPage info = new WorkflowsInfoPage(driver);
		String header = info.getWorkflowHeader().getText();
		Assert.assertEquals(header, wname, "Workflow is not Verified.");
		Reporter.log("====Workflow is Verified Successfully====", true);
	}
}
