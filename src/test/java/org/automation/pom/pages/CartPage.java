package org.automation.pom.pages;

import org.automation.pom.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
	
	private final By proceedToCheckOutBtn = By.xpath("//a[normalize-space()='Proceed to checkout']");

	public CartPage(WebDriver driver) {
		super(driver);
		
	}
	
	public CheckOutPage clickProceedToChckOutBtn() throws InterruptedException
	{
       
		
		driver.navigate().refresh();
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        wait.until(ExpectedConditions.elementToBeClickable(proceedToCheckOutBtn)).click();
		return new CheckOutPage(driver);
		
		
	}
	

}
