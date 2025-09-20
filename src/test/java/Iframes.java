import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Open page with iframe
        driver.get("https://www.w3schools.com/html/tryit.asp?filename=tryhtml_iframe");

        // Switch to outer iframe (by name/id or index)
        driver.switchTo().frame("iframeResult");

        // Inside first iframe → locate the inner iframe
        WebElement innerFrame = driver.findElement(By.tagName("iframe"));

        // Switch to inner iframe using WebElement
        driver.switchTo().frame(innerFrame);

        // Now we are inside inner iframe → interact with element
        WebElement heading = driver.findElement(By.tagName("h1"));
        System.out.println("Text inside inner iframe: " + heading.getText());

        // Switch back to parent frame (one level up)
        driver.switchTo().parentFrame();

        // Interact with something in outer iframe
        WebElement outerText = driver.findElement(By.tagName("p"));
        System.out.println("Text inside outer iframe: " + outerText.getText());

        // Switch back to main page (default content)
        driver.switchTo().defaultContent();

        // Verify we are back in main page
        System.out.println("Main page title: " + driver.getTitle());

        driver.quit();
    }



}
