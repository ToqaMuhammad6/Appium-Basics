package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Scroll {
    @Test
    public void createAlarm() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

        driver.findElement(AppiumBy.accessibilityId("More options")).click();
        driver.findElement(AppiumBy.xpath("//*[@text='Settings']")).click();

        //driver.findElement(AppiumBy.androidUIAutomator( "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Night mode\"))")).click();

        driver.findElement(AppiumBy.androidUIAutomator( "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Timer sound\"))")).click();


    }
}
