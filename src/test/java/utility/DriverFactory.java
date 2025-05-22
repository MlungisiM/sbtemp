package utility;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DriverFactory {

    public WebDriver initDriver() {
        WebDriverManager.chromedriver().setup(); // Handles the binary for you
        return new ChromeDriver();
    }
}
