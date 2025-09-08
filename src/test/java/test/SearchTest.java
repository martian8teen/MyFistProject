package test;

import java.io.IOException;

import org.base.Base;
import org.openqa.selenium.WebDriver;
import org.pages.HeaderOptions;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SearchTest extends Base {
  public	WebDriver driver;
	
	@BeforeMethod
	private void setUp() throws IOException {
		driver= openBrowserandApplicationUrl();
		headerOption = new HeaderOptions(driver);
	}

	@AfterMethod
	private void tearDown() {
		driver.quit();
	}

	@Test
	private void verifySearchingWithAnExistingProductName() {
		headerOption.searchField(prop.getProperty("existproductname"));
		searchPage = headerOption.clcikTheSearchButton();
		Assert.assertTrue(searchPage.existProductisDisplay());

	}

	@Test
	private void verifySearchingWithAnNonExistingProdect() {
		headerOption.searchField("nonexistproductname");
		searchPage = headerOption.clcikTheSearchButton();
		String expectedResult = "There is no product that matches the search criteria.";
         Assert.assertEquals(searchPage.getNoProductMessage(), expectedResult);
	}

	@Test
	private void verifysearchingwithoutProduct() {
		headerOption.searchField("nonexistproductname");
		searchPage = headerOption.clcikTheSearchButton();
		String expectedResult = "There is no product that matches the search criteria.";
         Assert.assertEquals(searchPage.getNoProductMessage(), expectedResult);
	}
}
