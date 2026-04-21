package utils;

import driver.DriverFactory;
import org.openqa.selenium.*;
import org.apache.commons.io.FileUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ScreenshotUtil {

    public static String capture(String testName) {

        try {
            TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
            File src = ts.getScreenshotAs(OutputType.FILE);

            String time = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            String path = "screenshots/" + testName + "_" + time + ".png";

            File dest = new File(path);
            dest.getParentFile().mkdirs();

            FileUtils.copyFile(src, dest);

            return path;

        } catch (Exception e) {
            return null;
        }
    }
}