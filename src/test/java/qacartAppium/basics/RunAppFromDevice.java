package qacartAppium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

public class RunAppFromDevice {
    @Test
    public void openAppFromDevice() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.android.deskclock")
                .setAppActivity("com.android.deskclock.AlarmClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

        List<WebElement> menu = driver.findElements(By.className("android.widget.ImageView"));
        System.out.println(menu.size());
        menu.get(0).click();
        menu.get(1).click();
        menu.get(2).click();
        menu.get(3).click();



    }
}
