package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class GetSizeCommand {
    @Test
    public void getSizeCommand() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.android.deskclock")
                .setAppActivity("com.android.deskclock.AlarmClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.findElement(AppiumBy.xpath("//android.widget.HorizontalScrollView/android.widget.LinearLayout/android.widget.LinearLayout[2]/android.widget.ImageView")).click();
        System.out.println(driver.findElement(AppiumBy.accessibilityId("Add clock")).getSize());
        System.out.println(driver.findElement(AppiumBy.id("com.android.deskclock:id/time_display")).getSize());

        // to lock and unlock your device
        /*driver.lockDevice();
        System.out.println(driver.isDeviceLocked());
        driver.unlockDevice();*/


        driver.terminateApp("com.android.deskclock");


        //driver.quit();

    }
}
