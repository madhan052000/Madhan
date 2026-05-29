package com.omrbranch.junit;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Annotation {
	
	static WebDriver driver;
	@BeforeClass
	public static void beforClass() {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
	@AfterClass
	public static void afetClass() {
		driver.quit();
		System.out.println("Task Completed");
	}
	@Before
	public void before() throws IOException {
		TakesScreenshot ts=(TakesScreenshot)driver;
		File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs, new File("E:\\selenium\\befor.png"));	
	}
	@After
	public void after() throws IOException {
		
		TakesScreenshot ts=(TakesScreenshot)driver;
		File screenshotAs = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(screenshotAs, new File("E:\\selenium\\after.png"));
	}
	@Test
	public void test() {
		WebElement txtUser = driver.findElement(By.id("email"));
		txtUser.sendKeys("madhan052000@gmail.com");
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Madhan@2025");
		WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));
		btnLogin.click();
	}
}
