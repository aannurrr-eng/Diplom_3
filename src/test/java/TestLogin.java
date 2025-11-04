import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import page.ForgotPasswordPage;
import page.LoginPage;
import page.RegisterPage;
import steps.LoginPageSteps;

import static data.TestData.*;
import static org.junit.Assert.assertTrue;
import static steps.UserSteps.createUser;
import static steps.UserSteps.deleteUser;

public class TestLogin extends BaseTest{

    private LoginPage loginPage;
    private LoginPageSteps loginPageSteps;
    private RegisterPage registerPage;
    private ForgotPasswordPage forgotPasswordPage;
    private User user;

    @Before
    public void setupLogin()
    {
        loginPage = new LoginPage(driver);
        loginPageSteps = new LoginPageSteps(loginPage);
        registerPage = new RegisterPage(driver);
        forgotPasswordPage = new ForgotPasswordPage(driver);
        user = new User(genEmail(), genPassword(), genName());
        createUser(user);
    }

    @After
    public void tearDownLogin()
    {
        deleteUser(user);
    }

    public void checkLogin()
    {
        loginPageSteps.login(user.getEmail(), user.getPassword());
        assertTrue(mainPage.isPageLoadedWithLogin());
    }

    //Через кнопку Войти в аккаунт
    @Test
    @DisplayName("Check login by Login button")
    @Description("Check successful login by Login button")
    public void testLoginByLoginBtn()
    {
        mainPage.clickLoginBtn();
        checkLogin();
    }

    //Через кнопку Личный кабинет
    @Test
    @DisplayName("Check login by Account button")
    @Description("Check successful login through Account page")
    public void testLoginByAccountBtn()
    {
        mainPage.clickAccountBtn();
        checkLogin();
    }

    //Через кнопку в форме регистрации
    @Test
    @DisplayName("Check login by Register form")
    @Description("Check successful login through Register form")
    public void testLoginByRegisterForm()
    {
        mainPage.clickLoginBtn();
        loginPage.clickSignUpLink();
        registerPage.clickEnterLink();
        checkLogin();
    }

    //Через кнопку в форме восстановления пароля
    @Test
    @DisplayName("Check login by ForgotPassword form")
    @Description("Check successful login through ForgotPassword page")
    public void testLoginByForgotPasswordForm()
    {
        mainPage.clickLoginBtn();
        loginPage.clickRecoverPasswordLink();
        forgotPasswordPage.clickEnterLink();
        checkLogin();
    }

}
