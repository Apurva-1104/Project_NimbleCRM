package com.nimble.crm.settingstest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.SettingsPage;

/**
 * This class is used to Verify the Account Changes reflecting in Today Page.
 * 
 * @author Apurva
 */
public class AccountChangesInToday extends BaseClass {

	@Test(groups = "IntegrationTest")
	public void accountChangesVisibleInToday() throws EncryptedDocumentException, IOException {
		HomePage hpage = new HomePage(driver);
		hpage.getSettingsPage().click();

		/* Make Changes */
		String company = eutility.getDataFromExcel("Settings", 1, 2);
		String industry = eutility.getDataFromExcel("Settings", 1, 3);
		SettingsPage spage = new SettingsPage(driver);
		spage.makeChanges(company, industry);
		Reporter.log("====Changes are Made Successfully====", true);

		/* Verify in Today Dashboard */
		hpage.getTodayPage().click();
		String companyName = hpage.getCompany().getText();
		Assert.assertEquals(companyName, company, "Changes made are not Reflected in Today Page.");
		Reporter.log("====Changes are Verified Successfully====", true);

	}
}
