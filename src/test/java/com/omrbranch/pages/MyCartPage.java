package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BassClass;

public class MyCartPage extends BassClass{
	public MyCartPage() {
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath = "//h5[text()='My Cart']")
	private WebElement txtMyCart;
	
	@FindBy(xpath = "//div[contains(text(),'Delivery')]")
	private WebElement txtDelivery;
	
	@FindBy(xpath = "//div[@data-target='#addressModal']")
	private WebElement btnPlus;
	
	@FindBy(name="address_type")
	private WebElement ddnAddress;
	
	@FindBy(name="first_name")
	private WebElement txtFirst;
	
	@FindBy(name="last_name")
	private WebElement txtLast;
	
	@FindBy(name="mobile")
	private WebElement txtMobile;
	
	@FindBy(name="apartment")
	private WebElement txtHouseNo;
	
	@FindBy(name="address")
	private WebElement txtAddress;
	
	@FindBy(name="state")
	private WebElement ddnState;
	
	@FindBy(name="city")
	private WebElement ddnCity;
	
	@FindBy(name="zipcode")
	private WebElement txtZip;
	
	@FindBy(xpath ="(//button[text()='Save'])[3]")
	private WebElement btnSave;

	public WebElement getTxtMyCart() {
		return txtMyCart;
	}

	public WebElement getTxtDelivery() {
		return txtDelivery;
	}

	public WebElement getBtnPlus() {
		return btnPlus;
	}

	public WebElement getDdnAddress() {
		return ddnAddress;
	}

	public WebElement getTxtFirst() {
		return txtFirst;
	}

	public WebElement getTxtLast() {
		return txtLast;
	}

	public WebElement getTxtMobile() {
		return txtMobile;
	}

	public WebElement getTxtHouseNo() {
		return txtHouseNo;
	}

	public WebElement getTxtAddress() {
		return txtAddress;
	}

	public WebElement getTxtState() {
		return ddnState;
	}

	public WebElement getTxtCity() {
		return ddnCity;
	}

	public WebElement getTxtZip() {
		return txtZip;
	}

	public WebElement getBtnSave() {
		return btnSave;
	}
	
	public String getMyCart() throws InterruptedException {
		String txtCart = getTextElement(txtMyCart);
		return txtCart;
	}
	
	public String getDeleverSection() {
		visibilityOfElement(txtDelivery);
		String txtDeliverySection = getTextElement(txtDelivery);
		return txtDeliverySection;
	}
	
	public void enterDeliveryDetails(int index, String first, String last, String mobile, 
			String houseno, String address, String state, String city, String zipcode ){
		clickElement(btnPlus);
		selectOptionByIndex(ddnAddress, index);
		sendKeysElement(txtFirst, first);
		sendKeysElement(txtLast, last);
		sendKeysElement(txtMobile, mobile);
		sendKeysElement(txtHouseNo, houseno);
		sendKeysElement(txtAddress,address);
		selectOptionByText(ddnState, state);
		selectOptionByText(ddnCity, city);
		sendKeysElement(txtZip, zipcode);
		clickElement(btnSave);
	}
	
	
}
