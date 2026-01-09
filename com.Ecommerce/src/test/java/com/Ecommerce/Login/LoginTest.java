package com.Ecommerce.Login;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Ecommerce.GenericLibrary.BaseTest;
import com.Ecommerce.GenericLibrary.CustomListener;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.LoginPage;

@Listeners(CustomListener.class)
public class LoginTest extends BaseTest {

	@Test(groups = {"FT","RT"})
	public void loginFunctionality() {

		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop. Logi");
		SoftAssert s = new SoftAssert();
		s.assertEquals(lp.getLogo().isDisplayed(), false);
		LoginPage ll = new LoginPage(driver);
		ll.automateLogin("jaikumar@gmail.com", "jai@123");
		Assert.assertEquals(lp.getLogoutLink().isDisplayed(), true);
		s.assertAll();

	}

}
