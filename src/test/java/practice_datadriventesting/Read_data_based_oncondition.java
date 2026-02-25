package practice_datadriventesting;

import java.io.FileInputStream;
import java.util.Scanner;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Read_data_based_oncondition 
{
	public static void main(String[] args) throws Exception
	{
		Scanner sc = new Scanner(System.in);
		String exp_data = sc.next();
		String data1 =""; 
		String data2 = "";
		String data3 = "";
		boolean flag = false;
		FileInputStream fie = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		Workbook wor = WorkbookFactory.create(fie);
		Sheet sheet = wor.getSheet("org");
		int row = sheet.getPhysicalNumberOfRows();
		int col = sheet.getRow(0).getPhysicalNumberOfCells();
		for(int i =0;i<=row-1;i++)
		{
			for(int j =0;j<=col-1;j++)
			{
			String data="";
			
			try {
				data = sheet.getRow(i).getCell(j).getStringCellValue();
				if(data.equals(exp_data))
				{
					flag = true;
					
					data1 = sheet.getRow(i).getCell(1).toString()+" ";
					data2 = sheet.getRow(i).getCell(2).toString();
					data3 = sheet.getRow(i).getCell(3).toString();
	
					
				}
					
				}catch(Exception e) {}
			}
		}
			if(flag==true)
			{
				System.out.println(data1+"\t"+data2+"\t"+data3);
				
			}
			else
			{
				System.out.println(exp_data+"is not available");
			}
		}
	}

