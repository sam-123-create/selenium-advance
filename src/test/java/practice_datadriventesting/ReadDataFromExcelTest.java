package practice_datadriventesting;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelTest
{
	public static void main(String[] args) throws Exception
	{
		//Get the java object of physical file
		FileInputStream fie = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		
		Workbook wor = WorkbookFactory.create(fie);
		Sheet she = wor.getSheet("org");
		
//		Row row = she.getRow(1);
//		
//		Cell cel = row.getCell(1);
//		
//		String data = cel.getStringCellValue();
		
		String data = she.getRow(1).getCell(3).getStringCellValue();
		System.out.println(data);
	}
}
