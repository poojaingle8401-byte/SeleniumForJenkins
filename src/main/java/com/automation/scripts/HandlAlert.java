package com.automation.scripts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlAlert {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		

        WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/alerts");
		driver.manage().window().maximize();
		
		driver.findElement(By.id("alertButton")).click();
		
		Thread.sleep(3000);
		
		Alert alt = driver.switchTo().alert();
		
		alt.accept();
		
		driver.findElement(By.id("confirmButton")).click();
		
		Thread.sleep(3000);
		
		alt.dismiss();
		
		driver.findElement(By.id("promtButton")).click();
		
		
		
		alt.sendKeys("Pooja");
		Thread.sleep(3000);
		alt.accept();
		
		
//		String expectMsg = "Clicked a btn";
//		
//		String ActulMsg = alt.getText();
//		
//		System.out.println("Alert msg is :" + ActulMsg);
//		
//		if(expectMsg.contentEquals(ActulMsg)) 
//			
//			System.out.println("Test case is passed");
//		
//		else
//			System.out.println("Test case is failed");
//		
//		alt.accept();
//		
//		
		
		
		
		
		
		
		

	}

}
