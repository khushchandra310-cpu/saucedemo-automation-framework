package Tests;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

	protected WebDriver driver;
	protected Properties prop;
	
	@BeforeMethod
	public void setup() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
		prop.load(fis);
		
		String BrowserName = prop.getProperty("browser").toLowerCase();
		
		switch(BrowserName) {
		case "chrome" -> driver = new ChromeDriver();
		case "firefox" -> driver = new FirefoxDriver();
        case "edge" -> driver = new EdgeDriver();
        default -> throw new IllegalArgumentException("Browser not supported: " + BrowserName);
		}
		driver.manage().window().maximize();
		int timeout = Integer.parseInt(prop.getProperty("timeout"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(timeout));
		driver.get(prop.getProperty("url"));
	}
	
	@AfterMethod
	public void tearDown() {
		if (driver != null) {
            driver.quit();
        }
	}
}
