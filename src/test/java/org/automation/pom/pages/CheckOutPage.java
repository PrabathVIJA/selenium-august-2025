package org.automation.pom.pages;

import java.time.Duration;
import java.util.List;

import org.automation.pom.base.BasePage;
import org.automation.pom.objects.BillingAddress;
import org.automation.pom.objects.User;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CheckOutPage extends BasePage {

	private final By firstNamefld = By.id("billing_first_name");
	private final By lastNamefld = By.id("billing_last_name");
	private final By billingAddrssField = By.id("billing_address_1");
	private final By cityfld = By.id("billing_city");
	private final By postCodeFld = By.id("billing_postcode");
	private final By emailFld = By.id("billing_email");
	private final By placeOrderBtn = By.id("place_order");
	private final By successNotice = By.cssSelector(".woocommerce-notice");
	private final By clickToLoginBtn = By.xpath("//a[normalize-space()='Click here to login']");
	private final By emailLoginFld = By.id("username");
	private final By passwordFld = By.id("password");
	private final By loginBtn = By.name("login");
	private final By overLay = By.cssSelector("blockUIblockOverlay"); 
	private final By countryDropDown = By.id("billing_country");
	private final By stateDropDown = By.id("billing_state");
	private final By directBankTransferRadioBtn= By.id("payment_method_bacs")	;
	public CheckOutPage(WebDriver driver) {
		super(driver);

	}

	public CheckOutPage enterFirstName(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(firstNamefld));
		webElement.clear();
		webElement.sendKeys(str);

		return this;

	}

	public CheckOutPage enterLastName(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(lastNamefld));
		webElement.clear();
		webElement.sendKeys(str);
		return this;

	}
	
	public CheckOutPage selectCountry(String countryName)
	{
		Select select = new Select(driver.findElement(countryDropDown));
		select.selectByVisibleText(countryName);
		return this;
	}

	public CheckOutPage enterBillingAddressField(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(billingAddrssField));
		webElement.clear();
		webElement.sendKeys(str);
		return this;

	}

	public CheckOutPage enterCityField(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(cityfld));
		webElement.clear();
		webElement.sendKeys(str);
		return this;
	}
	
	public CheckOutPage selectState(String stateName)
	{
		Select select = new Select(driver.findElement(stateDropDown));
		select.selectByVisibleText(stateName);
		return this;
	}

	public CheckOutPage enterPostalCode(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(postCodeFld));
		webElement.clear();
		webElement.sendKeys(str);
		return this;
	}

	public CheckOutPage enterEmailField(String str) {
		WebElement webElement = wait.until(ExpectedConditions.visibilityOfElementLocated(emailFld));
		webElement.clear();
		webElement.sendKeys(str);
		return this;
	}

	public CheckOutPage clickPlaceOrderButton() {
		waitForOverlaysToDisappear(overLay);
		wait.until(ExpectedConditions.elementToBeClickable(placeOrderBtn)).click();
		return this;
	}

	public String getNotice() {

		return wait.until(ExpectedConditions.visibilityOfElementLocated(successNotice)).getText();

	}

	public CheckOutPage enterPassword(String password) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(passwordFld)).sendKeys(password);
		return this;
	}

	public CheckOutPage enterEmail(String mail) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(emailLoginFld)).sendKeys(mail);
		return this;
	}

	public CheckOutPage clickLogin() {
		wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
		return this;
	}

	public CheckOutPage setBillingAddress(BillingAddress billingAddress) {
		return enterFirstName(billingAddress.getFirstName()).enterLastName(billingAddress.getLastName()).selectCountry(billingAddress.getCountry())
				.enterBillingAddressField(billingAddress.getAdressLineOne()).enterCityField(billingAddress.getCity()).selectState(billingAddress.getState())
				.enterPostalCode(billingAddress.getPostalCode()).enterEmailField(billingAddress.getEmail());
	}

	public CheckOutPage Login(User user) throws InterruptedException {

		wait.until(ExpectedConditions.elementToBeClickable(clickToLoginBtn)).click();

		 enterEmail(user.getUserName()).enterPassword(user.getPassword()).clickLogin();
		 return this;
	
	}
	
	public CheckOutPage directBankTransferTransfer()
	{
		WebElement e = wait.until(ExpectedConditions.elementToBeClickable(directBankTransferRadioBtn));
		
		if(!e.isSelected())
		{
			
			e.click();
		}
		else
		{
			System.out.println(" Is selected");
		}
		return this;
	}

}
