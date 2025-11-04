package page;

import io.qameta.allure.Step;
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

    @Step("Wait for fields loading")
    public void waitForFields()
    {
        waitForLoading(nameInput);
    }

    @Step("Fill name field")
    public void fillName(String name)
    {
        driver.findElement(nameInput).sendKeys(name);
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

    @Step("Click SignUp button")
    public void clickSignUpBtn()
    {
        driver.findElement(signUpBtn).click();
    }

    @Step("Check if error message displayed")
    public boolean hasErrorWrongPassword()
    {
        return driver.findElement(errorWrongPassword).isDisplayed();
    }

    @Step("Click Enter link")
    public void clickEnterLink()
    {
        driver.findElement(enterLink).click();
    }

}
