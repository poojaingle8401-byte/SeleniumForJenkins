package com.automation.scripts;

import java.io.File;
import java.nio.file.StandardCopyOption;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import com.google.common.io.Files;

public class CheckInvalid {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new FirefoxDriver();	
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin00");
		driver.findElement(By.xpath("//input[@name= 'password']")).sendKeys("admin12300");	
		driver.findElement(By.xpath("//button[@type = 'submit']")).click();
		
		int foundDashboard = driver.findElements(By.xpath("//h6[text() = 'Dashboard']")).size();
		int foundLoginButton = driver.findElements(By.xpath("//button[@type = 'submit']")).size();
		
		if ((foundDashboard==1) && (foundLoginButton==1))
			System.out.println("Login is not successful with invalid credentials - TC is passed");
		else
			System.out.println("Login is successful with invalid credentials - TC is failed");
		
		
	}

}
