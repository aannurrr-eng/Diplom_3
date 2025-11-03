import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import page.LoginPage;
import page.RegisterPage;
import steps.RegisterPageSteps;

import static data.TestData.*;
import static org.junit.Assert.assertTrue;
import static steps.UserSteps.deleteUser;

public class TestRegister extends BaseTest {

    private LoginPage loginPage;
    private RegisterPage registerPage;
    private RegisterPageSteps registerPageSteps;
    private User user;

    @Before
    public void setupRegister()
    {
        loginPage = new LoginPage(driver);
        registerPage = new RegisterPage(driver);
        registerPageSteps = new RegisterPageSteps(registerPage);
        user = new User(genEmail(), genPassword(), genName());
    }

    @After
    public void tearDownRegister()
    {
        deleteUser(user);
    }

    @Test
    public void testSignUp()
    {
        mainPage.clickAccountBtn();
        loginPage.clickSignUpLink();
        registerPageSteps.register(user.getName(), user.getEmail(), user.getPassword());
        assertTrue(loginPage.isPageLoaded());
    }

    @Test
    public void testSignUpWithWrongPassword()
    {
        mainPage.clickAccountBtn();
        loginPage.clickSignUpLink();
        registerPageSteps.register(user.getName(), genEmail(), genWrongPassword());
        assertTrue(registerPage.hasErrorWrongPassword());
    }
}
