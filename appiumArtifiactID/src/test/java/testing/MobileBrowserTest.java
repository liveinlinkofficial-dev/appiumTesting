package testing;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.testng.annotations.Test;

public class MobileBrowserTest extends  BrowserBaseTest{


    @Test
    public void browserTest(){
        driver.get("https://google.com");
       System.out.println(driver.getTitle());
       driver.findElement(By.name("q")).sendKeys("Rahul shetty");
       driver.findElement(By.name("q")).sendKeys(Keys.ENTER);
    }


}
