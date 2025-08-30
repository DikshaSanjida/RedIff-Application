package genericUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertiesUtility {
	
	public String properties(String key) throws IOException {
		
		   FileInputStream fil=new FileInputStream("./src/test/resources/TestData/redIff.properties");
			Properties prop=new Properties();
			prop.load(fil);
			String data = prop.getProperty(key);
			return data;
	
	}


}
