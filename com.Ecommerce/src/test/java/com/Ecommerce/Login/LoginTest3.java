package com.Ecommerce.Login;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import com.Ecommerce.GenericLibrary.BaseTest;
import com.Ecommerce.GenericLibrary.ExcelUtility;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.LoginPage;

public class LoginTest3 extends BaseTest {

	@DataProvider(name = "loginData")
	public Object[][] loginData() throws EncryptedDocumentException, IOException {
		return ExcelUtility.readMultipleData(EXCELPATH, LOGSHEET);
	}

	@Test(dataProvider = "loginData")
	public void loginFunctionality(String email, String password) {

		LandingPage lp = new LandingPage(driver);
		lp.getLoginLink().click();
		LoginPage ll = new LoginPage(driver);
		ll.automateLogin(email, password);

	}

}
