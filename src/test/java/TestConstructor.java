import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;

import static org.junit.Assert.assertTrue;

public class TestConstructor extends BaseTest {

    @Test
    @DisplayName("Check bun section selection")
    @Description("Check successful selection of bun section by click")
    public void testBunSectionSelection()
    {
        mainPage.clickSauceSection();
        mainPage.clickBunSection();
        assertTrue(mainPage.isBunSectionSelected());
    }

    @Test
    @DisplayName("Check sauce section selection")
    @Description("Check successful selection of sause section by click")
    public void testSauceSectionSelection()
    {
        mainPage.clickSauceSection();
        assertTrue(mainPage.isSauceSectionSelected());
    }

    @Test
    @DisplayName("Check filling section selection")
    @Description("Check successful selection of filling section by click")
    public void testFillingSectionSelection()
    {
        mainPage.clickFillingSection();
        assertTrue(mainPage.isFillingSectionSelected());
    }
}
