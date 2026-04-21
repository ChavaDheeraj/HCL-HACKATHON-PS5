package utils;

import driver.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;

import java.time.Duration;

public class WaitHelper {

    public static WebElement waitFor(By loc){
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(loc));
    }

    public static void type(By loc, String text){
        WebElement el = waitFor(loc);
        el.clear();
        el.sendKeys(text);
    }

    public static void safeClick(By loc){
        WebElement el = waitFor(loc);
        JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
        js.executeScript("arguments[0].scrollIntoView(true);", el);
        js.executeScript("window.scrollBy(0,-100)");
        js.executeScript("arguments[0].click();", el);
    }
}