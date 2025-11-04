package steps;

import io.qameta.allure.Step;
import page.RegisterPage;

public class RegisterPageSteps {
    private RegisterPage registerPage;

    public RegisterPageSteps(RegisterPage page)
    {
        registerPage = page;
    }

    @Step("Register user: fill fields and click SignUp button")
    public void register(String name, String email, String password)
    {
        registerPage.waitForFields();
        registerPage.fillName(name);
        registerPage.fillEmail(email);
        registerPage.fillPassword(password);
        registerPage.clickSignUpBtn();
    }
}
