package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class MyAccountPage extends RootPage{
	public MyAccountPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(linkText = "Subscribe / unsubscribe to newsletter")
	private WebElement SubscribeOrUnsubscribeTONewsletter;
	@FindBy(linkText = "Edit your account information")
	private WebElement editOption;

	public boolean didWeNavigateToMyAccountPage() {
		return elementUtilies.isElementDisplayed(editOption);
	}

	public NewsLetterSubscriptionPage clickOnSubScribeOrUnSubscribeToNewselecterOption() {
        elementUtilies.clickOnElement(SubscribeOrUnsubscribeTONewsletter);
		return new NewsLetterSubscriptionPage(driver);
	}

	public RightCornerOption getRightCornerOption() {
		return new RightCornerOption(driver);

	}
}
