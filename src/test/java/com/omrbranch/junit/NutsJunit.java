
package com.omrbranch.junit;

import java.io.IOException;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.runner.JUnitCore;
import org.junit.runner.Result;
import org.openqa.selenium.WebElement;

import com.omrbranch.utility.BassClass;

public class NutsJunit extends BassClass{

	@BeforeClass
	public static void beforeClass() {
		browserLaunch();
		enterApplicationUrl("https://www.omrbranch.com/");
		maximizeWindow();
		implicitWait();

	}

	@AfterClass
	public static void afterClass() {
		System.out.println("Task Completed");
		closeBrowser();

	}

	@Test
	public void createorderId() throws IOException {
		WebElement txtEmailId = findLocatorById("email");
		sendKeysElement(txtEmailId, getCellData("UserDetails", 1, 0));
		WebElement txtPassword = findLocatorById("pass");
		sendKeysElement(txtPassword, getCellData("UserDetails", 1, 1));
		WebElement btnClick = findLocatorByXpath("//button[@value='login']");
		clickElement(btnClick);

		WebElement textloginMessage = findLocatorByXpath("//a[@data-testid='username']");
		String actLoginMessage = getTextElement(textloginMessage);
		Assert.assertEquals("Verify after login", "Welcome Madhan", actLoginMessage);
		System.out.println(actLoginMessage);
		WebElement txtSearch = findLocatorById("search");
		sendkeysElementwithEnter(txtSearch, "Nuts");

		WebElement txtnuts = findLocatorByXpath("//h5[contains(text(),'Search')]");
		String Search = getTextElement(txtnuts);
		boolean contains = Search.contains("Nuts");
		Assert.assertTrue("Verify Search Result",contains);
		System.out.println(Search);
		WebElement btnAdd = findLocatorByXpath("(//a[text()='Add'])[1]");
		clickJS(btnAdd);
		WebElement btnAdd1 = findLocatorById("cart-24");
		clickJS(btnAdd1);
		WebElement btnCart = findLocatorByXpath("//a[text()=' Go To Cart ']");
		visibilityOfElement(btnCart);
		clickJS(btnCart);

		WebElement txtMycart = findLocatorByXpath("//h5[text()='My Cart']");
		visibilityOfElement(txtMycart);
		String txtCart = getTextElement(txtMycart);
		Assert.assertEquals("verify This is MyCart Page","My Cart",txtCart);
		System.out.println(txtCart);
		WebElement txtDelivaryAddress = findLocatorByXpath("//div[contains(text(),'Delivery')]");
		String addressSection = getTextElement(txtDelivaryAddress);
		Assert.assertEquals("verify There is any Address Section","Delivery Address",addressSection);
		System.out.println(addressSection);
		WebElement btnPlus = findLocatorByXpath("//div[@data-target='#addressModal']");
		clickElement(btnPlus);
		//Delivery Address
		WebElement ddnAddressType = findLocatorByName("address_type");
		selectOptionByIndex(ddnAddressType, 4);
		String txtAddtype = ddnAddressType.getDomProperty("value");
		Assert.assertEquals("verify Addresstype","Other", txtAddtype);
		WebElement txtFirst =findLocatorByName("first_name");
		sendKeysElement(txtFirst, getCellData("UserDetails", 1, 3));
		String EnteredFirst = txtFirst.getDomProperty("value");
		Assert.assertEquals("verify FirstName","Madhan",EnteredFirst);
		WebElement txtLast = findLocatorByName("last_name");
		sendKeysElement(txtLast, getCellData("UserDetails", 1, 4));
		String EnteredLast = txtLast.getDomProperty("value");
		Assert.assertEquals("verify LastName","Patchaiyappan",EnteredLast);
		WebElement txtMobile = findLocatorByName("mobile");
		sendKeysElement(txtMobile, getCellData("UserDetails", 1, 5));
		String EnteredMobile = txtMobile.getDomProperty("value");
		Assert.assertEquals("verify Mobileno","8190832907",EnteredMobile);
		WebElement txtApartment = findLocatorByName("apartment");
		sendKeysElement(txtApartment, getCellData("UserDetails", 1, 6));
		String EnteredApart = txtApartment.getDomProperty("value");
		Assert.assertEquals("verify Houseno","131",EnteredApart);
		WebElement txtaddress = findLocatorByName("address");
		sendKeysElement(txtaddress, getCellData("UserDetails", 1, 7));
		String EnteredAddress = txtaddress.getDomProperty("value");
		Assert.assertEquals("verify Address","Om Shakthi nagar, Pandiyan Nagar",EnteredAddress);
		WebElement ddnState = findLocatorByName("state");
		selectOptionByText(ddnState, getCellData("UserDetails", 1, 9));
		WebElement ddnCity = findLocatorByName("city");
		selectOptionByText(ddnCity, getCellData("UserDetails", 1, 10));
		WebElement txtZipcode = findLocatorByName("zipcode");
		sendKeysElement(txtZipcode, getCellData("UserDetails", 1, 11));
		String EnteredZip = txtZipcode.getDomProperty("value");
		Assert.assertEquals("verify ZipCode","605110",EnteredZip);
		WebElement btnSave = findLocatorByXpath("(//button[text()='Save'])[3]");
		clickElement(btnSave);
		//payment Details
		visibilityOfXpath("//div[contains(text(),'Payment')]", 40);
		WebElement txtPayment = findLocatorByXpath("//div[contains(text(),'Payment')]");
		System.out.println(txtPayment.getText());
		WebElement ddnPaymentType = findLocatorById("payment_type");
		selectOptionByText(ddnPaymentType, getCellData("UserDetails", 1, 12));
		WebElement ckbCard = findLocatorByXpath("//label[@for='visa_card']");
		clickElement(ckbCard);
		WebElement txtCardNo =findLocatorByName("card_no");
		sendKeysElement(txtCardNo, getCellData("UserDetails", 1, 14));
		String EnteredCardno = txtCardNo.getDomProperty("value");
		Assert.assertEquals("verify CardNo","5555555555552222",EnteredCardno);
		WebElement ddnMonth =findLocatorByName("month");
		selectOptionByText(ddnMonth, getCellData("UserDetails", 1, 15));
		WebElement ddnYear =findLocatorByName("year");
		selectOptionByValue(ddnYear,getCellData("UserDetails", 1, 16));
		WebElement txtCvv = findLocatorByName("cvv");
		sendKeysElement(txtCvv, getCellData("UserDetails", 1, 17));
		WebElement btnPlaceOrder =findLocatorById("placeOrder");
		clickElement(btnPlaceOrder);

		WebElement txtUser1 =findLocatorById("email");
		sendKeysElement(txtUser1,getCellData("UserDetails", 1, 0));
		WebElement txtPass1 =findLocatorById("pass");
		sendKeysElement(txtPass1, getCellData("UserDetails", 1, 1));
		WebElement btnLogin1 = findLocatorByXpath("//button[@type='submit']");
		clickElement(btnLogin1);
		WebElement txtWelcom1 = findLocatorByXpath("//a[contains(text(),'Welcome Madhan')]");
		visibilityOfElement(txtWelcom1);
		clickElement(txtWelcom1);
		WebElement btnMyAcc =findLocatorByXpath("//a[text()='My Account']");
		clickElement(btnMyAcc);
		clickElement(findLocatorByXpath("//a[text()='orders']"));
		WebElement txtOderId =findLocatorByXpath("//p[@data-testid='order_no1']");
		visibilityOfElement(txtOderId);
		String orderId = getTextElement(txtOderId);
		createCellData("userDetails", 1, 18, orderId);
		boolean contains2 = orderId.contains("Order No :");
		Assert.assertTrue(contains2);
		System.out.println(orderId);
		
	}
	
             }

