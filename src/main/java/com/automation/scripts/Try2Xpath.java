package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Try2Xpath {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.get("https://www.flipkart.com/");
		driver.manage().window().maximize();
		


		
		//Ex 1:
		WebElement i = driver.findElement(By.xpath("//div[contains(text(),&#39;iPhone 16&#39;)]/following::div[contains(text(),&#39;₹&#39;)]"));
				i.sendKeys("Selenium");
		
	}

}
