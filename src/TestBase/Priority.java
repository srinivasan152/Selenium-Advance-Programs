package TestBase;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Priority {
	@Test(priority = 0)
	public void RequirementAnalysis() {
		System.out.println("Requirement Analysis");
	}

	@Test(priority = 4)
	public void TestPlanning() {
		System.out.println("Test Planning");
	}

	@Test(priority = 7)
	public void TestCaseDevelopment() {
		String actual= "ABC";
		String expected= "ABC";
		Assert.assertEquals(actual, expected);
		System.out.println("Test Case Development");
	}

	@Test(enabled=false)
	public void TestEnvironmentSetup() {
		System.out.println("Test Environment Setup");
	}
}
