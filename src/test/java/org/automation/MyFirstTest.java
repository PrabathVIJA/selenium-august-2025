package org.automation;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

import org.automation.pom.base.BaseTest;
import org.automation.pom.objects.BillingAddress;
import org.automation.pom.objects.Product;
import org.automation.pom.objects.User;
import org.automation.pom.pages.CartPage;
import org.automation.pom.pages.CheckOutPage;
import org.automation.pom.pages.HomePage;
import org.automation.pom.pages.StorePage;
import org.automation.pom.utils.JacksonUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Issue;
import io.qameta.allure.Link;
import io.qameta.allure.Story;
@Epic("payment test class")
public class MyFirstTest extends BaseTest {
	//hey
	@Story("without logging in")
	 @Link(name = "Website", url = "https://askomdch.com/")
	@Issue("ISSUE-123")
	@Description("This is the Description")
	@Test(description = "Testing guest checkOut using Direct bank transfer")
	public void guestCheckOutUsingDirectBankTransfer() throws InterruptedException, IOException {
		BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",
				BillingAddress.class);
		Product product = new Product(1215);
		HomePage homePage = new HomePage(driver);
		homePage.loading();
		StorePage storePage = homePage.clickStoreMenuLink();
		System.out.println(storePage.isLoaded());
		storePage.enterTxtInSearchFld("blue").clickSearchBtn();
		assertEquals(storePage.getTitle(), "Search results: “blue”");
	
		
		storePage.clickToAddBtn(product.getName());

		CartPage cartPage = storePage.clickViewShppingCartBtn();
		CheckOutPage checkOutPage = cartPage.clickProceedToChckOutBtn();
		checkOutPage.setBillingAddress(billingAddress).directBankTransferTransfer().clickPlaceOrderButton();

		assertEquals(checkOutPage.getNotice(), "Thank you. Your order has been received.");

	}
	@Story("with logging in")
	@Test
	public void withLogin() throws InterruptedException, IOException {

		BillingAddress billingAddress = JacksonUtils.deserializeJson("myBillingAddress.json",
				BillingAddress.class);
		Product product = new Product(1215);
		User user = new User("Roman", "Roman@123");
		HomePage homePage = new HomePage(driver);
		homePage.loading();
		StorePage storePage = homePage.clickStoreMenuLink();
		storePage.enterTxtInSearchFld("blue").clickSearchBtn();
		assertEquals(storePage.getTitle(), "Search results: “blue”");
		storePage.clickToAddBtn(product.getName());

		CartPage cartPage = storePage.clickViewShppingCartBtn();
		CheckOutPage checkOutPage = cartPage.clickProceedToChckOutBtn();

		checkOutPage.Login(user).setBillingAddress(billingAddress).directBankTransferTransfer().clickPlaceOrderButton();
		

		assertEquals(checkOutPage.getNotice(), "Thank you. Your order has been received.");

	}

}
