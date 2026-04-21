package pages;

import base.BasePage;
import driver.DriverFactory;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class AlertPage extends BasePage {

	By menu = By.xpath("//h5[text()='Alerts, Frame & Windows']");
	By alerts = By.xpath("//span[text()='Alerts']");
	By browser = By.xpath("//span[text()='Browser Windows']");
 
    By alertBtn = By.xpath("//button[@id='alertButton']");
    By confirmBtn = By.xpath("//button[@id='confirmButton']");
    By promptBtn = By.xpath("//button[@id='promtButton']");

    By confirmText = By.xpath("//span[@id='confirmResult']");
    By promptText = By.xpath("//span[@id='promptResult']");

    By tabBtn = By.xpath("//button[@id='tabButton']");
    By windowBtn = By.xpath("//button[@id='windowButton']");
    By headingText = By.xpath("//h1[@id='sampleHeading']");

    public void open() {
        WaitHelper.safeClick(menu);
        WaitHelper.safeClick(alerts);
    }
    public void openAlerts() {
        WaitHelper.safeClick(menu);
        WaitHelper.safeClick(alerts);
    }

    public void openBrowser() {
        WaitHelper.safeClick(menu);
        WaitHelper.safeClick(browser);
    }
    public void simpleAlert() {
        WaitHelper.safeClick(alertBtn);
        DriverFactory.getDriver().switchTo().alert().accept();
    }

    public void confirmDismiss() {
        WaitHelper.safeClick(confirmBtn);
        DriverFactory.getDriver().switchTo().alert().dismiss();
    }

    public void prompt(String text) {
        WaitHelper.safeClick(promptBtn);
        DriverFactory.getDriver().switchTo().alert().sendKeys(text);
        DriverFactory.getDriver().switchTo().alert().accept();
    }

    public void newTab() {
        WaitHelper.safeClick(menu);
        WaitHelper.safeClick(browser);
        WaitHelper.safeClick(tabBtn);

        for (String w : driver.getWindowHandles()) {
            driver.switchTo().window(w);
        }
    }
}