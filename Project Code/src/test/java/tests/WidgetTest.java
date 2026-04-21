package tests;

import base.BaseTest;
import org.testng.annotations.Test;
import pages.WidgetPage;

public class WidgetTest extends BaseTest {

    @Test
    public void testWidgets() {

        WidgetPage p = new WidgetPage();

        p.setDate("01/21/2026");
        p.moveSlider();
        p.handleAccordion();
    }
}