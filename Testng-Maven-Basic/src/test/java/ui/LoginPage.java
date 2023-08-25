package ui;

import org.apache.log4j.PropertyConfigurator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class LoginPage {
	 
	static{
		init();
	}
	
	Logger logger = LoggerFactory.getLogger(LoginPage.class);
	
	public @Test(priority = 1, description="This is to test login") void loginTest(){
		System.out.println("login successful");
	    Reporter.log("LOGIN WAS CALLED");
	    logger.info("log4j login");
	}
	
	@Test(priority = 2)
	public void logoutTest(){
		System.out.println("logout successful");
		Reporter.log("LOGOUT WAS CALLED");
		logger.info("log4j logout");
		
	}
	
	private static void init() {
		PropertyConfigurator.configure("log4j.properties");
	}
}
