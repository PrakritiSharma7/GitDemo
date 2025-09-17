package POM.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

import POM.TestComponents.BaseTest;
import POM.pageobjects.CartPage;
import POM.pageobjects.ProductCatalogue;
import junit.framework.Assert;
import org.testng.IRetryAnalyzer;

import org.testng.ITestResult;

public class errorValidationsTest extends BaseTest {
	
	@Test
	public void LoginErrorValidation() throws InterruptedException {
		
		landingPage.loginApplication("prakriti2025@gmail.com", "pree@123");
		Assert.assertEquals("email password", landingPage.geterrorMessage());
		//Assert.assertEquals(landingPage.geterrorMessage(), "Incorrect email or password.");
	}
	

@Test
	public void productErrorValidation() throws InterruptedException {
		String productName = "ZARA COAT 3";
		ProductCatalogue productCatalogue = landingPage.loginApplication("prakriti2025@gmail.com", "Prak@123");
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(productName);
		CartPage cartPage = productCatalogue.goToCartPage();
		//CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");
		Assert.assertFalse(match);
}
}
	



