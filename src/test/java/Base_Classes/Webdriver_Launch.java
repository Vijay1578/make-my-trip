package Base_Classes;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Webdriver_Launch {
	
	  public WebDriver  driver;
	  public String URL= null;
	
	
	public  WebDriver launchBrowser() throws IOException {
		Properties propertyFile= new Properties();
		String propertyFilePath= System.getProperty("user.dir")+"/src/main/java/Resources/Global_Resources.properties";
		FileInputStream propertyDataConvert= new FileInputStream(propertyFilePath);
		propertyFile.load(propertyDataConvert);
		String BrowserName= propertyFile.getProperty("Browser");
		this.URL= propertyFile.getProperty("Website_URL");
		if(BrowserName.equalsIgnoreCase("chrome")) {
			driver= new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return driver;
		}
		else if(BrowserName.equalsIgnoreCase("edge")) {
			String driverFilePath= System.getProperty("user.dir")+"/src/main/java/Resources/msedgedriver.exe";
			System.setProperty("webdriver.edge.driver", driverFilePath);
			EdgeOptions options = new EdgeOptions();
			driver= new EdgeDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return driver;
		}
		else if(BrowserName.equalsIgnoreCase("firefox")) {
			String driverFilePath= System.getProperty("user.dir")+"/src/main/java/Resources/geckodriver.exe";
			System.setProperty("webdriver.gecko.driver", driverFilePath);
			FirefoxOptions options = new FirefoxOptions();
			driver= new FirefoxDriver(options);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
			return driver;
		}
		else {
			System.out.println("Driver input is invalid");
		}
		return driver;
	}
	
	@BeforeTest
	public void LaunchWebsite() throws IOException {
		driver= launchBrowser();
		driver.get(URL);
	}
	
	public String ScreenShot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot screenShot= (TakesScreenshot)driver;
		File source= screenShot.getScreenshotAs(OutputType.FILE);
		File file= new File(System.getProperty("user.dir")+"/target/ScreenShot/"+testCaseName+".png");
		FileUtils.copyFile(source, file);
		String path=System.getProperty("user.dir")+"/target/ScreenShot/"+testCaseName+".png";
		return "file:///"+path;
	}
	
	@AfterTest
	public void closeWindow() throws InterruptedException {
		Thread.sleep(3000);
		driver.close();
	}
	

}
