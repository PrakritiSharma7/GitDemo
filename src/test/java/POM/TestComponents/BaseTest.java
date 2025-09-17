package POM.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import POM.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingPage;
	
	public WebDriver initializeDriver() throws IOException {
		
		
		Properties prop = new Properties();
		FileInputStream Fis = new FileInputStream("C:\\Users\\vansh\\eclipse-workspace\\PageObjectModel\\src\\main\\java\\POM\\resources\\GlobalData.properties");
		prop.load(Fis);
		String browserName = System.getProperty("browser")
				!=null ?  System.getProperty("browser"): prop.getProperty("browser"); 
		// after null if condition is true it will return first condition and if it's false it will return second condition
		// This is java ternary method
		
		if(browserName.equalsIgnoreCase("chrome")) {
			WebDriverManager.chromedriver().setup();
			driver = new ChromeDriver();
		}
		
		else if(browserName.equalsIgnoreCase("edge")) {
			//some code
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //implicit wait
		driver.manage().window().maximize();
		return driver;
					
	}
	
	
	 // ATTACHING SCREENSHOT------------------------------------------------------------------------------------
	
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" +testCaseName+".png"); 
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir")+ "//reports//" +testCaseName+".png"; 
	}
	
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException {
		driver = initializeDriver();
		landingPage = new LandingPage(driver);
		landingPage.goTo();
		return landingPage;
			
		
	}
	public List<HashMap<String, String>> getJsonDataToMap(String filepath) throws IOException {
		
		
		//converting json to string
		String jsonContent = FileUtils.readFileToString(new File(filepath), StandardCharsets.UTF_8);
		
		// converting STring to Hashmap, we have to add dependency- jackson databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String,String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){
			
	});
		return data;
		
		// returning map and map1
		
	}
	

	//}
	
	@AfterMethod(alwaysRun=true)
	public void teardown() {
	    if (driver != null) {
	        driver.quit();  // closes entire Chrome process
	        driver = null;   // clears reference
	    }
	}
	


	}

