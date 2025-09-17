package POM.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import POM.TestComponents.BaseTest;
import POM.pageobjects.CartPage;
import POM.pageobjects.CheckoutPage;
import POM.pageobjects.ConfirmationPage;
import POM.pageobjects.LandingPage;
import POM.pageobjects.OrdersPage;
import POM.pageobjects.ProductCatalogue;
import io.github.bonigarcia.wdm.WebDriverManager;
import junit.framework.Assert;

public class TestcaseTest extends BaseTest {
	
	String productName = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups={"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws IOException, InterruptedException {


		
	
		
		//WebDriverManager.chromedriver().setup();
		//WebDriver driver = new ChromeDriver();
		//driver.manage().window().maximize();				
		//LandingPage landingPage = new LandingPage(driver);		
		//landingPage.goTo();		
		//LandingPage landingPage = launchApplication();
		
		
		ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email") ,input.get("password"));
		//ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		List<WebElement> products = productCatalogue.getProductsList();
		productCatalogue.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalogue.goToCartPage();
		//CartPage cartPage = new CartPage(driver);
		Boolean match = cartPage.VerifyProductDisplay(productName);
		//Assert.assertTrue(match);
		CheckoutPage checkoutPage = cartPage.goToCheckout();
		checkoutPage.selectCountry("India");
		ConfirmationPage confirmationpage = checkoutPage.submitOrder();
		String confirmMessage = confirmationpage.getconfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		
		
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		//wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".mb-3")));
		//List<WebElement> products = driver.findElements(By.cssSelector(".mb-3"));
		
		//WebElement prod= products.stream().filter(product->product.findElement(By.cssSelector("b")).getText().equals(productName))
		//.findFirst().orElse(null);
		//prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
		
	}
	
	
	@Test(dependsOnMethods= {"submitOrder"})
	public void OrderHistoryTest() throws InterruptedException {
		
		ProductCatalogue productCatalogue = landingPage.loginApplication("prakriti2025@gmail.com", "Prak@123");
		OrdersPage ordersPage = productCatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.verifyOrderDisplay(productName));
		
		
	}
	
	/*@DataProvider
	public Object[][] getData() throws IOException{
		
		List<HashMap<String,String>> data = getJsonDataToMap("C:\\Users\\vansh\\eclipse-workspace\\PageObjectModel\\src\\test\\java\\POM\\data\\PurchaseOrder.json");
		return new Object[][]  {{data.get(0)} , {data.get(1)}};
		
	//}
	
*/
	
	
	 @DataProvider                                                     //(METHOD 2)
	public Object[][] getData() {
	
		
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "prakriti2019@gmail.com");
		map.put("password", "Prak@123");
		map.put("product", "ZARA COAT 3");
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "prakriti2020@gmail.com");
		map1.put("password", "Prak@123");
		map1.put("product", "ADIDAS ORIGINAL");
		return new Object [][] {{map}, {map1}};

		
	}
	
	
	
	//@DataProvider                                                            //(METHOD 1)
	//public Object[][] getData() {
		
		//return new Object[][] {{"prakriti2019@gmail.com","Prak@123","ZARA COAT 3"},
			//{"prakriti2020@gmail.com", "Prak@123", "ADIDAS ORIGINAL"}};
	//}
	

}
