package hihi;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SelItroduction {
	public static void main(String[] args) {
	//invoking browser
	//Chrome - ChromeDrviver >> methods close get
	//Firefox - FirefoxDriver >> methods close get
	// Safari - SafariDriver >> methods close get
	// WedDriver methods + Class methods
		
	// Chromedriver.exe >> Chrome browser Selenium Manager 
	// Step to invoke ChromeDriver
		// chromedriver.exe >> Chrome browser
		// webdriver.chrome.driver >> Value of path
	System.setProperty("webdriver.chrome.driver", "C:\\Users\\thutam.nghiemthi\\Documents\\chromedriver.exe");
	WebDriver driver = new ChromeDriver();
	driver.get("https://www.canalplus.com/");
	
	
	
	
	}
	
}
