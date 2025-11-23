package test;

import org.apache.commons.io.FileUtils;
import org.junit.Test;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class TestScreenshot {

    @Test
    public void Test1() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");

        String datetime = new SimpleDateFormat("_yyyyddMM_hhmmss").format(new Date());

        TakesScreenshot ts = (TakesScreenshot) driver;
        File srcFILE = ts.getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(srcFILE,new File("Screenshots/img"+datetime+".png"));

    }
}