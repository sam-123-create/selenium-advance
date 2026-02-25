package practicehome;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;



public class HomepageSample
{
	@Test
	public void homePageTest(Method mtd)
	{
		//Hard assert
		Reporter.log(mtd.getName()+"Test started",true);
		Reporter.log("step-1",true);
		Reporter.log("step-2",true);
		Assert.assertEquals("Home", "Home");
		
		Reporter.log("step-3",true);
		Assert.assertEquals("Home-CRM", "Home-CRM");;
		Reporter.log("step-4",true);
		Reporter.log(mtd.getName()+"Test ended",true);
	}
	@Test
	public void logo(Method mtd)
	{
		//softAssert
		System.out.println(mtd.getName()+"Test started");
		SoftAssert sa = new SoftAssert();
		System.out.println("step-1");
		System.out.println("step-2");
		sa.assertTrue(true);
		System.out.println("step4");
		System.out.println("step5");
	}
}
