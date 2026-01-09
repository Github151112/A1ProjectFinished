package com.Ecommerce.AddTOCart;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {

	public static void main(String[] args) throws MalformedURLException, IOException {

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testpages.herokuapp.com/styled/brokenlinks");

		List<WebElement> links = driver.findElements(By.tagName("a"));

		for (WebElement link : links) {
			String url = link.getAttribute("href");
			if (url == null || url.isEmpty()) {
				continue;
			}

			HttpURLConnection h = (HttpURLConnection) new URL(url).openConnection();
			h.setRequestMethod("GET");
			h.connect();

			int status = h.getResponseCode();

			if (status >= 400) {
				System.out.println(url + "broken" + status);
			} else {
				System.out.println(url + "ok" + status);
			}


		}

	}

}
