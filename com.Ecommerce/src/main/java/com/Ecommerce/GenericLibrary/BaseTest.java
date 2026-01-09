package com.Ecommerce.GenericLibrary;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class BaseTest implements IAutoConstant {

	public ExcelUtility e = new ExcelUtility();
	public FileUtility f = new FileUtility();
	public static WebDriver driver;

	@BeforeSuite(alwaysRun = true)
	public void connectServer() {
		Reporter.log("server connected sucessfully", true);
	}

	@BeforeTest(alwaysRun = true)
	public void connectDatabase() {
		Reporter.log("database connected successfully", true);
	}

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void launch(@Optional("chrome") String browser) throws IOException {
		// String browser = f.readProperty(PROPPATH, "browser");
		String url = f.readProperty(PROPPATH, "url");
		Reporter.log("✅ Browser " + browser + "launched successfully", true);
		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			Reporter.log("❌ Invalid Browser", true);
		}
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(TIMESECONDS));
		driver.get(url);

	}

	@AfterClass(alwaysRun = true)
	public void close() {
		Reporter.log("browser closed sucessfully", true);
		driver.quit();
	}

	@AfterTest(alwaysRun = true)
	public void closeDataBase() {
		Reporter.log("database closed sucessfully", true);
	}

	@AfterSuite(alwaysRun = true)
	public void closeServer() {
		Reporter.log("server closed sucessfully", true);
	}

}
