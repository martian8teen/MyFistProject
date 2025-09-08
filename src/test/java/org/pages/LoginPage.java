package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class LoginPage extends RootPage {
	public LoginPage(WebDriver driver) {
	super(driver);
    this.driver=driver;
    PageFactory.initElements(driver, this);
	}
	@FindBy(id="input-email")
	private WebElement emailFiled;
	@FindBy(id="input-password")
	private WebElement passwordFiled;
	@FindBy(xpath="//input[@type='submit'][@value='Login']")
	private WebElement submitButton;
	@FindBy(xpath="//div[@class='alert alert-danger alert-dismissible']")
	private WebElement warningMessage;
	
	public String getWarningMessage() {
		return elementUtilies.getTextFromTheElement(warningMessage);
	}
	public MyAccountPage clcikSubmitButton() {
		elementUtilies.clickOnElement(submitButton);
     return new MyAccountPage(driver);
	}
	
	public void EnterPassword(String password) {
		elementUtilies.enterTextIntoElement(passwordFiled, password);
	}
    public void enterEmail(String email) {
    	elementUtilies.enterTextIntoElement(emailFiled, email);

	}
}
