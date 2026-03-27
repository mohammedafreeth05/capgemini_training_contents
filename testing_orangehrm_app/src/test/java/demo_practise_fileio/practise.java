package demo_practise_fileio;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class practise {
	@Test
	public void readdata() throws IOException {
		FileInputStream fi=new FileInputStream("./src/main/java/orangehrm_common_data/commondata.properties");
		Properties prop=new Properties();
		prop.load(fi);
		
//		String URL=prop.getProperty("url");
//		String Browser=prop.getProperty("browser");
//		String UN=prop.getProperty("username");
//		String PASS=prop.getProperty("password");
//		
//		System.out.println("url:"+URL);
//		System.out.println("browser:"+Browser);
//		System.out.println("username:"+UN);
//		System.out.println("password:"+PASS);
		
		FileOutputStream fio=new FileOutputStream("./src/main/java/orangehrm_common_data/commondata.properties");
		prop.setProperty("candidatename", "naveen");
		prop.store(fio, null);
	}
}
