package ru.praktikumservices.qascooter;

import org.hamcrest.MatcherAssert;
import org.junit.After;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.praktikumservices.qascooter.pages.HomePage;
import static org.hamcrest.CoreMatchers.is;

public class QuestionsTest {
    private WebDriver driver;

    @Test
    public void test() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru");
        HomePage objHomePage = new HomePage(driver);
        objHomePage.acceptCookies();
        String accordionText = objHomePage.openAccordionAndGetContent();
        MatcherAssert.assertThat("Текст аккордеона не соответствует", accordionText, is("Сутки — 400 рублей. Оплата курьеру — наличными или картой."));
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
