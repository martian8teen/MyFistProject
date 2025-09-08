package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class SearchResultPage extends RootPage {
	   public SearchResultPage(WebDriver driver) {
		   super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//div[@class='caption']//a[text()='HP LP3065']")
	private WebElement existProduct;
	@FindBy(xpath = "//input[@type='button']/following-sibling::p")
	private WebElement noProductMessage;

	public String getNoProductMessage() {
		return elementUtilies.getTextFromTheElement(noProductMessage);
	}

	public boolean existProductisDisplay() {
		return elementUtilies.isElementDisplayed(existProduct);
	}
}
