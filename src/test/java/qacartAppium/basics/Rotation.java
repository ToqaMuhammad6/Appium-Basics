package qacartAppium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.ScreenOrientation;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

public class Rotation {

    @Test
    public void rotationPhone() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device")
                .setAppPackage("com.todoqacart")
                .setAppActivity("com.todoqacart.MainActivity")
                .noReset();


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

        driver.rotate(ScreenOrientation.LANDSCAPE);
        System.out.println("Orientation: " + driver.getOrientation());

        //driver.terminateApp("com.android.deskclock");

    }
}
