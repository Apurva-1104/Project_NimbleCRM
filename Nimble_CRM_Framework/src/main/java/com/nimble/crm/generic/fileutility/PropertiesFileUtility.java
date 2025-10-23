package com.nimble.crm.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

/**
 * This class is used to Read Data from Properties File.
 * 
 * @author Apurva
 */
public class PropertiesFileUtility {

	/**
	 * This method is used to Read Data from Properties File.
	 * 
	 * @param key
	 * @return
	 * @throws Throwable
	 */
	public String readDataFromPropertiesFile(String key) throws Throwable {
		FileInputStream fis = new FileInputStream("./TestScriptData/Common_Data.properties");
		Properties properties = new Properties();
		properties.load(fis);
		String data = properties.getProperty(key);
		return data;
	}
}
