package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest {

    @Test
    public void getTitle(){
        page.navigate("https://www.google.com/ncr");

        if(page.isVisible("button:has-text('Accept all')"))
            page.click("button:has-text('Accept all')");

        System.out.println(page.title());


    }
}
