package com.omrbranch.hotel;

import java.awt.AWTException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;


public class HotelBooking {
	
	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();
		driver.get("https://www.omrbranch.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.findElement(By.id("email")).sendKeys("madhan052000@gmail.com");
		driver.findElement(By.id("pass")).sendKeys("Madhan@2025");
		WebElement btnLogin = driver.findElement(By.xpath("//button[text()='Login']"));
		btnLogin.click();
		WebElement imghotel = driver.findElement(By.xpath("//h3[text()='Hotel Booking']"));
		imghotel.click();
		String userName = driver.findElement(By.xpath("//a[contains(text(),'Madhan')]")).getText();
		System.out.println(userName);
		String txtHotel = driver.findElement(By.xpath("//h5[text()='Explore Hotels']")).getText();
		System.out.println(txtHotel);
		WebElement ddnstate = driver.findElement(By.name("state"));
		Select s=new Select(ddnstate);
		s.selectByVisibleText("Tamil Nadu");
		WebElement ddncity = driver.findElement(By.name("city"));
		Select s1=new Select(ddncity);
		s1.selectByVisibleText("Puducherry");
		WebElement ddnRoomType = driver.findElement(By.id("room_type"));
		Select s2 = new Select(ddnRoomType);
		s2.selectByIndex(1);
		s2.selectByIndex(2);
		s2.selectByIndex(3);
		s2.selectByIndex(4);
		s2.selectByIndex(5);
		WebElement txtcheckin = driver.findElement(By.name("check_in"));
		txtcheckin.click();
		WebElement num22 = driver.findElement(By.xpath("//a[text()='22']"));
		Actions act=new Actions(driver);
		act.moveToElement(num22).click().perform();
		WebElement txtcheckout = driver.findElement(By.name("check_out"));
		txtcheckout.click();
		WebElement num26 = driver.findElement(By.xpath("//a[text()='26']"));
		act.moveToElement(num26).click().perform();
		WebElement ddnNoRooms = driver.findElement(By.id("no_rooms"));
		Select s3= new Select(ddnNoRooms);
		s3.selectByValue("2");
		WebElement ddnNoAdult = driver.findElement(By.id("no_adults"));
		Select s4= new Select(ddnNoAdult);
		s4.selectByValue("4");
		driver.switchTo().frame("hotelsearch_iframe");
		WebElement searchBtn = driver.findElement(By.id("searchBtn"));
		searchBtn.click();
		driver.switchTo().defaultContent();
		List<WebElement> hotelList = driver.findElements(By.xpath("//div[@id='hotellist']//h5"));
		List<WebElement> priceList = driver.findElements(By.xpath("//div[@id='hotellist']//strong"));
		for(int i=0;i<hotelList.size();i++){
			String hotel = hotelList.get(i).getText();
			System.out.println("HotelName :"+hotel);
			String price = priceList.get(i).getText();
			System.out.println("Cost :"+price);
			System.out.println("======================================================");
		}
		driver.findElement(By.xpath("(//a[text()='Continue'])[5]")).click();
		driver.switchTo().alert().accept();
		WebElement txtHotelName = driver.findElement(By.xpath("//h2[contains(text(),'Book Hotel')]"));
		System.out.println(txtHotelName.getText());
		driver.findElement(By.id("own")).click();
		WebElement ddnTitle = driver.findElement(By.id("user_title"));
		Select s5=new Select(ddnTitle);
		s5.selectByValue("Mr");
		driver.findElement(By.id("first_name")).sendKeys("Madhan");
		driver.findElement(By.id("last_name")).sendKeys("Patchaiyappan");
		driver.findElement(By.id("user_phone")).sendKeys("8190832907");
		driver.findElement(By.id("user_email")).sendKeys("madhan052000@gmail.com");
		driver.findElement(By.id("gst")).click();
		driver.findElement(By.id("gst_registration")).sendKeys("9043592058");
		driver.findElement(By.id("company_name")).sendKeys("Greens Tech OMR Branch");
		driver.findElement(By.id("company_address")).sendKeys("Thoraipakkam");
		driver.findElement(By.id("step1next")).click();
		driver.findElement(By.id("late")).click();
		driver.findElement(By.id("high")).click();
		driver.findElement(By.id("step2next")).click();	
		driver.findElement(By.xpath("//h5[text()='Credit/Debit/ATM Card']")).click();	
		WebElement ddnPayment = driver.findElement(By.id("payment_type"));
		Select s6=new Select(ddnPayment);
		s6.selectByVisibleText("Debit Card");
		WebElement ddnCardType = driver.findElement(By.id("card_type"));
		Select s7=new Select(ddnCardType);
		s7.selectByVisibleText("Visa");
		driver.findElement(By.id("card_no")).sendKeys("5555555555552222");
		driver.findElement(By.id("card_name")).sendKeys("Madhan");
		WebElement ddnMonth = driver.findElement(By.id("card_month"));
		Select s8=new Select(ddnMonth);
		s8.selectByIndex(6);
		WebElement ddnYear = driver.findElement(By.id("card_year"));
		Select s9=new Select(ddnYear);
		s9.selectByIndex(6);
		driver.findElement(By.id("cvv")).sendKeys("456");
		driver.findElement(By.id("submitBtn")).click();
		
		WebElement txtOrderId = driver.findElement(By.xpath("//strong[1]"));
		System.out.println(txtOrderId.getText().substring(1, 11));
        WebElement txtBooking = driver.findElement(By.name("booking-code"));
        String split = txtBooking.getText().split(" ",2)[1];
		System.out.println(split);
		WebElement txtBookedHotel = driver.findElement(By.xpath("//strong[text()='Elite Grand Hotel']"));
		System.out.println("Booked Hotel : "+txtBookedHotel.getText());
		driver.findElement(By.xpath("//button[text()='My Booking']")).click();
		driver.findElement(By.xpath("//button[text()='Edit']")).click();
		driver.findElement(By.name("check_in")).click();
		WebElement num21 = driver.findElement(By.xpath("//a[text()='21']"));
		act.moveToElement(num21).click().perform();
		driver.findElement(By.xpath("//button[text()='Confirm']")).click();
		WebElement txtEditmsg = driver.findElement(By.className("alertMsg"));
		System.out.println(txtEditmsg.getText());
		driver.findElement(By.xpath("//a[text()='Cancel']")).click();
		driver.switchTo().alert().accept();
		WebElement txtCancelmsg = driver.findElement(By.className("alertMsg"));
		System.out.println(txtCancelmsg.getText());
		driver.quit();
	}

}
