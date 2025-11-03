package steps;

import io.qameta.allure.Step;
import page.LoginPage;

public class LoginPageSteps {
    private LoginPage loginPage;

    public LoginPageSteps(LoginPage page)
    {
        loginPage = page;
    }

    @Step("Login user: fill fields and click Enter button")
    public void login(String email, String password)
    {
        loginPage.fillEmail(email);
        loginPage.fillPassword(password);
        loginPage.clickEnterBtn();
    }
}
