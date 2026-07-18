package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
        WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.get("file:///C:/Users/MG%20infotech/Desktop/Automation%20material/Selenium/HTML/prg1.htm%3B.html");
		
		WebElement x= driver.findElement(By.name("firstname"));
		x.sendKeys("Pooja");


		driver.findElement(By.id("username")).sendKeys("Pooja");
		
		driver.findElement(By.name("pass")).sendKeys("XYZ");
		
		
		
		driver.findElement(By.id("loginBtn")).click();
		
		
		
	}

	
}
