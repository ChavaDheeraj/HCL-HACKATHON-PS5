package pages;

import base.BasePage;
import org.openqa.selenium.By;
import utils.WaitHelper;

public class FormPage extends BasePage {

    By forms = By.xpath("//h5[text()='Forms']");
    By practiceForm = By.xpath("//span[text()='Practice Form']");

    By firstName = By.id("firstName");
    By lastName = By.id("lastName");
    By email = By.id("userEmail");

    By genderMale = By.xpath("//label[text()='Male']");
    By hobbySports = By.xpath("//label[contains(text(),'Sports')]");

    By mobile = By.id("userNumber");
    By dobField = By.id("dateOfBirthInput");
    By subjectField = By.id("subjectsInput");
    By addressField = By.id("currentAddress");

    By submit = By.id("submit");

    By success = By.id("example-modal-sizes-title-lg");
    By error = By.xpath("//input[@id='firstName' and contains(@class,'was-validated')]");

    public void open() {
        WaitHelper.safeClick(forms);
        WaitHelper.safeClick(practiceForm);
    }

    public void fillForm(String fn, String ln, String mail, String gender,
                         String mob, String dob, String sub, String hobby, String addr) {

        WaitHelper.type(firstName, fn);
        WaitHelper.type(lastName, ln);
        WaitHelper.type(email, mail);

        WaitHelper.safeClick(genderMale);
        WaitHelper.safeClick(hobbySports);

        WaitHelper.type(mobile, mob);
        WaitHelper.type(dobField, dob);

        WaitHelper.type(subjectField, sub);
        WaitHelper.safeClick(By.xpath("//div[contains(@class,'subjects-auto-complete__option')]"));

        WaitHelper.type(addressField, addr);
    }

    public void submit() {
        WaitHelper.safeClick(submit);
    }

    public void emptySubmit() {
        WaitHelper.safeClick(submit);
    }

    public boolean isSuccess() {
        return driver.findElements(success).size() > 0;
    }

    public boolean isError() {
        return driver.findElements(error).size() > 0;
    }
}