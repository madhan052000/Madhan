package com.omrbranch.day4;

import java.io.IOException;

import org.openqa.selenium.WebElement;

import com.omrbranch.utility.BassClass;


public class NutsReuse extends BassClass{
	
	public void createId() throws IOException {
	browserLaunch();
	//maximizeWindow();
	enterApplicationUrl("https://www.omrbranch.com/");
	implicitWait(15);
	WebElement txtUser = findLocatorById("email");
	sendKeysElement(txtUser,getCellData("UserDetails", 1, 0));
	WebElement txtPassword = findLocatorById("pass");
	sendKeysElement(txtPassword, getCellData("UserDetails", 1, 1));
	WebElement btnLogin = findLocatorByXpath("//button[@type='submit']");
	clickElement(btnLogin);
	WebElement txtWelcom = findLocatorByXpath("//a[contains(text(),'Welcome Madhan')]");
	visibilityOfElement(txtWelcom);	
	String userName = getTextElement(txtWelcom);
	System.out.println(userName);
	WebElement txtSearch = findLocatorById("search");
	sendkeysElementwithEnter(txtSearch, "Nuts");
	WebElement txtnuts = findLocatorByXpath("//h5[contains(text(),'Search')]");
	String Search = getTextElement(txtnuts);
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
	System.out.println(txtCart);
	WebElement txtDelivaryAddress = findLocatorByXpath("//div[contains(text(),'Delivery')]");
	System.out.println(getTextElement(txtDelivaryAddress));
	WebElement btnPlus = findLocatorByXpath("//div[@data-target='#addressModal']");
	clickElement(btnPlus);
	WebElement ddnAddressType = findLocatorByName("address_type");
	selectOptionByIndex(ddnAddressType, 4);
	WebElement txtFirst =findLocatorByName("first_name");
	sendKeysElement(txtFirst, getCellData("UserDetails", 1, 3));
	WebElement txtLast = findLocatorByName("last_name");
	sendKeysElement(txtLast, getCellData("UserDetails", 1, 4));
	WebElement txtMobile = findLocatorByName("mobile");
	sendKeysElement(txtMobile, getCellData("UserDetails", 1, 5));
	WebElement txtApartment = findLocatorByName("apartment");
	sendKeysElement(txtApartment, getCellData("UserDetails", 1, 6));
	WebElement txtaddress = findLocatorByName("address");
	sendKeysElement(txtaddress, getCellData("UserDetails", 1, 7));
	WebElement ddnState = findLocatorByName("state");
	selectOptionByText(ddnState, getCellData("UserDetails", 1, 9));
	WebElement ddnCity = findLocatorByName("city");
	selectOptionByText(ddnCity, getCellData("UserDetails", 1, 10));
	WebElement txtZipcode = findLocatorByName("zipcode");
	sendKeysElement(txtZipcode, getCellData("UserDetails", 1, 11));
	WebElement btnSave = findLocatorByXpath("(//button[text()='Save'])[3]");
	clickElement(btnSave);
	visibilityOfXpath("//div[contains(text(),'Payment')]", 30);
	WebElement txtPayment = findLocatorByXpath("//div[contains(text(),'Payment')]");
    System.out.println(txtPayment.getText());
	WebElement ddnPaymentType = findLocatorById("payment_type");
	selectOptionByText(ddnPaymentType, getCellData("UserDetails", 1, 12));
	WebElement ckbCard = findLocatorByXpath("//label[@for='visa_card']");
	clickElement(ckbCard);
	WebElement txtCardNo =findLocatorByName("card_no");
	sendKeysElement(txtCardNo, getCellData("UserDetails", 1, 14));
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
	System.out.println(orderId);
	createCellData("userDetails", 1, 18, orderId);
	System.out.println("done");
	closeWindow();
		
	}
	public static void main(String[] args) throws IOException {
		NutsReuse nr=new NutsReuse();
		nr.createId();
	}



}
