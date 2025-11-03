package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage{

    //поле Имя
    private By nameInput = By.xpath(".//label[text()='Имя']/../input");

    //поле Email
    private By emailInput = By.xpath(".//label[text()='Email']/../input");

    //поле Пароль
    private By passwordInput = By.xpath(".//label[text()='Пароль']/../input");

    //кнопка Зарегистрироваться
    private By signUpBtn = By.xpath(".//button[text()='Зарегистрироваться']");

    //Ошибка Некорректный пароль
    private By errorWrongPassword = By.xpath(".//p[text()='Некорректный пароль']");

    //Ссылка Войти
    private By enterLink = By.xpath(".//a[text()='Войти']");

    public RegisterPage(WebDriver driver)
    {
        super(driver);
    }

    public void waitForFields()
    {
        waitForLoading(nameInput);
    }

    public void fillName(String name)
    {
        driver.findElement(nameInput).sendKeys(name);
    }

    public void fillEmail(String email)
    {
        driver.findElement(emailInput).sendKeys(email);
    }

    public void clickSignUpBtn()
    {
        driver.findElement(signUpBtn).click();
    }

    public void fillPassword(String password)
    {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public boolean hasErrorWrongPassword()
    {
        return driver.findElement(errorWrongPassword).isDisplayed();
    }

    public void clickEnterLink()
    {
        driver.findElement(enterLink).click();
    }

}
