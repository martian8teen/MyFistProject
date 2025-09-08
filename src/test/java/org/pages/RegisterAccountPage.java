package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class RegisterAccountPage extends RootPage{
	public RegisterAccountPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
   // Locaters to find
	@FindBy(id = "input-firstname")
	private WebElement firstName;
	@FindBy(id = "input-lastname")
	private WebElement lastName;
	@FindBy(id = "input-email")
	private WebElement emailAddress;
	@FindBy(id = "input-telephone")
	private WebElement phoneNo;
	@FindBy(id = "input-password")
	private WebElement password;
	@FindBy(id = "input-confirm")
	private WebElement confPassword;
	@FindBy(name = "agree")
	private WebElement agree;
	@FindBy(xpath = "//input[@type='submit']")
	private WebElement continueButton;
	@FindBy(xpath = "//input[@name='newsletter'][@value='1']")
	private WebElement yesNewsletterOption;
	@FindBy(xpath = "//input[@type='checkbox'][@value='1']")
	private WebElement privacyPolicy;

	// Action to be perform
	/**
	 * @Discription-get the data from the user and type in the firstName Field
	 * @param firstNameText-pass the firstNameText to the user.
	 */
	public boolean isPrivacyPolicySelectionStatusisSelected() {
		return elementUtilies.isElementSelected(privacyPolicy);
	}

	public void selectNewsLetterOption() {
		elementUtilies.clickOnElement(yesNewsletterOption);
	}

	public void enterEmailAddress(String email) {
		elementUtilies.enterTextIntoElement(emailAddress, email);
	}

	public void enterFirstName(String firstNameText) {
		elementUtilies.enterTextIntoElement(firstName, firstNameText);

	}

	public void enterLastName(String lastNameText) {
		elementUtilies.enterTextIntoElement(lastName, lastNameText);
	}

	public void enterPhoneNo(String phoneNumber) {
		elementUtilies.enterTextIntoElement(phoneNo, phoneNumber);
	}

	public void enterPassword(String passwordSend) {
		elementUtilies.enterTextIntoElement(password, passwordSend);
	}

	public void enterConfPassword(String conformPass) {
		elementUtilies.enterTextIntoElement(confPassword, conformPass);
	}

	public void clcickAgree() {
		elementUtilies.clickOnElement(agree);
	}

	public AccountSucessPage clickContinueButtonOnRegisterPage() {
		elementUtilies.clickOnElement(continueButton);
		return new AccountSucessPage(driver);
	}
}
