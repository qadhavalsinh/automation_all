package D_TestNG;

import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;

public class P004_Dependency {

	@Test(priority = 1)
	public void createAccount() {
		System.out.println("create account");
	}
	@Test(priority = 2)
	public void login() {
		assertTrue(false);
		System.out.println("login");
	}
	@Test(priority = 3,dependsOnMethods = "login")
	public void profileMange() {
		System.out.println("profile manage");
	}
	@Test(priority = 4,dependsOnMethods = "login")
	public void changePassword() {
		System.out.println("change password");
	}
	@Test(priority = 5)
	public void forgotPAss() {
		System.out.println("forgot pass");
	}
	
	@Test(priority = 6,dependsOnMethods = "login")
	public void logout() {
		System.out.println("logout");
	}
	
}
