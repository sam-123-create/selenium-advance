package practice_datadriventesting;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_multiple_data
{
	public static void main(String[] args) throws Exception 
	{
		FileInputStream fie = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		Workbook wor = WorkbookFactory.create(fie);
		Sheet sheet = wor.getSheet("product");
//		int row = sheet.getPhysicalNumberOfRows();
//		int col = sheet.getRow(0).getPhysicalNumberOfCells();
		for(int i=0;i<=sheet.getLastRowNum();i++)
		{
			Row row = sheet.getRow(i);
			Cell cel = sheet.getRow(0).getCell(i);
			String col1data = row.getCell(0).toString();
			String col2data = row.getCell(1).toString();
			System.out.println(col1data+"\t"+col2data);
		}
		wor.close();
	}
}
