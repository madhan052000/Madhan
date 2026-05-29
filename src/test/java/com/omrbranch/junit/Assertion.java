package com.omrbranch.junit;

import java.time.Duration;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assertion {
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
	
	
	@Test
	public void login() {
		WebElement txtUser = driver.findElement(By.id("email"));
		txtUser.sendKeys("madhan052000@gmail.com");
		String actUser = txtUser.getDomProperty("value");
		Assert.assertEquals("Verify User", "madhan052000@gmail.com",actUser);
		WebElement txtPassword = driver.findElement(By.id("pass"));
		txtPassword.sendKeys("Madhan@2025");
		String actpass = txtPassword.getDomProperty("value");
		Assert.assertEquals("Verify Password", "Madhan@2025",actpass);
		WebElement btnLogin = driver.findElement(By.xpath("//button[@type='submit']"));
		btnLogin.click();
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement txtWelcome = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Welcome Madhan')]")));
		String text = txtWelcome.getText();
		boolean yes = text.contains("Madhan");
		Assert.assertTrue("verify Login ", yes);
		System.out.println(text);
	}

}
