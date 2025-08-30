package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtilityLogin {
	public String propertiesLogin(String key) throws IOException {
		
		   FileInputStream fil=new FileInputStream("./src/test/resources/TestData/LoginDetails.properties");
			Properties prop=new Properties();
			prop.load(fil);
			String data = prop.getProperty(key);
			return data;
	
	}

}
