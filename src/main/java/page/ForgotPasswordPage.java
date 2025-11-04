package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {

    private By enterLink = By.xpath(".//a[text()='Войти']");

    public ForgotPasswordPage(WebDriver driver)
    {
        super(driver);
    }

    @Step("Click Enter link")
    public void clickEnterLink()
    {
        driver.findElement(enterLink).click();
    }

}
