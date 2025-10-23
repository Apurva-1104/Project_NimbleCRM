package com.nimble.crm.todaytest;

import org.openqa.selenium.By;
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
 * This class is used to Create the Event with Deals and Contact in Today Page.
 * 
 * @author Apurva
 */
public class CreateEventWithDealsAndContact extends BaseClass {

	@Test(groups = "SystemTest")
	public void createEvent() throws Throwable {
		HomePage hpage = new HomePage(driver);
		hpage.getContactPage().click();

		/* Creating the Contact */
		ContactsPage cpage = new ContactsPage(driver);
		cpage.getAddpersonbtn().click();
		String name = eutility.getDataFromExcel("Today", 1, 2) + jutility.getRandomNumber();
		String company = eutility.getDataFromExcel("Today", 1, 3);
		CreatingContact create = new CreatingContact(driver);
		create.createContact(name, company);
		Reporter.log("====Contact is Created Successfully====", true);

		/* Verifying the Contact */
		ContactInfo contactInfo = new ContactInfo(driver);
		String contactHeader = contactInfo.getNameinfo().getText();
		Assert.assertEquals(contactHeader, name, "Contact is not Verified");
		Reporter.log("====Contact is Verified Successfully====", true);

		/* Creating Deal Pipeline */
		Thread.sleep(1000);
		hpage.getDealsPage().click();
		String pname = eutility.getDataFromExcel("Today", 1, 4) + jutility.getRandomNumber();
		String sname = eutility.getDataFromExcel("Today", 1, 6) + jutility.getRandomNumber();
		DealsPipelinePage dpage = new DealsPipelinePage(driver);
		dpage.createDealPipeline(pname, sname);
		Reporter.log("====Deal Pipeline is Created Successfully====", true);

		/* Verifying Deal Pipeline Name */
		DealsInfo dealInfo = new DealsInfo(driver);
		String pipelineHeader = dealInfo.getDealPipelinName().getText();
		Assert.assertEquals(pipelineHeader, pname, "Deal Pipeline is not Verified");
		Reporter.log("====Deal Pipeline is Verified Successfully====", true);

		/* Creating Deal */
		Thread.sleep(1000);
		String dealName = eutility.getDataFromExcel("Today", 1, 5) + jutility.getRandomNumber();
		DealsPage deal = new DealsPage(driver);
		deal.createDeal(dealName, name);
		Reporter.log("====Deal is Created Successfully====", true);

		/* Verify Deal */
		String dealHeader = dealInfo.getDealName().getText();
		Assert.assertEquals(dealHeader, dealName, "Deal is not Verified");
		Reporter.log("====Deal is Verified Successfully====", true);

		/* Creating Event */
		hpage.getTodayPage().click();
		String event = eutility.getDataFromExcel("Today", 1, 7) + jutility.getRandomNumber();
		hpage.createEvent(event, dealName, name);
		Reporter.log("====Event is Created Successfully====", true);

		/* Verify Event */
		String eventTitle = driver.findElement(By.xpath("//div[text()='" + event + "']")).getText();
		Assert.assertEquals(eventTitle, event, "Event is not Verified");
		Reporter.log("====Event is Verified Successfully====", true);

	}

}
