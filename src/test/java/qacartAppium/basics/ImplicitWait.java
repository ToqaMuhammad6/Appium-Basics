package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class ImplicitWait {
    @Test
    public void implicitWait() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2)); //waits for all elements before throwing error

        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Clock\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("Cities")).click();
        driver.findElement(AppiumBy.id("com.google.android.deskclock:id/search_src_text")).sendKeys("egypt");
    }
}
