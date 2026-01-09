package com.Ecommerce.Login;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLibrary.BaseTest;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.LoginPage;

public class LoginTest2 extends BaseTest {
	@DataProvider(name = "loginData")
	public Object[][] loginData() {
		Object[][] data = new Object[3][2];
		data[0][0] = "vijeta@gmail.com";
		data[0][1] = "vijeta@123";
		data[1][0] = "devasis@gmail.com";
		data[1][1] = "devasis@123";
		data[2][0] = "amansingh@gmail.com";
		data[2][1] = "amansingh@123";
		return data;
	}

	@Test(dataProvider = "loginData")
	public void loginFunctionality(String email, String password) {

		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		LoginPage ll = new LoginPage(driver);
		ll.automateLogin(email, password);

	}

}
