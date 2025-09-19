package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class ExplicitWait {
    @Test
    public void explicitWait() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);


        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Clock\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("Cities")).click();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds((20)));
        WebElement citiesTextBox = wait.until(ExpectedConditions.elementToBeClickable(AppiumBy.id("com.google.android.deskclock:id/search_src_text")));
        citiesTextBox.sendKeys("egypt");
//        WebElement cities = driver.findElement(AppiumBy.accessibilityId("Cities"));
//        WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20)); //waits for specific element only before throwing error
//        wait.until(ExpectedConditions.visibilityOf(cities));


    }
}
