import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumWebdriverCommands
{
    public static void main(String[] args) throws InterruptedException {

        WebDriver driver=new ChromeDriver();

        //maximize the window
        //driver.manage().window().maximize();

        //minimize the window
        //  driver.manage().window().minimize();

        //full screen the window
        //driver.manage().window().fullscreen();

        //open url
        driver.get("https://omayo.blogspot.com/");



        //finding the elements
        //driver.findElement(By.id("alert1")).click();
        //driver.findElement(By.name("q")).sendKeys("Bharath");
        //driver.findElement(By.className("dropbtn")).click();
        //driver.findElement(By.linkText("onlytestingblog")).click();
       // driver.findElement(By.partialLinkText("onlytesting")).click();
       // driver.findElement(By.cssSelector("input[value='Login'")).click();
        driver.findElement(By.xpath("//input[@value='Login']")).click();

        //driver.quit();


    }
}
