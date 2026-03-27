package excel;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;


public class read_data_from_excel {
@Test
public void test() throws EncryptedDocumentException, IOException {
	FileInputStream fis=new FileInputStream("C:\\Users\\moham\\OneDrive\\Documents\\selenium data\\SELENIUM DATA.xlsx");
	Workbook workbook=WorkbookFactory.create(fis);
	Sheet sheet=workbook.getSheet("Sheet1");
	
	Row row=sheet.getRow(1);
	Cell cell=row.getCell(1);
	String vacancyname=cell.getStringCellValue();
	System.out.println(vacancyname);
	System.out.println();
	
	int lastrow=sheet.getLastRowNum();
	System.out.println(lastrow);
	
	for(int i=0;i<=lastrow;i++) {
	Row row1=sheet.getRow(i);
	for(int j=0;j<lastrow;j++) {
	Cell cell1=row1.getCell(j);
	String vacancynames=cell1.getStringCellValue();
	System.out.print(vacancynames+" ");}
	System.out.println();}
	workbook.close();
}
}
