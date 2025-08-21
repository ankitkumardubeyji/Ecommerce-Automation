package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

// This class contains all the resuable methods that may be used in other test classes
public class BaseClass {

	public static WebDriver driver; // to avoid conflict and make sure there exists only one driver in whole project
	
	public Logger logger;
	
	public Properties p;
	
	@BeforeClass(groups= {"Sanity","Regression","Master","datadriven"})
	@Parameters({"os","browser"})
	public void setup(String os , String browser) throws IOException
	{
		// Loading config.properties file
		FileReader file = new FileReader("./src//test/resources//config.properties");
		p = new Properties();
		p.load(file);
		
		logger = LogManager.getLogger(this.getClass());
		
		if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();
			if(os.equalsIgnoreCase("windows")) {
				capabilities.setPlatform(Platform.WIN11);
			}
			else if(os.equalsIgnoreCase("mac")) {
				capabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux")) {
				capabilities.setPlatform(Platform.LINUX);
			}
			else {
				System.out.println("No matching os");
				return;
			}
			
			// browser
			
			switch (browser.toLowerCase()) {
		    case "chrome":
		        capabilities.setBrowserName("chrome");
		        break;

		    case "edge":
		        capabilities.setBrowserName("MicrosoftEdge");
		        break;

		    case "firefox":
		        capabilities.setBrowserName("firefox");
		        break;

		    default:
		        throw new IllegalArgumentException("Unsupported browser: " + browser);
			}
			
			driver = new RemoteWebDriver(
				    new URL("http://localhost:4444/wd/hub"), 
				    capabilities
				);
		}
		
		else {
			switch(browser.toLowerCase()) {
			case "chrome": driver=new ChromeDriver();break;
			case "edge": driver = new EdgeDriver(); break;
			case "firefox" : driver = new FirefoxDriver(); break;
			default:System.out.println("Invalid browser");return;
			}
		}
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appURL2"));
		driver.manage().window().maximize();
	}
	
	@AfterClass(groups= {"Sanity","Regression","Master","datadriven"})
	public void tearDown()
	{
		driver.quit();
	}
	

	public String randomeString()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomeNumber()
	{
		String generatedString=RandomStringUtils.randomNumeric(10);
		return generatedString;
	}
	
	public String randomAlphaNumeric()
	{
		String str=RandomStringUtils.randomAlphabetic(3);
		String num=RandomStringUtils.randomNumeric(3);
		
		return (str+"@"+num);
	}
	
	// Method to capture a screenshot during test execution
	public String captureScreen(String tname) throws IOException {

	    // Generate a timestamp in the format "yyyyMMddhhmmss" (e.g., 20250731143022)
	    // This helps in uniquely naming the screenshot files to avoid overwriting
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

	    // Take a screenshot using Selenium WebDriver's TakesScreenshot interface
	    // Cast the WebDriver instance to TakesScreenshot to access screenshot functionality
	    TakesScreenshot takesScreenshot = (TakesScreenshot) driver;

	    // Capture the screenshot and store it temporarily in a File object
	    File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

	    // Construct the target file path where the screenshot will be saved
	    // Example: "C:\YourProject\screenshots\testName_20250731143022.png"
	    String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tname + "_" + timeStamp + ".png";

	    // Create a new File object for the target file path
	    File targetFile = new File(targetFilePath);

	    // Rename (or move) the temporary source file to the desired target path
	    // This effectively saves the screenshot in the "screenshots" directory
	    sourceFile.renameTo(targetFile);

	    // Return the full path of the saved screenshot
	    // This can be used for attaching to reports or logging purposes
	    return targetFilePath;
	}
}

