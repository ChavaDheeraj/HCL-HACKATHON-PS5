package base;

import driver.DriverFactory;
import org.testng.annotations.*;

public class BaseTest {

    @BeforeMethod
    public void setup() {
        DriverFactory.initDriver();
    }

    @AfterMethod
    public void teardown() {
        DriverFactory.quitDriver();
    }
}