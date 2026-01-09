package com.Ecommerce.AddTOCart;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

public class CheckBrokenLinks {

    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.flipkart.com");

        List<WebElement> links = driver.findElements(By.tagName("a"));
        System.out.println("Total links found: " + links.size());

        for (WebElement link : links) {
            String url = link.getAttribute("href");

            if (url == null || url.isEmpty()) {
                continue;
            }

            try {
                HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
                conn.setRequestMethod("GET");
                conn.connect();

                int status = conn.getResponseCode();
                if (status >= 400) {
                    System.out.println(url + " → BROKEN (" + status + ")");
                } else {
                    System.out.println(url + " → OK (" + status + ")");
                }
            } catch (Exception e) {
                System.out.println("Error checking: " + url);
            }
        }
        driver.quit();
    }
}
