package org.util;  
// Package name (like a folder). Helps organize classes.

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;   // Importing Selenium WebDriver class
import org.openqa.selenium.WebElement;  // Importing WebElement class (represents buttons, textboxes, etc.)
import org.openqa.selenium.io.FileHandler;

// Utility class to handle common element actions
public class ElementUtiles {
    
    WebDriver driver; 
    // Declaring WebDriver reference (this will be initialized through constructor)

    // Constructor - to initialize driver
    public ElementUtiles(WebDriver driver) {
        this.driver = driver; // 'this.driver' refers to class variable
    }

    // Method to get text from a WebElement
    public String getTextFromTheElement(WebElement element) {
        // getText() -> gets visible text from element
        // trim() -> removes spaces at start & end
        return element.getText().trim();
    }

    // Method to enter text into a WebElement (like textbox)
    public void enterTextIntoElement(WebElement element, String text) {
        // Before typing text -> check if element is visible & enabled
        if (isElementDisplayed(element) && isElementEnabledStatus(element)) {
            element.clear();        // Clear old text
            element.sendKeys(text); // Enter new text
        }
    }

    // Method to click on a WebElement
    public void clickOnElement(WebElement element) {
        // Before clicking -> check if element is visible & enabled
        if (isElementDisplayed(element) && isElementEnabledStatus(element)) {
            element.click(); // Perform click
        }
    }

    // Method to check if element is displayed on screen
    public boolean isElementDisplayed(WebElement element) {
        boolean b = false; // default false
        try {
            b = element.isDisplayed(); // check visibility
        } catch (Exception e) {
            e.printStackTrace(); // print error if element not found
        }
        return b; // return true/false
    }

    // Method to check if element is enabled (ready to interact)
    public boolean isElementEnabledStatus(WebElement element) {
        boolean b = false; // default false
        if (isElementDisplayed(element)) { // first check if visible
            b = element.isEnabled();       // then check if enabled
        }
        return b; // return true/false
    }

    // Method to check if element is selected (used for checkbox, radio button, dropdown)
    public boolean isElementSelected(WebElement element) {
        boolean b = false; // default false
        if (isElementDisplayed(element)) { // first check if visible
            b = element.isSelected();      // then check if selected
        }
        return b; // return true/false
    }
    public String takeScreenshot(WebDriver driver, String testName) {
        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcScreenshot = ts.getScreenshotAs(OutputType.FILE);

        // Use cross-platform safe path
        String folderPath = System.getProperty("user.dir") + File.separator + "ScreenShots";
        String filePath = folderPath + File.separator + testName + ".png";

        try {
            // Create folder if not exists
            File folder = new File(folderPath);
            if (!folder.exists()) {
                folder.mkdirs();
            }

            FileHandler.copy(srcScreenshot, new File(filePath));
        } catch (IOException e) {
            e.printStackTrace();
        }

        return filePath;
    }

}
