package ONESTTECH_FILEUTILITY;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class FileUtility {

	public String readDataFromProperties(String key) throws IOException
	{
		FileInputStream fis=new FileInputStream("./src/main/resources/hrmCommondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String data = (String)p.getProperty(key);
		return data;
	}
}
