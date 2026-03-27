package data_provider;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class read_data_from_data_provider {
	@DataProvider(name = "keyvaluedata")
	public Object[][] getdata(){
		return new Object[][] {
			{"browser","chrome",1},
			{"username","Admin",2},
			{"password","admin123",3}
		};
	}
	@Test(dataProvider = "keyvaluedata")
	public void readingfromdataprovider(String key,String value,int no) {
		System.out.println("My key is:"+key+",My value is:"+value+",No is:"+no);
	}
}
