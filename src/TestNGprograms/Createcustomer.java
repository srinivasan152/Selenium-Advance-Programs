package TestNGprograms;

import org.testng.Assert;
import org.testng.annotations.Test;

public class Createcustomer {
	

	@Test
	public void CreateCustomer() {
		System.out.println("CreateCustomer");
	}

	@Test
	public void EditCustomer() {
		System.out.println("EditCustomer");
	}

	@Test
	public void ModifyCustomer() {
		String actual= "ABC";
		String expected= "ABC";
		Assert.assertEquals(actual, expected);
		System.out.println("ModifyCustomer");
	}

	@Test
	public void DeleteCustomer() {
		System.out.println("DeleteCustomer");
	}

	
}
