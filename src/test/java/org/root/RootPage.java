package org.root;

import org.openqa.selenium.WebDriver;
import org.util.ElementUtiles;

public class RootPage {
	public WebDriver driver;
	public ElementUtiles elementUtilies;
	public RootPage(WebDriver driver) {
		this.driver=driver;
		elementUtilies = new ElementUtiles(driver);
		
	}

}
