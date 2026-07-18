package com.automation.scripts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectors {

	public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        
        driver.manage().window().maximize();
        
        driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
        
        driver.findElement(By.cssSelector("input[name='firstname']")).sendKeys("Pooja");
        
        driver.findElement(By.cssSelector("input[type^='em']")).sendKeys("poojaingle8401@gmail.com");
        
        driver.findElement(By.cssSelector("input[name$='phone']")).sendKeys("8552148632");
        
        driver.findElement(By.cssSelector("input[type*='assw']")).sendKeys("Pooja");
        
       
        driver.findElement(By.cssSelector("input[type='radio'] [value='1']")).click();
        
        
        
        
        


	}

}
