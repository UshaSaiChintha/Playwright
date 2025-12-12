package pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private Page page;
    private final String dashboardText = "h6.oxd-text";

    public HomePage(Page page){
        this.page = page;
    }

    public String getDashboardText(){
        return page.textContent(dashboardText);
    }
}
