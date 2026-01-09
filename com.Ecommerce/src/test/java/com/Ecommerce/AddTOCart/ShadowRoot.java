package com.Ecommerce.AddTOCart;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShadowRoot {
	
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoapps.qspiders.com/ui/shadow?sublist=0");
		Thread.sleep(5000);
		JavascriptExecutor j = (JavascriptExecutor) driver;
		
		WebElement use = (WebElement) j.executeScript("return document.querySelector(\"section.pt-3.p-6.basis-\\\\[60\\\\%\\\\].bg-white.h-fit > form > div:nth-child(1)\").shadowRoot.querySelector(\"input[type=text]\")");
		
		String js = "arguments[0].setAttribute('value','aman')";
		
		((JavascriptExecutor)driver).executeScript(js,use);
	}
	

}
