package pom.pagefactory.tests;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import pom.pagefactory.objects.LoginPage;

public class SauceDemoTest extends TestBase {
	@Test
	void test() {
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.login("standard_user", "secret_sauce");
	}
}
