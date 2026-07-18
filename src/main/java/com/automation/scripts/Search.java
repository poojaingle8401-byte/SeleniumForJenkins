
//Assignment 2
//
//- https://www.flipkart.com/
//
//
//- search iPhone 16
//
//
//- xpath of first iPhone – price
//
//
//Hint : To click enter
//
//Locate the search bar and type "iphone 16"
//
//to click enter
//// Current Element - click enter
//        WebElement search = driver.switchTo().activeElement();
//        search.sendKeys(Keys.ENTER);
//
//
//
//        // Note : You my need to save this file as a UTF-8 format due to the '₹' symbol
//        // Window → Preferences - General → Workspace - change Text file encoding to: UTF-8

package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Search {

	public static void main(String[] args) throws InterruptedException {


		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//input[@placeholder = 'Search for Products, Brands and More']")).sendKeys("iphone16");
		WebElement search = driver.switchTo().activeElement();
        search.sendKeys(Keys.ENTER);

        System.out.println("iphone price is :" +driver.findElement(By.xpath("//div[@class = 'kRYCnD gxR4EY']")).getText());
		
		
		
		
		
	}
}
