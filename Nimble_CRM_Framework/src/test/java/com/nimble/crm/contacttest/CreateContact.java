package com.nimble.crm.contacttest;

import java.io.IOException;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.ContactInfo;
import com.nimble.crm.objectrepositoryutility.ContactsPage;
import com.nimble.crm.objectrepositoryutility.CreatingContact;
import com.nimble.crm.objectrepositoryutility.HomePage;

/**
 * This class is used to Create the Contact.
 * 
 * @author Apurva
 */
public class CreateContact extends BaseClass {

	@Test(groups = "SmokeTest")
	public void creatingContact() throws IOException, Throwable {
		HomePage hpage = new HomePage(driver);
		hpage.getContactPage().click();

		/* Creating the Contact */
		ContactsPage cpage = new ContactsPage(driver);
		wutility.waitForTheElementToLoad(driver, cpage.getAddpersonbtn());
		cpage.getAddpersonbtn().click();
		String name = eutility.getDataFromExcel("Contacts", 1, 3) + jutility.getRandomNumber();
		String company = eutility.getDataFromExcel("Contacts", 1, 2);
		CreatingContact create = new CreatingContact(driver);
		create.createContact(name, company);
		Reporter.log("====Contact is Created Successfuly====", true);

		/* Verifying the Contact */
		ContactInfo info = new ContactInfo(driver);
		String header = info.getNameinfo().getText();
		Assert.assertEquals(header, name, "Contact is not Verified");
		Reporter.log("====Contact is Verified Successfully====", true);
	}
}
