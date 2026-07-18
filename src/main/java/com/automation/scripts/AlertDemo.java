package com.automation.scripts;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertDemo {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.get("https://demoqa.com/alerts");

        // Click alert button first
        driver.findElement(By.id("alertButton")).click();
        
        Thread.sleep(3000);


        // Switch to alert
        Alert alt = driver.switchTo().alert();

        String expectMsg = "You clicked a button";

        String actualMsg = alt.getText();

        System.out.println("Alert msg is : " + actualMsg);

        if (expectMsg.equals(actualMsg))
            System.out.println("Test case is passed");

        else
            System.out.println("Test case is failed");

        alt.accept();
        
        Thread.sleep(3000);

        driver.quit();
    }
}