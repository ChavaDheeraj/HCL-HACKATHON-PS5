package tests;

import base.BaseTest;
import org.testng.annotations.*;
import pages.WebTablePage;
import utils.ExcelReader;

public class WebTableTest extends BaseTest {

    @Test(dataProvider = "data")
    public void testTable(String fn, String ln) {
        WebTablePage p = new WebTablePage();
        p.open();
        p.addRecord(fn, ln);
        p.search(fn);
        p.delete();
        p.paginate();
    }

    @DataProvider
    public Object[][] data() {
        return ExcelReader.getData("WebTable");
    }
}