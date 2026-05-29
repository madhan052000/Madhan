package com.omrbranch.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.omrbranch.utility.BassClass;

public class ProductSearchPage extends BassClass {
	 public ProductSearchPage() {
		    PageFactory.initElements(driver, this);
		  }

		  @FindBy(xpath = "//a[@data-testid='username']")
		  private WebElement textloginMessage;

		  @FindBy(id = "search")
		  private WebElement searchBox;

		  public WebElement getTextloginMessage() {
		    return textloginMessage;
		  }

		  public WebElement getSearchBox() {
		    return searchBox;
		  }

		  public void searchProductName(String productName) {
		    sendkeysElementwithEnter(searchBox, productName);
		  }

		  public String getLoginMessageText() {
		    String textElement = getTextElement(textloginMessage);
		    return textElement;
		  }


}
