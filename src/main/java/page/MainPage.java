package page;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import static data.Url.URL;

public class MainPage extends BasePage{


    //Кнопка Личный кабинет
    private By accountBtn = By.xpath(".//p[text()='Личный Кабинет']");

    //Кнопка Войти в аккаунт
    private By loginBtn = By.xpath(".//button[text()='Войти в аккаунт']");

    //Кнопка Оформить заказ
    private By createOrderBtn = By.xpath(".//button[text()='Оформить заказ']");

    private By sections = By.cssSelector(".tab_tab__1SPyG");

    private final String selectedSectionClass = "tab_tab_type_current__2BEPc";

    public MainPage(WebDriver driver)
    {
        super(driver);
    }

    @Step("Open page " + URL)
    public void openPage()
    {
        driver.get(URL);
    }

    @Step("Click Account button")
    public void clickAccountBtn()
    {
        driver.findElement(accountBtn).click();
    }

    @Step("Click Login button")
    public void clickLoginBtn()
    {
        driver.findElement(loginBtn).click();
    }

    @Step("Check if main page loaded with authorized user")
    public boolean isPageLoadedWithLogin()
    {
        waitForLoading(createOrderBtn);
        return driver.findElement(createOrderBtn).isDisplayed();
    }

    @Step("Click bun section")
    public void clickBunSection()
    {
        driver.findElements(sections).get(0).click();
    }

    @Step("Click sauce section")
    public void clickSauceSection()
    {
        driver.findElements(sections).get(1).click();
    }

    @Step("Click filling section")
    public void clickFillingSection()
    {
        driver.findElements(sections).get(2).click();
    }

    @Step("Check if bun section selected")
    public boolean isBunSectionSelected()
    {
        waitForLoading(sections);
        return driver.findElements(sections).get(0).getAttribute("class").contains(selectedSectionClass);
    }

    @Step("Check if sauce section selected")
    public boolean isSauceSectionSelected()
    {
        return driver.findElements(sections).get(1).getAttribute("class").contains(selectedSectionClass);
    }

    @Step("Check if filling section selected")
    public boolean isFillingSectionSelected()
    {
        return driver.findElements(sections).get(2).getAttribute("class").contains(selectedSectionClass);
    }

}
