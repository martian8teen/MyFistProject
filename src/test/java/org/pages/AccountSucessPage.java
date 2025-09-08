package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class AccountSucessPage extends RootPage {
	public AccountSucessPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Success")
	private WebElement successButton;
	@FindBy(xpath = "//a[@class='btn btn-primary'][text()='Continue']")
	private WebElement continueButton;

	public boolean successTab() {
		return elementUtilies.isElementDisplayed(successButton);

	}

	public void clcikContinueButtononAccountSucessPage() {
		elementUtilies.clickOnElement(continueButton);
	}

	public RightCornerOption getRightColumnption() {
		return new RightCornerOption(driver);

	}

	public MyAccountPage getMyAccountPage() {
		return new MyAccountPage(driver);

	}
}
