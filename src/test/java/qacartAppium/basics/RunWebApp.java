package qacartAppium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.remote.AutomationName;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.Test;
import io.appium.java_client.AppiumDriver;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;



public class RunWebApp {
    @Test
    public void openWebApp() throws MalformedURLException, URISyntaxException {

        WebDriverManager.chromedriver().setup();
        String chromeDriverPath = WebDriverManager.chromedriver().getDownloadedDriverPath();
        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                //.setAppPackage("com.android.chrome")
                .withBrowserName("Chrome")
                .setChromedriverExecutable(chromeDriverPath)
                .noReset();


        AndroidDriver driver = new AndroidDriver(
                new URI("http://127.0.0.1:4723").toURL(), options
        );

        driver.get("https://www.yahoo.com");
        String title = driver.getTitle();
        System.out.println(title);
        driver.findElement(By.name("p")).sendKeys("adidas");




    }
}
