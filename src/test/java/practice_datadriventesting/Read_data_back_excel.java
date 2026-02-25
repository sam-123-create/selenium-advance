package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_data_back_excel 
{
	public static void main(String[] args) throws Exception {
		FileInputStream fie = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		Workbook wor = WorkbookFactory.create(fie);
		Sheet sheet = wor.getSheet("org");
		Row row = sheet.getRow(1); 
		Cell cell = row.createCell(4);
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Pass");
		FileOutputStream fos = new FileOutputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		wor.write(fos);
		wor.close();
		System.out.println("Excecuted");
	}
}
