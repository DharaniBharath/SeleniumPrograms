import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Openingthrbrowser {

    public static void main(String[] args) {
        String browser = "chrome";  // change to firefox / edge
        WebDriver driver = launchBrowser(browser);

        if (driver != null) {
            driver.get("https://www.google.com");
            System.out.println("Opened: " + driver.getTitle());
            driver.quit();
        }
    }

    // Method to initialize driver based on browser
    public static WebDriver launchBrowser(String browser) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "chrome":
                driver = new ChromeDriver();
                break;

            case "firefox":
                driver = new FirefoxDriver();
                break;

            case "edge":
                driver = new EdgeDriver();
                break;

            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        return driver;
    }



}







