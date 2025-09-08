package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class NewsLetterSubscriptionPage extends RootPage {
	public NewsLetterSubscriptionPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
    @FindBy(xpath="//input[@type='radio'][@value='0']")
    private WebElement newsletterNoOption;
	@FindBy(xpath="//input[@type='radio'][@value='1']")
	private WebElement newsletterYesOption;
	public boolean isNewsletterYesoptionisDisplay() {
		return elementUtilies.isElementDisplayed(newsletterNoOption);
	}
	public void selectNewletterNoOption() {
		elementUtilies.clickOnElement(newsletterNoOption);
	}
	public boolean isNewsletterNoOptionisSelected() {
		return elementUtilies.isElementDisplayed(newsletterNoOption);
	}
	
} 
    
