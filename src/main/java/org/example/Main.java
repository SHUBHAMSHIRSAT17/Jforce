package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Main {

    public static void main(String[] args) {

        // Create WebDriver object and open Chrome browser
        WebDriver driver = new ChromeDriver();

        // Open the website
        driver.get("https://www.saucedemo.com/");

        // Maximize the browser window
        driver.manage().window().maximize();

        // Wait for 10 seconds using try-catch
        try {
            Thread.sleep(10000); // 10 seconds
        } catch (InterruptedException e) {
            System.out.println("Thread was interrupted");
        }

        // Close the browser
        driver.quit();
    }
}
