import io.github.bonigarcia.wdm.WebDriverManager;
import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import page.MainPage;

import static data.Url.URL;

public class BaseTest {

    protected WebDriver driver;
    protected MainPage mainPage;

    @Before
    public void setup()
    {
        String browser = System.getProperty("browser", "chrome");
        if (browser.equals("yandexbrowser"))
            startBrowserYandex();
        else
            startBrowserChrome();
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
        mainPage.openPage();
        RestAssured.baseURI = URL;
    }

    private void startBrowserYandex()
    {
        ChromeOptions options = new ChromeOptions();
        String path = System.getProperty("browserpath");
        options.setBinary(path);
        System.setProperty("webdriver.chrome.driver", "./yandexdriver");
        driver = new ChromeDriver(options);
    }

    private void startBrowserChrome()
    {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
    }

    @After
    public void tearDown()
    {
        driver.quit();
    }

}
