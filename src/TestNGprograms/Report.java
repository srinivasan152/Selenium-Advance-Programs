package TestNGprograms;

import org.testng.annotations.Test;

public class Report {
	@Test
	  public void FinalReport() {
		  System.out.println("FinalReport");
	  }
	@Test
	  public void FinalReport1() {
		  System.out.println("FinalReport1");
	  }
	@Test(dependsOnMethods="FinalReport1")
	  public void FinalReport2() {
		  System.out.println("FinalReport2");
	  }
	  
}
