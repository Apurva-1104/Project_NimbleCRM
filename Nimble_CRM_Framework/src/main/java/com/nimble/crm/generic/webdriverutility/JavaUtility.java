package com.nimble.crm.generic.webdriverutility;

import java.util.Random;

/**
 * This class is used to get the Random Number.
 * 
 * @author Apurva
 */
public class JavaUtility {

	/**
	 * This method is used to get the Random Number.
	 * 
	 * @return
	 */
	public int getRandomNumber() {
		Random random = new Random();
		int randomNumber = random.nextInt(5000);
		return randomNumber;
	}
}
