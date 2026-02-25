package practice.testng;

import org.testng.annotations.Test;

public class OrderTest
{
	@Test(invocationCount = 10)
	public void createOrderTest()
	{
		System.out.println("Excecute create orderTest==>345");
//		String str = null;
//		System.out.println(str.equals(str.equals("123")));
	}
	@Test(enabled = false )
	public void billingAnOrderTest()
	{
		System.out.println("Excecute billing");
	}
	@Test(enabled = false )
	public void deleteOrderTest()
	{
		System.out.println("Order deleted");
	}
}
