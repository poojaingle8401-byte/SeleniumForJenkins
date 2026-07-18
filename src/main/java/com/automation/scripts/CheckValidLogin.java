package com.automation.scripts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class CheckValidLogin {

	public static void main(String[] args) {

		WebDriver driver = new FirefoxDriver();	
		driver.manage().window().maximize();
		
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name= 'password']")).sendKeys("admin123");	
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		int foundDashboard = driver.findElements(By.xpath("//h6[text() = 'Dashboard']")).size();
		int foundLoginButton = driver.findElements(By.xpath("//button[@type = 'submit']")).size();
		
		if ((foundDashboard==1) && (foundLoginButton==0))
			System.out.println("Login is successful with valid credentials - TC is passed");
		else
			System.out.println("Login is not successful with valid credentials - TC is failed");
		
		
		
	}

}
