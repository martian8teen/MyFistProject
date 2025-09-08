package org.base;

import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.pages.AccountSucessPage;
import org.pages.HeaderOptions;
import org.pages.LoginPage;
import org.pages.MyAccountPage;
import org.pages.NewsLetterSubscriptionPage;
import org.pages.RegisterAccountPage;
import org.pages.RightCornerOption;
import org.pages.SearchResultPage;
import org.util.CommonUtils;

public class Base {
	public WebDriver driver;
	public Properties prop;
	public RegisterAccountPage registerPage;
	public AccountSucessPage sucessPage;
	public RightCornerOption rightColumnption;
	public AccountSucessPage accountSucessPage;
	public MyAccountPage myAccountPage;
	public NewsLetterSubscriptionPage newsLetterSubscriptionPage;
    public HeaderOptions headerOption;
	public LoginPage loginPage;
	public RightCornerOption rightCornerOption;
	public SearchResultPage searchPage;
	public WebDriver openBrowserandApplicationUrl() throws IOException {
		prop=CommonUtils.LoadProperties();
		String browser = prop.getProperty("browser");
		if (browser.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equals("edgebrowser")) {
			driver = new EdgeDriver();
		}

		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		driver.get(prop.getProperty("url"));
		return driver;
	}

}
