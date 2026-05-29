package com.omrbranch.day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBook {
	public void facebook() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement txtUserId = driver.findElement(By.name("email"));
		txtUserId.sendKeys("8190832907");
		WebElement txtPass = driver.findElement(By.name("pass"));
		txtPass.sendKeys("maddysogood");
		WebElement btnLogin = driver.findElement(By.xpath("//span[text()='Log in']"));
		btnLogin.click();
	
		driver.quit();

	}
	public void facebook1() {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		WebElement txtUserId = driver.findElement(By.name("email"));
		txtUserId.sendKeys("8190832907");
		WebElement txtPass = driver.findElement(By.name("pass"));
		txtPass.sendKeys("maddysogood");
		WebElement btnLogin = driver.findElement(By.xpath("//span[text()='Log in']"));
		btnLogin.click();
	
		driver.quit();

	}
	
public static void main(String[] args){
	FaceBook fb=new FaceBook();
	fb.facebook();
	fb.facebook1();
}
}
