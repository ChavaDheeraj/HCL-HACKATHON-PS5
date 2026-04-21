package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends BaseTest {

    @Test
    public void testFrame() {
        FramePage p = new FramePage();
        p.open();
        p.switchFrame();
        p.back();
    }
}