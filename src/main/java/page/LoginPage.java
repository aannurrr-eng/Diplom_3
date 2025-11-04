package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage
{
    //Ссылка Зарегистрироваться
    private By signUpLink = By.xpath(".//a[text()='Зарегистрироваться']");

    //Поле Email
    private By emailInput = By.xpath(".//input[@name='name']");

    //Поле Пароль
    private By passwordInput = By.xpath(".//input[@name='Пароль']");

    //Кнопка Войти
    private By enterBtn = By.xpath(".//button[text()='Войти']");

    //Ссылка Восстановить пароль
    private By recoverPasswordLink = By.xpath(".//a[text()='Восстановить пароль']");

    public LoginPage(WebDriver driver)
    {
        super(driver);
    }

    @Step("Click SignUp Link")
    public void clickSignUpLink()
    {
        driver.findElement(signUpLink).click();
    }

    @Step("Check if login page loaded")
    public boolean isPageLoaded()
    {
        waitForLoading(signUpLink);
        return driver.findElement(signUpLink).isDisplayed();
    }

    @Step("Fill email field")
    public void fillEmail(String email)
    {
        driver.findElement(emailInput).sendKeys(email);
    }

    @Step("Fill password field")
    public void fillPassword(String password)
    {
        driver.findElement(passwordInput).sendKeys(password);
    }

    @Step("Click Enter button")
    public void clickEnterBtn()
    {
        driver.findElement(enterBtn).click();
    }

    @Step("Click Recover password link")
    public void clickRecoverPasswordLink()
    {
        driver.findElement(recoverPasswordLink).click();
    }

}
