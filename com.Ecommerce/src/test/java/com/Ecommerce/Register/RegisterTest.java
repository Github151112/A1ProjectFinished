package com.Ecommerce.Register;

import java.io.IOException;

import org.testng.annotations.Test;
import com.Ecommerce.GenericLibrary.BaseTest;
import com.Ecommerce.ObjectRepository.LandingPage;
import com.Ecommerce.ObjectRepository.RegisterPage;

public class RegisterTest extends BaseTest {

	@Test(groups = { "ST" })
	public void registerFunctionality() throws InterruptedException, IOException {
		String firstName = e.readExcel(EXCELPATH, REGSHEET, 1, 0);
		String lastName = e.readExcel(EXCELPATH, REGSHEET, 1, 1);
		String email = e.readExcel(EXCELPATH, REGSHEET, 1, 2);
		String password = e.readExcel(EXCELPATH, REGSHEET, 1, 3);
		LandingPage lp = new LandingPage(driver);
		lp.getRegisterLink().click();
		RegisterPage rp = new RegisterPage(driver);
		rp.registerFlow(firstName, lastName, email, password);
		Thread.sleep(5000);
	}
}
