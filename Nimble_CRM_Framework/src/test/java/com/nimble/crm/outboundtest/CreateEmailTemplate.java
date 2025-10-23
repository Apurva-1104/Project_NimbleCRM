package com.nimble.crm.outboundtest;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import com.nimble.crm.baseclass.BaseClass;
import com.nimble.crm.objectrepositoryutility.HomePage;
import com.nimble.crm.objectrepositoryutility.OutboundPage;

/**
 * This class is used to Create the Email Template.
 * 
 * @author Apurva
 */
public class CreateEmailTemplate extends BaseClass {

	@Test(groups = "SmokeTest")
	public void creatingNewEmailTemplate() throws EncryptedDocumentException, IOException {
		HomePage hpage = new HomePage(driver);
		hpage.getOutboundPage().click();

		/* Creating Email Template */
		OutboundPage opage = new OutboundPage(driver);
		String tname = eutility.getDataFromExcel("Outbound", 1, 2) + jutility.getRandomNumber();
		opage.creatingtemplate(tname);
		Reporter.log("====Email Template is Created Successfully====", true);

		/* Verifying the Template Name */
		String name = driver.findElement(By.xpath(
				"//div[@class='styles-module__name__iIlT1 typography__text-xl__EsRba typography__truncate__QYRoP' and text()='"
						+ tname + "']"))
				.getText();
		Assert.assertEquals(name, tname, "Email Template is Verified.");
		Reporter.log("====Email Template is Verified Successfully====", true);
	}
}
