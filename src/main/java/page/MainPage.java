package page;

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

    public void openPage()
    {
        driver.get(URL);
    }

    public void clickAccountBtn()
    {
        driver.findElement(accountBtn).click();
    }

    public void clickLoginBtn()
    {
        driver.findElement(loginBtn).click();
    }

    public boolean isPageLoadedWithLogin()
    {
        waitForLoading(createOrderBtn);
        return driver.findElement(createOrderBtn).isDisplayed();
    }

    public void clickBunSection()
    {
        driver.findElements(sections).get(0).click();
    }

    public void clickSauceSection()
    {
        driver.findElements(sections).get(1).click();
    }

    public void clickFillingSection()
    {
        driver.findElements(sections).get(2).click();
    }

    public boolean isBunSectionSelected()
    {
        waitForLoading(sections);
        return driver.findElements(sections).get(0).getAttribute("class").contains(selectedSectionClass);
    }

    public boolean isSauceSectionSelected()
    {
        return driver.findElements(sections).get(1).getAttribute("class").contains(selectedSectionClass);
    }

    public boolean isFillingSectionSelected()
    {
        return driver.findElements(sections).get(2).getAttribute("class").contains(selectedSectionClass);
    }

}
