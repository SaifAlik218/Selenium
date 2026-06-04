package testNG;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

public class Grouping 
{
	@Test (invocationCount = 2,groups = "Smoke")
	public void smoke()
	{
		System.out.println("Smoke1 testcases executed");
		fail();
	}
	@Test (groups = "Smoke")
	public void smoke1()
	{
		System.out.println("Smoke2 testcases executed");
	}
	@Test (groups = "Sanity")
	public void sanity()
	{
		System.out.println("sanity1 testcases executed");
	}
	@Test (groups = "Sanity")
	public void sanity1()
	{
		System.out.println("sanity2 testcases executed");
	}
	@Test (groups = "Adhoc")
	public void adhoc()
	{
		System.out.println("adhoc testcases executed");
	}
	@Test (groups = "EndToEnd")
	public void e2e()
	{
		System.out.println("e2e testcases executed");
	}
	@Test (dependsOnGroups = "Smoke", groups = "EndToEnd")
	public void e2e1()
	{
		System.out.println("e2e1 testcases executed");
	}
}
