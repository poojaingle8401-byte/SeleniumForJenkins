package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragDrop {

	public static void main(String[] args) throws InterruptedException {
		 WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
			
			driver.get("https://jqueryui.com/droppable/");
			 driver.manage().window().maximize();


			 Actions act = new Actions(driver);
			 
			 WebElement frame1 = driver.findElement(By.className("demo-frame"));
			 driver.switchTo().frame(frame1);
			 
			 
			 Thread.sleep(2000);
			 
	 WebElement fromDrag = driver.findElement(By.id("draggable"));
			 
			Thread.sleep(2000);
			 WebElement toDrop = driver.findElement(By.id("droppable"));
			 
//			 act.clickAndHold(fromDrag).build().perform();
//			 act.moveToElement(toDrop).build().perform();
//			 act.release(toDrop).build().perform();
			 
			 act.dragAndDrop(fromDrag, toDrop).build().perform();
			 
	}

}
