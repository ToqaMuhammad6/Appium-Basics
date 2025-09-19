package qacartAppium.basics;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.testng.annotations.Test;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

public class RunNativeApp {
    @Test
    public void openAppDevice() throws MalformedURLException {


        UiAutomator2Options options = new UiAutomator2Options()
                .setUdid("1401a8e6")
                .setPlatformName("Android")
                .setDeviceName("Android Device");
                //.setApp("C:\\Users\\Lenovo-\\IdeaProjects\\mobile-app\\QAcart-To-Do.apk");
        File app = new File("QAcart-To-Do.apk");
        options.setApp(app.getAbsolutePath());


        AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
    }



}
