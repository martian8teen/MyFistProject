package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class RightCornerOption extends RootPage {
	public RightCornerOption(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//a[@class='list-group-item'][text()='Logout']")
	WebElement logoutOption;

	public boolean isUserLogin() {
		return elementUtilies.isElementDisplayed(logoutOption);
	}

	public AccountSucessPage getAccountSucessPage() {
		return new AccountSucessPage(driver);

	}
}
