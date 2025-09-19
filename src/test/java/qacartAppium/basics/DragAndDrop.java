package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;

public class DragAndDrop {
    @Test
    public void dragAndDrop() throws IOException, InterruptedException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.google.android.deskclock")
                .setAppActivity("com.android.deskclock.DeskClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

        driver.findElement(By.xpath("//android.widget.TextView[@text=\"Alarm\"]")).click();
        driver.findElement(AppiumBy.accessibilityId("Add alarm")).click();

        WebElement hour4= driver.findElement(AppiumBy.accessibilityId("4"));
        WebElement hour10= driver.findElement(AppiumBy.accessibilityId("10"));

        Actions actions = new Actions(driver);
        actions.clickAndHold(hour4).moveToElement(hour10).release().build().perform();


        WebElement min00= driver.findElement(AppiumBy.accessibilityId("0"));
        WebElement min30= driver.findElement(AppiumBy.accessibilityId("30"));

        actions.dragAndDrop(min30, min00).build().perform();
        driver.findElement(AppiumBy.xpath("//*[@text='OK']")).click();

        Thread.sleep(1000);


        File snapShot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(snapShot, new File("images/testcase1.png"));
    }
}
