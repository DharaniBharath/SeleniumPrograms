import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;

public class Screenshots {
    public static void main(String[] args) throws IOException {

        WebDriver driver=new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get("https://omayo.blogspot.com/");


//       //With Utils
//        File src= driver.getScreenshotAs(OutputType.FILE);
//        File dest=new File("./Screenshot/bharath.png");
//        FileUtils.copyFile(src,dest);
//
//        //with fIle handler
//        File src1= driver.getScreenshotAs(OutputType.FILE);
//        File dest1=new File("./Screenshot/bharath1.png");
//        FileHandler.copy(src1,dest1); //will not creates the folder if it not created previosly

        //FullScreenshot using firefox
        File fx= ((FirefoxDriver)driver).getFullPageScreenshotAs(OutputType.FILE);
        FileHandler.copy(fx,new File("./Screenshot/firefoxfull.png"));


    }





}
