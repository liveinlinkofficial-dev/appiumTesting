package testing.iosTesting;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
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

public class IosBaseTest {
    public  IOSDriver driver;
    public AppiumDriverLocalService serivce;

    @BeforeClass
    public void configureAppium() throws MalformedURLException {
        serivce = new AppiumServiceBuilder()
                .withAppiumJS(new File("/Users/azadpratapsingh/.nvm/versions/node/v20.20.2/lib/node_modules/appium/build/lib/main.js"))
                .withIPAddress("127.0.0.1")
                .usingPort(4723)
                .build();
        serivce.start();


XCUITestOptions options = new XCUITestOptions();
options.setDeviceName("iPhone 17 Pro");
options.setApp("/Users/azadpratapsingh/Library/Developer/Xcode/DerivedData/UIKitCatalog-biodnxmnctlnalbretbmvzqrnpid/Build/Products/Debug-iphonesimulator/UIKitCatalog.app");
options.setPlatformVersion("26.5");
//appium - Webdriver Agent - > IOS Apps.
options.setWaitForIdleTimeout(Duration.ofSeconds(20));

        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    }

    @AfterClass
    public void tearDown(){
        driver.quit();
        serivce.stop();
    }
}