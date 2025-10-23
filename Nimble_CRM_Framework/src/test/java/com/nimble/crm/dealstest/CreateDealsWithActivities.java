package com.nimble.crm.dealstest;

import java.io.IOException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.ContactInfo;
import com.nimble.crm.objectrepositoryutility.ContactsPage;
import com.nimble.crm.objectrepositoryutility.CreatingContact;
import com.nimble.crm.objectrepositoryutility.DealsInfo;
import com.nimble.crm.objectrepositoryutility.DealsPage;
import com.nimble.crm.objectrepositoryutility.DealsPipelinePage;
import com.nimble.crm.objectrepositoryutility.HomePage;

/**
 * This class is used to Create the Deals with Activities.
 * 
 * @author Apurva
 */
public class CreateDealsWithActivities extends BaseClass {

	@Test(groups = "IntegrationTest")
	public void creatingDealsWithActivity() throws Throwable, IOException {
		HomePage hpage = new HomePage(driver);
		hpage.getContactPage().click();

		/* Creating the Contact */
		ContactsPage cpage = new ContactsPage(driver);
		cpage.getAddpersonbtn().click();
		String name = eutility.getDataFromExcel("Contacts", 1, 3) + jutility.getRandomNumber();
		String company = eutility.getDataFromExcel("Contacts", 1, 2);
		CreatingContact create = new CreatingContact(driver);
		create.createContact(name, company);
		Reporter.log("====Contact is Created Successfully====", true);

		/* Verifying the Contact */
		ContactInfo contactInfo = new ContactInfo(driver);
		String contactHeader = contactInfo.getNameinfo().getText();
		Assert.assertEquals(contactHeader, name, "Contact is not Verified.");
		Reporter.log("====Contact is Verified Successfully====", true);

		/* Creating Deal Pipeline */
		hpage.getDealsPage().click();
		String pname = eutility.getDataFromExcel("Deals", 1, 2) + jutility.getRandomNumber();
		String sname = eutility.getDataFromExcel("Deals", 1, 3) + jutility.getRandomNumber();
		DealsPipelinePage dpage = new DealsPipelinePage(driver);
		dpage.createDealPipeline(pname, sname);
		Reporter.log("====Deal Pipeline is Created Successfully====", true);

		/* Verifying Deal Pipeline Name */
		DealsInfo dealInfo = new DealsInfo(driver);
		String pipelineHeader = dealInfo.getDealPipelinName().getText();
		Assert.assertEquals(pipelineHeader, pname, "Deal Pipeline is not Verified");
		Reporter.log("====Deal Pipeline is Verified Successfully====", true);

		/* Creating Deal */
		String dealName = eutility.getDataFromExcel("Deals", 1, 4) + jutility.getRandomNumber();
		DealsPage deal = new DealsPage(driver);
		deal.createDeal(dealName, name);
		Reporter.log("====Deal is Created Successfully====", true);

		/* Verify Deal */
		String dealHeader = dealInfo.getDealName().getText();
		Assert.assertEquals(dealHeader, dealName, "Deal is not Verified.");
		Reporter.log("====Deal is Verified Successfully====", true);

		/* Creating Activity */
		String task = eutility.getDataFromExcel("Deals", 1, 5) + jutility.getRandomNumber();
		deal.createActivity(task);
		Reporter.log("====Activity is Created Successfully====", true);

		/* Verifying Task */
		String taskInfo = dealInfo.getTaskName().getText();
		Assert.assertEquals(taskInfo, task, "Task is not Verified.");
		Reporter.log("====Task is Verified Successfully====", true);

	}

}
