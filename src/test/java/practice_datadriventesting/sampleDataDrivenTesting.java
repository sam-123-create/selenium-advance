package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class sampleDataDrivenTesting 
{
	public static void main(String[] args) throws Exception 
	{
		//Get the java representation object of the physical file
		FileInputStream fie = new FileInputStream("C:\\Users\\achut\\Downloads\\commondata.properties");
		
		//properties class load all keys
		Properties prop = new Properties();
		prop.load(fie);
		//get the value based on key
		System.out.println(prop.getProperty("browser"));
		
		
	}
}
