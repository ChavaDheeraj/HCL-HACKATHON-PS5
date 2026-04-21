package tests;

import base.BaseTest;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import utils.WaitHelper;

public class AlertTest extends BaseTest {

	public void newTab() {

	    ChromeDriver chromeDriver = new ChromeDriver();
		chromeDriver.get("https://demoqa.com/browser-windows");

	    WaitHelper.safeClick(By.id("tabButton"));

	    for (String w : chromeDriver.getWindowHandles()) {
	        chromeDriver.switchTo().window(w);
	    }
	}
}