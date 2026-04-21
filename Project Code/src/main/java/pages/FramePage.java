package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class FramePage extends BasePage {

    By frame = By.id("frame1");
    By text = By.id("sampleHeading");

    public void open() {
        driver.get("https://demoqa.com/frames");
    }

    public void switchFrame() {
        driver.switchTo().frame(driver.findElement(frame));
        WaitHelper.waitFor(text);
    }

    public void back() {
        driver.switchTo().defaultContent();
    }
}