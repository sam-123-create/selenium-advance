package practice_org;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Create_org_contact_Test 
{
	public static void main(String[] args) throws InterruptedException, IOException {
	FileInputStream fis = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\commondata.properties");
	Properties prop = new Properties();
	prop.load(fis);
	String url = prop.getProperty("url");
	String browser = prop.getProperty("browser");
	String user = prop.getProperty("user");
	String password = prop.getProperty("password");
	Random ram = new Random();
	int random = ram.nextInt(200);
	
	FileInputStream foe = new FileInputStream("C:\\Users\\achut\\Downloads\\data\\TestData.xlsx");
	Workbook wor = WorkbookFactory.create(foe);
	Sheet sheet = wor.getSheet("org");
	String data = sheet.getRow(1).getCell(2).getStringCellValue()+random;
	String shipping = sheet.getRow(1).getCell(3).getStringCellValue();
	String industry = sheet.getRow(1).getCell(4).getStringCellValue();
	String type = sheet.getRow(1).getCell(5).getStringCellValue();
	String contact = sheet.getRow(1).getCell(6).getStringCellValue();
	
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
	
	WebElement webele = driver.findElement(By.name("industry"));
	Select sel1 = new Select(webele);
	sel1.selectByVisibleText(industry);
	
	WebElement webele1 = driver.findElement(By.name("accounttype"));
	Select sel2 = new Select(webele1);
	sel2.selectByVisibleText(type);
	
	driver.findElement(By.id("phone")).sendKeys(contact);
	driver.findElement(By.xpath("//textarea[@ name='ship_street']")).sendKeys(shipping);
	driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
	Thread.sleep(2000);
			//verify the industries and type info
			String contact_val = driver.findElement(By.id("dtlview_Phone")).getText();
			if(contact_val.equals(contact))
			{
				System.out.println(contact+" is verified");
			}
			else
			{
				System.out.println(contact+"is not verified");
			}

//	WebElement ele  = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
//	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
	Thread.sleep(2000);
	
	Actions action = new Actions(driver);
	action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
	driver.findElement(By.linkText("Sign Out")).click();
	
	
	driver.quit();
}
}
