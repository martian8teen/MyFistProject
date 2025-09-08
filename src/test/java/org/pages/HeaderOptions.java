package org.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.root.RootPage;

public class HeaderOptions extends RootPage{
	public HeaderOptions(WebDriver driver) {
    super(driver);
    this.driver=driver;
    PageFactory.initElements(driver, this);
	}
	@FindBy(xpath = "//span[@class='hidden-xs hidden-sm hidden-md'][text()='My Account']")
	private WebElement myAccountDropes;
	@FindBy(linkText="Register")
	private WebElement register;
	@FindBy(linkText="Login")
	private WebElement login;
	@FindBy(name="search")
	private WebElement searchProduct;
	@FindBy(xpath="//button[@class='btn btn-default btn-lg']")
	private WebElement searchButton;
	public SearchResultPage clcikTheSearchButton() {
	searchButton.click();
	return new  SearchResultPage(driver);
	}
	public void searchField(String productname) {
		elementUtilies.enterTextIntoElement(searchProduct, productname);
	}
	public LoginPage clcikLogin() {
		elementUtilies.clickOnElement(login);
	   return new LoginPage(driver);
	}
	public void clickOnMyAccount() {
		elementUtilies.clickOnElement(myAccountDropes);
	}	
	public RegisterAccountPage clickOnRegister() {
		elementUtilies.clickOnElement(register);
		return new RegisterAccountPage(driver);
		
	}
    
	}

