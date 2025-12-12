package pages;

import com.microsoft.playwright.Page;

// POM -
// Test Methods in test file
// Action Methods and Locators in pages

public class LoginPage {

    private Page page;

    private final String userNameInput = "input[name='username']";
    private final String passwordInput = "input[name='password']";
    private final String loginButton = "button[type='submit']";

    public LoginPage(Page page){
        this.page = page;
    }

    public void navigate(){
        page.navigate("https://opensource-demo.orangehrmlive.com/");
    }

    public void login(String username, String password){
        page.fill(userNameInput, username);
        page.fill(passwordInput, password);
        page.click(loginButton);
    }

}
