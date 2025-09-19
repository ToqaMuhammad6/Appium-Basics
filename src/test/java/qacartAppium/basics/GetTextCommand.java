package qacartAppium.basics;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class GetTextCommand {
    @Test
    public void GetTextCommand() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.android.deskclock")
                .setAppActivity("com.android.deskclock.AlarmClock")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.findElement(AppiumBy.xpath("//android.widget.HorizontalScrollView/android.widget.LinearLayout/android.widget.LinearLayout[2]/android.widget.ImageView")).click();
        driver.findElement(AppiumBy.className("android.widget.ImageButton")).click();

        String elementText = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"miui:id/action_bar_title\"]")).getText();
        System.out.println(elementText);

        String elementAttribute = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"miui:id/action_bar_title\"]")).getAttribute("class");
        String elementChecked = driver.findElement(AppiumBy.xpath("//android.widget.TextView[@resource-id=\"miui:id/action_bar_title\"]")).getAttribute("checked");

        System.out.println(elementAttribute);
        System.out.println(elementChecked);
    }
}
