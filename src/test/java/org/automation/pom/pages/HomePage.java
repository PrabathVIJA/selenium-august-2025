package org.automation.pom.pages;

import org.automation.pom.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.PageFactory;


import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
	
//	private final By storeMenuLink = By.xpath("//li[@id='menu-item-1227']//a[@class='menu-link'][normalize-space()='Store']");
	@FindBy(how=How.XPATH, using="//li[@id='menu-item-1227']//a[@class='menu-link'][normalize-space()='Store']") 
	private WebElement storeMenuLink;

	public HomePage(WebDriver driver) {
		super(driver);
		PageFactory.initElements(driver, this);

		
	}
	public void loading()
	{
		load();
		
		System.out.println(wait.until(ExpectedConditions.titleContains("AskOmDch – Become a Selenium automation expert!")));
		}

	public StorePage clickStoreMenuLink()
	{  
		wait.until(ExpectedConditions.elementToBeClickable(storeMenuLink)).click();
		return new StorePage(driver);
	}
}
