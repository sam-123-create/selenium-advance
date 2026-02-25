package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContact_DP_Test 
{
	@Test(dataProvider = "getData")
	public void createContact(String firstname,String lastname)
	{
		System.out.println("First name:"+firstname+",Lastname: "+lastname);
	}
	
	@DataProvider
	public Object[][]getData()
	{
		Object[][]obj = new Object[3][2];
		obj[0][0]="Kavya";
		obj[0][1]="Atchuta";
		
		obj[1][0]="Ram";
		obj[1][1]="smith";
		
		obj[2][0]="luna";
		obj[2][1]="kalax";
		
		return obj;
	}
}
