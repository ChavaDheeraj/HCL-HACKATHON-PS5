package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class WebTablePage extends BasePage {

    By elements = By.xpath("//h5[text()='Elements']");
    By table = By.xpath("//span[text()='Web Tables']");

    By add = By.id("addNewRecordButton");
    By first = By.id("firstName");
    By last = By.id("lastName");
    By email = By.id("userEmail");
    By age = By.id("age");
    By salary = By.id("salary");
    By dept = By.id("department");
    By submit = By.id("submit");

    By search = By.id("searchBox");
    By delete = By.xpath("//span[contains(@id,'delete-record-')]");

    By next = By.xpath("//button[text()='Next']");
    By prev = By.xpath("//button[text()='Previous']");

    public void open() {
        WaitHelper.safeClick(elements);
        WaitHelper.safeClick(table);
    }

    public void addRecord(String fn, String ln) {
        WaitHelper.safeClick(add);
        WaitHelper.type(first, fn);
        WaitHelper.type(last, ln);
        WaitHelper.type(email, fn + "@test.com");
        WaitHelper.type(age, "25");
        WaitHelper.type(salary, "10000");
        WaitHelper.type(dept, "QA");
        WaitHelper.safeClick(submit);
    }

    public void search(String name) {
        WaitHelper.type(search, name);
    }

    public void delete() {
        WaitHelper.safeClick(delete);
    }

    public void paginate() {
        WaitHelper.safeClick(next);
        WaitHelper.safeClick(prev);
    }
}