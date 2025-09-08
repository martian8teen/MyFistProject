package test;

import java.io.IOException;
import java.util.HashMap;

import org.base.Base;
import org.openqa.selenium.WebDriver;
import org.pages.HeaderOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.util.CommonUtils;
import org.util.MyXLSReader;

public class LoginTest extends Base {
	
  public WebDriver driver;
	@BeforeMethod
	public void setup() throws IOException {
		driver= openBrowserandApplicationUrl();
		headerOption = new HeaderOptions(driver);
		headerOption.clickOnMyAccount();
		loginPage = headerOption.clcikLogin();
	}

	@AfterMethod
	public void tearOut() {
		driver.quit();
	}

	@Test(priority = 1 ,dataProvider = "ValidCredentialSupplier")
	public void verifyLoginTheApplicationUsingValidCredentials(HashMap<String, String> map) {
	    loginPage.enterEmail(map.get("Email"));
	    loginPage.EnterPassword(map.get("Password"));
	    myAccountPage = loginPage.clcikSubmitButton();
	    rightCornerOption = myAccountPage.getRightCornerOption();
	    Assert.assertTrue(rightCornerOption.isUserLogin());
	    Assert.assertTrue(myAccountPage.didWeNavigateToMyAccountPage());
	}

	@DataProvider(name="ValidCredentialSupplier")
	public Object[][] testDataForLogin() {
	    MyXLSReader myXLSReader = new MyXLSReader("/src/test/resources/TestData.xlsx");
	    Object[][] data = CommonUtils.getTestData(myXLSReader, "LoginWithValidCredentials", "login");
	    return data;
	}

    
	@Test(priority = 2)
	public void verifyLoginTheApplicationUsingNonVaildCredentials() {
		loginPage.enterEmail(CommonUtils.generatingMailId());
		loginPage.EnterPassword(prop.getProperty("nonvalidpass"));
		loginPage.clcikSubmitButton();
		String alertText = loginPage.getWarningMessage();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(alertText, expectedWarning);
	}

	@Test(priority = 3)
	public void verifyLoginTheApplicationUsingnonValidEmailandValidPassword() {

		loginPage.enterEmail(CommonUtils.generatingMailId());
		loginPage.EnterPassword(prop.getProperty("nonvalidpass"));
		loginPage.clcikSubmitButton();
		String alertText = loginPage.getWarningMessage();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(alertText, expectedWarning);
	}

	@Test(priority = 4)
	public void verifyLoginTheApplicationUsingnValidEmailandnonValidPassword() {

		loginPage.enterEmail(prop.getProperty("emailid"));
		loginPage.EnterPassword(prop.getProperty("nonvalidpass"));
		loginPage.clcikSubmitButton();
		String alertText = loginPage.getWarningMessage();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(alertText, expectedWarning);
	}

	@Test(priority = 4)
	public void verifyLoginTheApplicationWithoutEnteringCredentials() {

		loginPage.clcikSubmitButton();
		String alertText = loginPage.getWarningMessage();
		String expectedWarning = "Warning: No match for E-Mail Address and/or Password.";
		Assert.assertEquals(alertText, expectedWarning);
	}
}
