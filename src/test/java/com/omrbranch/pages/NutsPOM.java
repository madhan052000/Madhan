package com.omrbranch.pages;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.openqa.selenium.WebElement;

import com.omrbranch.utility.BassClass;

public class NutsPOM extends BassClass{

	@BeforeClass
	public static void beforeClass() {
		browserLaunch();
		enterApplicationUrl("https://www.omrbranch.com/");
		//maximizeWindow();
		implicitWait();

	}

	@AfterClass
	public static void afterClass() {
		System.out.println("Task Completed");
		// closeBrowser();

	}
	@Test
	public void createorderId() throws IOException, InterruptedException {

		//1. Login 	  
		LoginPage loginPage = new LoginPage();
		loginPage.login(getCellData("UserDetails", 1, 0), getCellData("UserDetails", 1, 1));
		ProductSearchPage productSearchPage = new ProductSearchPage();
		String actLoginMessageText = productSearchPage.getLoginMessageText();
		Assert.assertEquals("Verify after login", "Welcome Madhan", actLoginMessageText);
		// 2. Search product 
		productSearchPage.searchProductName("Nuts");
		ProductListingPage listingPage= new ProductListingPage();
		Assert.assertEquals("verify Product Shown","Search Result - Nuts",listingPage.SerchResulttext());
		// 3. Add To Cart
		listingPage.addtoCart();
		// 4. add Address 
		MyCartPage mycart = new MyCartPage();
		String getMyCart = mycart.getMyCart();
		Assert.assertEquals("Verify Cart Page","My Cart",mycart.getMyCart());
		System.out.println(getMyCart);
		System.out.println(mycart.getDeleverSection());
		mycart.enterDeliveryDetails(4, getCellData("UserDetails", 1, 3), getCellData("UserDetails", 1, 4), 
				getCellData("UserDetails", 1, 5), getCellData("UserDetails", 1, 6), getCellData("UserDetails", 1, 7),
				getCellData("UserDetails", 1, 9), getCellData("UserDetails", 1, 10), getCellData("UserDetails", 1, 11));

	}
}
