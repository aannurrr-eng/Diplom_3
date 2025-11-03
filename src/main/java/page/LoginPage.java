package page;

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

    public void clickSignUpLink()
    {
        driver.findElement(signUpLink).click();
    }

    public boolean isPageLoaded()
    {
        waitForLoading(signUpLink);
        return driver.findElement(signUpLink).isDisplayed();
    }

    public void fillEmail(String email)
    {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void fillPassword(String password)
    {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickEnterBtn()
    {
        driver.findElement(enterBtn).click();
    }

    public void clickRecoverPasswordLink()
    {
        driver.findElement(recoverPasswordLink).click();
    }

}
