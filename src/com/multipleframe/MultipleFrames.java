package com.multipleframe;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.utility.Helper;
import library.Resuablility;

public class MultipleFrames {

	public WebDriver driver;
	
	@Test
	public void frames() {

		driver = Helper.startBrowser("Edge");
		driver.navigate().to("file:///D:/Automation/MultipleFramesSelenium/frames/fram.html");
		Resuablility.ssCaptured(driver, "1:- Launch html code");
		
		int totalFrames = driver.findElements(By.tagName("iframe")).size();
		System.out.println("totalframes:-" + totalFrames);
		
		driver.switchTo().frame("Selenium");
		driver.get("https://www.selenium.dev");
		driver.manage().window().maximize();
		Resuablility.ssCaptured(driver,"first screenshot");
		
		driver.navigate().to("file:///D:/Automation/MultipleFramesSelenium/frames/fram.html");
		driver.findElement(By.xpath("/html/body/a"));
		
		driver.navigate().to("https://practicetestautomation.com/practice-test-login/");
		
        driver.manage().window().maximize();
        driver.findElement(By.id("username")).sendKeys("student");
        driver.findElement(By.id("password")).sendKeys("Password123");
         driver.findElement(By.xpath("//button[@id='submit']")).click();
         Resuablility.ssCaptured(driver,"Second screenshot");
         
         driver.navigate().to("file:///D:/Automation/MultipleFramesSelenium/frames/fram.html");
         driver.switchTo().frame("swag");
         driver.navigate().to("https://saucedemo.com/");
         driver.findElement(By.xpath("//input[@id='user-name']")).sendKeys("harshit123");
         driver.findElement(By.xpath("//input[@id='password']")).sendKeys("123456");
         driver.findElement(By.xpath("//input[@id='login-button']")).click();
         Resuablility.ssCaptured(driver,"Third screenshot");
         
         
         
         
		
		
		
		driver.quit();
		
		
		
		
		
	}
	
}
