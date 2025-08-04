package org.automation.pom.pages;

import org.automation.pom.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class StorePage extends BasePage {

	private final By searchField = By.id("woocommerce-product-search-field-0");
	private final By searchButton = By.xpath("//button[normalize-space()='Search']");
	private final By title = By.xpath("//h1[contains(text(),'Search results: “blue”')]");
	private final By addToCartBtn = By.xpath("//a[@aria-label='Add “Blue Shoes” to your cart']");
	private final By clickViewShoppingCartWithCount = By.cssSelector("div[class='site-primary-header-wrap ast-builder-grid-row-container site-header-focus-item ast-container'] span[class='count']");
	
	public StorePage(WebDriver driver) {
		super(driver);
	}
	
	public StorePage enterTxtInSearchFld(String str)
	{
		wait.until(ExpectedConditions.visibilityOfElementLocated(searchField)).sendKeys(str);
		return this;
	}
	
	public Boolean isLoaded()
	{
		return wait.until(ExpectedConditions.urlMatches("/store/"));
	}
	
	public void clickSearchBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

	}
	
	public String getTitle()
	{
		return wait.until(ExpectedConditions.visibilityOfElementLocated(title)).getText();
	}
	
	public void clickToAddBtn(String productName)
	{ 
		By addToCartBtn = By.xpath("//a[@aria-label='Add “" + productName + "” to your cart']");

		wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn)).click();
	}
	
	public CartPage clickViewShppingCartBtn()
	{
		wait.until(ExpectedConditions.elementToBeClickable(clickViewShoppingCartWithCount)).click();
		return new CartPage(driver);
	}
	
	
	

}
