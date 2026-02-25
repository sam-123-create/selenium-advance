package practice_datadriventesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Random;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class Read_data_from_json_script 
{
	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException, InterruptedException 
	{
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(new FileReader("C:\\Users\\achut\\Downloads\\data\\appcommondata.json"));
		
		JSONObject  jsonobj = (JSONObject)obj;
		
		String url = (String)jsonobj.get("url");
		String browser = (String)jsonobj.get("browser");
		String user = (String)jsonobj.get("user");
		String password = jsonobj.get("password").toString();
		//int timeout = (int) jsonobj.get("timeout");
		Random ram = new Random();
		int random = ram.nextInt(200);
		
		FileInputStream foe = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
		Workbook wor = WorkbookFactory.create(foe);
		Sheet sheet = wor.getSheet("org");
		String data = sheet.getRow(1).getCell(2).getStringCellValue()+random;
		String shipping = sheet.getRow(1).getCell(3).getStringCellValue();
		WebDriver driver = null;
		if(browser.equals("chrome"))
		{
			driver = new ChromeDriver();
		}
		else if(browser.equals("firefox"))
		{
			driver = new FirefoxDriver();
		}
		else if(browser.equals("edge"))
		{
			driver = new EdgeDriver();
		}
		else
		{
			driver = new ChromeDriver();
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
		driver.findElement(By.name("user_name")).sendKeys(user);
		driver.findElement(By.name("user_password")).sendKeys(password);
		driver.findElement(By.id("submitButton")).click();
		
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		driver.findElement(By.xpath("//input[@name='accountname']")).sendKeys(data);
		
		driver.findElement(By.xpath("//textarea[@ name='ship_street']")).sendKeys(shipping);
		driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
		Thread.sleep(2000);
		Actions action = new Actions(driver);
		action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
		driver.findElement(By.linkText("Sign Out")).click();

	}
}
