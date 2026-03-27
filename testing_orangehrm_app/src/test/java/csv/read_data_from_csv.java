package csv;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import org.testng.annotations.Test;

public class read_data_from_csv {
	@Test
public void readcsvdata() throws IOException {
	String line="";
	BufferedReader br=new BufferedReader(new FileReader("C:\\Users\\moham\\OneDrive\\Documents\\selenium data\\csv.csv"));
	while((line=br.readLine())!=null) {
		String data[]=line.split(",");
		String key=data[0];
		String value=data[1];
		System.out.print(key);
		System.out.println(" "+value);
		
	}
}
}
