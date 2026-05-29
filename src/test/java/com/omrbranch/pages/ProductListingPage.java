package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BassClass;

public class ProductListingPage extends BassClass{
	
	public ProductListingPage() {
		    PageFactory.initElements(driver, this);
		  }

	 @FindBy(xpath = "(//a[text()='Add'])[1]")
	  private WebElement btnAdd;
	 
	 @FindBy(id = "cart-24")
	  private WebElement btnAdd1;
	 
	 @FindBy(xpath = "//a[text()=' Go To Cart ']")
	  private WebElement btncart;
	 
	 @FindBy(xpath = "//h5[text()='Search Result - Nuts']")
	  private WebElement SearchResult;
	 
	 public WebElement getBtnAdd() {
		return btnAdd;
	}


	public WebElement getBtnAdd1() {
		return btnAdd1;
	}


	public WebElement getBtncart() {
		return btncart;
	}


	public WebElement getSearchResult() {
		return SearchResult;
	}
	
	public String SerchResulttext() {
		String txtsearchProduct = getTextElement(SearchResult);
		return txtsearchProduct;
	}
	
	public void addtoCart() {
		clickJS(getBtnAdd());
		clickJS(getBtnAdd1());
		clickJS(getBtncart());
		implicitWait(20);

	}
}
