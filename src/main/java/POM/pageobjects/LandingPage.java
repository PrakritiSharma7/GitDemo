package POM.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import POM.AbstractComponents.AbstractComponent;

public class LandingPage extends AbstractComponent{
	
	WebDriver driver;
	
	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="div[role='alert']")
	//ng-star-inserted
	WebElement errorMessage;
	
	public ProductCatalogue loginApplication(String email, String password) throws InterruptedException {
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);
		submit.click();
		//Thread.sleep(3000);
		ProductCatalogue productCatalogue = new ProductCatalogue(driver);
		return productCatalogue;		
	}
	
	public String geterrorMessage() {
		
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo() {
		
		driver.get("https://rahulshettyacademy.com/client");
	}

}

