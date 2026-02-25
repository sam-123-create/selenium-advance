package practice_contact_test;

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
import org.openqa.selenium.support.ui.Select;

public class CreateContactTest 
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
			Sheet sheet = wor.getSheet("contact");
			String lastname = sheet.getRow(1).getCell(2).getStringCellValue();
						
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
			
			driver.findElement(By.linkText("Contacts")).click();
			driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys(lastname);
			

			driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
			Thread.sleep(2000);

					String conlastname = driver.findElement(By.id("dtlview_Last Name")).getText();
					if(conlastname.equals(lastname))
					{
						System.out.println(conlastname+" is created");
					}
					else
					{
						System.out.println(conlastname+"is created");
					}

//			WebElement ele  = driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"));
//			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(15));
//			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//img[@src='themes/softed/images/user.PNG']")));
			Thread.sleep(2000);
			
			Actions action = new Actions(driver);
			action.moveToElement(driver.findElement(By.xpath("//img[@src='themes/softed/images/user.PNG']"))).perform();
			driver.findElement(By.linkText("Sign Out")).click();
			
			
			driver.quit();
	}
}
