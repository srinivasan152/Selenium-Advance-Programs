package TestNGprograms;

import org.testng.annotations.Test;

public class Createuser {
  @Test
  public void createUser() {
	  System.out.println("CreateUser");
  }
  @Test(enabled = false)
  public void EditUser() {
	  System.out.println("EditUser");
  }
  @Test(dependsOnMethods="createUser")
  public void DeleteUser() {
	  System.out.println("DeleteUser");
  }
  
}
