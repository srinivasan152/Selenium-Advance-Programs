package TestBase;


import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BrowserAction {
	@BeforeClass
	public void OpenBrowser() {
		System.out.println("OpenBrowser");
	}

	@BeforeMethod
	public void Login() {
		System.out.println("login");
	}

	@AfterMethod
	public void Logout() {
		System.out.println("Logout");
	}

	@AfterClass
	public void CloseBrowser() {
		System.out.println("CloseBrowser");
	}

}

