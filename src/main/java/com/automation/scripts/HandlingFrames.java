package com.automation.scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HandlingFrames {

	public static void main(String[] args) {

		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


	     
	        driver.get("https://demo.automationtesting.in/Frames.html");
	        driver.manage().window().maximize();
	        
	        WebElement btn= driver.findElement(By.xpath("//a[@href='#Single']"));
	        btn.click();
	        
	        //driver.switchTo().frame("")
	        WebElement f = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	        driver.switchTo().frame(f);
	        
	        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("This is Pooja");
	        
	        driver.get("https://demo.automationtesting.in/Frames.html");
	        driver.manage().window().maximize();
	        
	       // driver.navigate().refresh();
	        WebElement btn1= driver.findElement(By.xpath("//a[@href='#Multiple']"));
	        btn1.click();
	        
	        WebElement f1 = driver.findElement(By.xpath("//iframe[@src='MultipleFrames.html']"));
	        driver.switchTo().frame(f1);
	        
	        
	        WebElement f2 = driver.findElement(By.xpath("//iframe[@src='SingleFrame.html']"));
	        driver.switchTo().frame(f2);
	        
	        driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Yes....I am the Pooja Ingle");

	}

}
