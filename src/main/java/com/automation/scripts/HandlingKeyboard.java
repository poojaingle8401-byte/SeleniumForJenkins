package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingKeyboard {

	public static void main(String[] args) throws InterruptedException {



        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
		
		driver.get("http://tutorialsninja.com/demo/index.php?route=account/register");
		driver.manage().window().maximize();

		driver.findElement(By.name("firstname")).sendKeys("Pooja");
		
		WebElement currentElement = driver.switchTo().activeElement();
		currentElement.sendKeys(Keys.TAB);
		Thread.sleep(2000);
		
		currentElement = driver.switchTo().activeElement();
		currentElement.sendKeys("Ingl");
		currentElement.sendKeys(Keys.TAB);
		
		
		currentElement = driver.switchTo().activeElement();
		currentElement.sendKeys("ipooja776@gmail.com");
		
		currentElement.sendKeys(Keys.chord(Keys.SHIFT , Keys.TAB));
		currentElement = driver.switchTo().activeElement();
		Thread.sleep(2000);
		

		currentElement.sendKeys(Keys.DELETE);
		Thread.sleep(2000);
		
		
		currentElement.sendKeys("Ingle");
		currentElement.sendKeys(Keys.TAB, Keys.TAB);
		
		
		currentElement = driver.switchTo().activeElement();
		currentElement.sendKeys("9552611739");
		currentElement.sendKeys(Keys.TAB);
		
		
		currentElement = driver.switchTo().activeElement();
		currentElement.sendKeys("Pooja@199755");
		currentElement.sendKeys(Keys.TAB);
		
		currentElement = driver.switchTo().activeElement();
		driver.findElement(By.name("confirm")).sendKeys("Pooja@199755");
		currentElement.sendKeys(Keys.TAB);
		
		
		currentElement = driver.switchTo().activeElement();
		//driver.findElement(By.xpath("//input[@value='0']"));
		currentElement.sendKeys(Keys.TAB, Keys.TAB);
		
		
		
		currentElement = driver.switchTo().activeElement();
		//driver.findElement(By.xpath("//input[@type='checkbox']"));
		currentElement.sendKeys(Keys.SPACE);
		currentElement.sendKeys(Keys.TAB);
		
		currentElement = driver.switchTo().activeElement();
		//driver.findElement(By.xpath("//input[@value='Continue']"));	
		currentElement.sendKeys(Keys.TAB);
		currentElement.sendKeys(Keys.ENTER);
		
		
	}

}
