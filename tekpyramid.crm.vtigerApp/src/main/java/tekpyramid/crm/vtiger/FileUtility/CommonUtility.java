package tekpyramid.crm.vtiger.FileUtility;

import java.io.FileInputStream;

import java.util.Properties;

public class CommonUtility {
	public String getDataFromPropertiesFile(String Key) throws Throwable {
	FileInputStream fis = new FileInputStream("./src/main/resources/common.properties");
	Properties obj_Pro = new Properties();
	obj_Pro.load(fis);
	String data = obj_Pro.getProperty(Key);
	return data;
	}
}
