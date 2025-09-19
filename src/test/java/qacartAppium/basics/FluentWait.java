package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class FluentWait<A extends AppiumDriver> {

    @Test
    public void fluentWait() throws MalformedURLException {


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




        Wait<AndroidDriver> wait = new org.openqa.selenium.support.ui.FluentWait<>(driver)
                .pollingEvery(Duration.ofSeconds(1))
                .withTimeout(Duration.ofSeconds(20))
                .ignoring(NoSuchElementException.class);
        var searchTextbox = AppiumBy.id("com.google.android.deskclock:id/search_src_text");
        WebElement citiesTextBox = wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(searchTextbox)));
        citiesTextBox.sendKeys("egypt");

    }
}
