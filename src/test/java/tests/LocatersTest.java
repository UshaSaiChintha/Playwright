package tests;

import base.BaseTest;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import org.testng.annotations.Test;

public class LocatersTest extends BaseTest {

    @Test
    public void locatersTest(){
        page.navigate("https://trytestingthis.netlify.app/");

//        using ID
        page.locator("#fname").fill("Usha Sai");

//        using attribute name
        page.locator("input[name='lname']").fill("Chintha");
//        page.pause();

//        page.locator("input[value='female']").check();
//        page.pause();

//        using nth element
        page.locator("input[type='radio']").nth(1).check();
//        page.pause();

        page.locator("select#option").selectOption("option 3");
//        page.pause();

//        adding multiple attributes
//        page.locator("input[type='checkbox'][value='Option 3']").check();
//        page.pause();

//        via label
        page.getByLabel("Option 1").check();
//        page.pause();

//        using XPath
        page.locator("//input[@type='date']").fill("2025-11-11");
//        page.pause();

//        via visible text
        page.getByText(" Your Sample Alert Button!").click();
//        page.pause();

//        role selector for assessibility
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
//         selects -> <button>Submit</button> or <div role="button" aria-label="Submit">...</div>
        page.pause();

//        use id, name, value
//        use getByText() -> for buttons
//        use getByRole() -> for assessibility

    }

}
