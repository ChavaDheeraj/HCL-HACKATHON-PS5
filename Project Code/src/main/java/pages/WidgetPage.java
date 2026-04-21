package pages;

import base.BasePage;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import utils.WaitHelper;

public class WidgetPage extends BasePage {

    By dateInput = By.id("datePickerMonthYearInput");

    By slider = By.xpath("//input[@type='range']");

  
    public void setDate(String date) {
        DriverFactory.getDriver().get("https://demoqa.com/date-picker");
        WebElement input = WaitHelper.waitFor(dateInput);
        input.sendKeys(Keys.CONTROL + "a");
        input.sendKeys(date);
    }

    public void moveSlider() {
        DriverFactory.getDriver().get("https://demoqa.com/slider");
        WebElement s = WaitHelper.waitFor(slider);
        new Actions(DriverFactory.getDriver()).dragAndDropBy(s, 40, 0).perform();
    }

    By section1 = By.xpath("/html/body/div/div/div/div/div[2]/div/div/div[1]/h2/button");
    By section2 = By.xpath("/html/body/div/div/div/div/div[2]/div/div/div[2]/h2/button");
    By section3 = By.xpath("/html/body/div/div/div/div/div[2]/div/div/div[3]/h2/button");

    public void handleAccordion() {

        DriverFactory.getDriver().get("https://demoqa.com/accordian");

        WaitHelper.safeClick(section1);
        WaitHelper.safeClick(section1);

        WaitHelper.safeClick(section2);
        WaitHelper.safeClick(section3);
    
    }
}