package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LocatInListBox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

        WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();
		
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		
		WebElement catagory = driver.findElement(By.id("dropdown-class-example"));
		
		Select cat = new Select(catagory);
		
		//cat.selectByVisibleText("Option1");
		
		//cat.selectByValue("option1");
		
		cat.selectByIndex(3);
		
		
		
		

	}

}
