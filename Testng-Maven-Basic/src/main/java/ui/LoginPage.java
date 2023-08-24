package ui;

import org.testng.annotations.Test;

public class LoginPage {
	 
	
	public @Test(priority = 1, description="This is to test login") void loginTest(){
		System.out.println("login successful");
	}
	
	@Test(priority = 2)
	public void logoutTest(){
		System.out.println("logout successful");
	}
}
