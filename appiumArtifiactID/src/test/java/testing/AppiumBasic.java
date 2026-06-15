package testing;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.testng.annotations.Test;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class AppiumBasic {


	
	@Test
	public void AppiumTest() throws MalformedURLException {

//		AppiumDriverLocalService serivce = new AppiumServiceBuilder()
//				.withAppiumJS(new File("/Users/azadpratapsingh/.nvm/versions/node/v20.20.2/lib/node_modules/appium/build/lib/main.js"))
//				.withIPAddress("127.0.0.1")
//				.usingPort(4723)
//				.build();
//		serivce.start();


		UiAutomator2Options options= new UiAutomator2Options();
		options.setDeviceName("Pixel 4a");
		options.setApp("/Users/azadpratapsingh/Desktop/Frameworks and tools/appium/appiumArtifiactID/src/test/resources/resources/ApiDemos-debug.apk");
		AndroidDriver driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), options);

		driver.findElement(AppiumBy.accessibilityId("Preference")).click();
		
	}
	

}
