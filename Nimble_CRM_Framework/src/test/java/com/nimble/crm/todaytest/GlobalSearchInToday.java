package com.nimble.crm.todaytest;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.ContactInfo;
import com.nimble.crm.objectrepositoryutility.ContactsPage;
import com.nimble.crm.objectrepositoryutility.CreatingContact;
import com.nimble.crm.objectrepositoryutility.HomePage;

/**
 * This class is used to Search the Contacts in Today Page.
 * 
 * @author Apurva
 */
public class GlobalSearchInToday extends BaseClass {

	@Test(groups = "SystemTest")
	public void searchContactGlobally() throws Throwable {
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
		ContactInfo info = new ContactInfo(driver);
		String header = info.getNameinfo().getText();
		Assert.assertEquals(header, name, "Contact is not Verified");
		Reporter.log("====Contact is Verified Successfully====", true);

		/* Search For the Contact */
		Reporter.log("====Search For The Contact====", true);
		hpage.getTodayPage().click();
		hpage.getSearchField().sendKeys(name);
		hpage.getSearchContact().click();

		/* Verify Contact */
		String contact = driver.findElement(By.xpath("//a[text()='" + name + "']")).getText();
		Assert.assertEquals(contact, name, "Contact is not found.");
		Reporter.log("====Contact is Found Successfully====", true);

	}
}
