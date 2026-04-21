package tests;

import base.BaseTest;
import org.testng.annotations.*;
import pages.FormPage;
import utils.ExcelReader;

public class FormTest extends BaseTest {

    @Test(dataProvider = "data")
    public void testForm(String fn, String ln, String mail, String gender,
                         String mob, String dob, String sub, String hobby, String addr) {

        FormPage p = new FormPage();
        p.open();
        p.fillForm(fn, ln, mail, gender, mob, dob, sub, hobby, addr);
        p.submit();
    }

    @Test
    public void testRadioCheckbox() {

        FormPage p = new FormPage();
        p.open();

        p.fillForm("A","B","a@a.com","Male",
                "9999999999","04/21/2026","Maths","Sports","Hyd");
    }

    @Test
    public void testEmpty() {

        FormPage p = new FormPage();
        p.open();
        p.emptySubmit();
    }

    @DataProvider
    public Object[][] data() {
        return ExcelReader.getData("Form");
    }
}