package testing;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;

public class BaseTest {
    public  AndroidDriver driver;
    public AppiumDriverLocalService serivce;

    @BeforeClass
    public void configureAppium() throws MalformedURLException {
        serivce = new AppiumServiceBuilder()
                .withAppiumJS(new File("/Users/azadpratapsingh/.nvm/versions/node/v20.20.2/lib/node_modules/appium/build/lib/main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        serivce.start();


        UiAutomator2Options options = new UiAutomator2Options();
//        options.setCapability("chromedriverAutodownload", true);
        options.setDeviceName("Pixel 4a");
        options.setChromedriverExecutable("/Users/azadpratapsingh/Desktop/Frameworks and tools/appium/appiumArtifiactID/src/test/resources/resources/chromedriver");
        options.setApp("/Users/azadpratapsingh/Desktop/Frameworks and tools/appium/appiumArtifiactID/src/test/resources/resources/General-Store.apk");
        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    public void scrollDown(){

        boolean canScrollMore;
        do{
            canScrollMore = (Boolean) ((JavascriptExecutor)driver)
                    .executeScript("mobile: scrollGesture", ImmutableMap.of("left",100, "top",100,"width",200,"height",200,"direction","down", "percent",3.0));
        }while(canScrollMore);
    }

    public void swipeAction(WebElement element, String direction){
        ((JavascriptExecutor)driver).executeScript("mobile:swipeGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"direction",direction, "percent",0.75));

    }

    public void longPress(WebElement element){
        ((JavascriptExecutor)driver).executeScript("mobile:longClickGesture", ImmutableMap.of("elementId",((RemoteWebElement)element).getId(),"duration", 2000));

    }

    public Double getFormattedAmount(String amount){
        return Double.parseDouble(amount.substring(1));
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
        serivce.stop();
    }
}