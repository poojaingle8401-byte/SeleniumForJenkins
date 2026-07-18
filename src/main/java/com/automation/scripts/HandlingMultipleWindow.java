package com.automation.scripts;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingMultipleWindow {

	public static void main(String[] args) {
		
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();

	        // Open OrangeHRM login page
	        driver.get("https://demo.automationtesting.in/Windows.html");
	        driver.manage().window().maximize();
	        
	        String parantwindow = driver.getWindowHandle();
	        
	        
	        
	        driver.findElement(By.xpath("//a[@href='http://www.selenium.dev']/button")).click();
	        
	        Set <String> handle = driver.getWindowHandles();
	        
	        for(String h : handle)
	        {
	        	System.out.println(h);
	        
	        String pageTitle = driver.switchTo().window(h).getTitle();
	        System.out.println("Window title :" +pageTitle);
	        
	        if(pageTitle.contentEquals("Selenium"))
	        {
	        	
	        
	        
	        driver.findElement(By.linkText("Register now!")).click();
	}
	        }
	        
	        driver.switchTo().window(parantwindow);
	        
	        driver.findElement(By.xpath("//a[@href='#Seperate']")).click();
	        
	        driver.findElement(By.xpath("//button[@onclick=\'newwindow()']")).click();
	        
	        for(String h : handle)
	        {
	        	System.out.println(h);
	        
	        String pageTitle = driver.switchTo().window(h).getTitle();
	        System.out.println("Window title :" +pageTitle);
	        
	        if(pageTitle.contentEquals("Selenium"))
	        {
	        	
	        
	        
	        driver.findElement(By.linkText("Register now!")).click();
	}
	        }
	}}
