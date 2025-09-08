package test;

import java.io.IOException;
import java.util.Date;

import org.base.Base;
import org.openqa.selenium.WebDriver;
import org.pages.AccountSucessPage;
import org.pages.HeaderOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterTest extends Base {
	public WebDriver driver;
	

	@BeforeMethod
	public void setup() throws IOException {
		driver= openBrowserandApplicationUrl();
		headerOption = new HeaderOptions(driver);
		headerOption.clickOnMyAccount();
		registerPage = headerOption.clickOnRegister();
	}

	@AfterMethod
	public void close() {
		driver.quit();
	}

	@Test(priority = 1)
	private void verifyRegisteringUsingMandatoryFile() {
		registerPage.enterFirstName(prop.getProperty("firstname"));
		registerPage.enterLastName(prop.getProperty("lastname"));
		registerPage.enterEmailAddress(generateNewMail());
		registerPage.enterPhoneNo(prop.getProperty("phono"));
		registerPage.enterPassword(prop.getProperty("pass"));
		registerPage.enterConfPassword(prop.getProperty("conpass"));
		registerPage.clcickAgree();
		sucessPage = registerPage.clickContinueButtonOnRegisterPage();
		rightColumnption = sucessPage.getRightColumnption();
		Assert.assertTrue(rightColumnption.isUserLogin());
		accountSucessPage = rightColumnption.getAccountSucessPage();
		Assert.assertTrue(accountSucessPage.successTab());
		accountSucessPage.clcikContinueButtononAccountSucessPage();
		myAccountPage = accountSucessPage.getMyAccountPage();
		Assert.assertTrue(myAccountPage.didWeNavigateToMyAccountPage());

	}

	@Test(priority = 2)
	private void verifyRegisteringUsingAllFiles() {
		registerPage.enterFirstName(prop.getProperty("firstname"));
		registerPage.enterLastName(prop.getProperty("lastname"));
		registerPage.enterEmailAddress(generateNewMail());
		registerPage.enterPhoneNo(prop.getProperty("phono"));
		registerPage.enterPassword(prop.getProperty("pass"));
		registerPage.enterConfPassword(prop.getProperty("conpass"));
		registerPage.selectNewsLetterOption();
		registerPage.clcickAgree();
		sucessPage = registerPage.clickContinueButtonOnRegisterPage();
		rightColumnption = sucessPage.getRightColumnption();
		Assert.assertTrue(rightColumnption.isUserLogin());
		AccountSucessPage sucessPage = rightColumnption.getAccountSucessPage();
		Assert.assertTrue(sucessPage.successTab());
		AccountSucessPage accountSucessPage = rightColumnption.getAccountSucessPage();
		accountSucessPage.clcikContinueButtononAccountSucessPage();
		myAccountPage = accountSucessPage.getMyAccountPage();
		Assert.assertTrue(myAccountPage.didWeNavigateToMyAccountPage());
	}

	public String generateNewMail() {
		return new Date().toString().replace(" ", "_").replace(":", "_") + ("@gamil.com");
	}

	@Test(priority = 3)
	private void verifyRegisteringAccountBYSelectingYesNewsletterOption() {
		registerPage.enterFirstName(prop.getProperty("firstname"));
		registerPage.enterLastName(prop.getProperty("lastname"));
		registerPage.enterEmailAddress(generateNewMail());
		registerPage.enterPhoneNo(prop.getProperty("phono"));
		registerPage.enterPassword(prop.getProperty("pass"));
		registerPage.enterConfPassword(prop.getProperty("conpass"));
		registerPage.selectNewsLetterOption();
		registerPage.clcickAgree();
		accountSucessPage = registerPage.clickContinueButtonOnRegisterPage();
		accountSucessPage.clcikContinueButtononAccountSucessPage();
		myAccountPage = accountSucessPage.getMyAccountPage();
		newsLetterSubscriptionPage = myAccountPage.clickOnSubScribeOrUnSubscribeToNewselecterOption();
		Assert.assertTrue(newsLetterSubscriptionPage.isNewsletterYesoptionisDisplay());

	}

	@Test(priority = 4)
	private void verifyRegisteringUsingAllFields() {
		registerPage.enterFirstName(prop.getProperty("firstname"));
		registerPage.enterLastName(prop.getProperty("lastname"));
		registerPage.enterEmailAddress(generateNewMail());
		registerPage.enterPhoneNo(prop.getProperty("phono"));
		registerPage.enterPassword(prop.getProperty("pass"));
		registerPage.enterConfPassword(prop.getProperty("conpass"));
		registerPage.selectNewsLetterOption();
		registerPage.clcickAgree();
		accountSucessPage = registerPage.clickContinueButtonOnRegisterPage();
		accountSucessPage.clcikContinueButtononAccountSucessPage();
		myAccountPage = accountSucessPage.getMyAccountPage();
		newsLetterSubscriptionPage = myAccountPage.clickOnSubScribeOrUnSubscribeToNewselecterOption();
		newsLetterSubscriptionPage.selectNewletterNoOption();
		Assert.assertTrue(newsLetterSubscriptionPage.isNewsletterNoOptionisSelected());

	}

	@Test(priority = 5)
	private void verifyPrivacyPolicySelectionStatusInRegisterAccountPage() {

		Assert.assertFalse(registerPage.isPrivacyPolicySelectionStatusisSelected());

	}

}
