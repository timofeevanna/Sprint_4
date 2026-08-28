package ru.praktikumservices.qascooter;

import org.junit.After;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.praktikumservices.qascooter.pages.Header;
import ru.praktikumservices.qascooter.pages.HomePage;
import ru.praktikumservices.qascooter.pages.OrderPage;

@RunWith(Parameterized.class)
public class OrderTest {
    private WebDriver driver;

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metroStation;
    private final String phone;
    private final String rentDuration;
    private final boolean isBlackPearlColor;
    private final String comment;

    public OrderTest(String firstName, String lastName, String address, String metroStation, String phone, String rentDuration, boolean isBlackPearlColor, String comment) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metroStation = metroStation;
        this.phone = phone;
        this.rentDuration = rentDuration;
        this.isBlackPearlColor = isBlackPearlColor;
        this.comment = comment;
    }
    @Parameterized.Parameters
    public static Object[] getOrderData() {
        return new Object[][] {
                { "Максим", "Лавров", "Москва, ул. Донская", "Бульвар Рокоссовского", "89710523765", "сутки", false, "Мяу"},
                { "Виктория", "Гончарова", "Москва, Проспект вернадского", "Преображенская площадь", "89547233978", "трое суток", true, "Барк"}, // передали тестовые данные
        };
    }

    private void createOrder(boolean useHeaderButton) {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--headless", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru");
        HomePage objHomePage = new HomePage(driver);
        objHomePage.acceptCookies();

        if (useHeaderButton) {
            Header header = new Header(driver);
            header.clickOrderButton();
        } else {
            objHomePage.clickOrderButton();
        }

        OrderPage objOrderPage = new OrderPage(driver);
        objOrderPage.waitForPageVisibility();
        objOrderPage.submitOrderForm(firstName, lastName, address, metroStation, phone, rentDuration, isBlackPearlColor, comment);
        objOrderPage.waitForConfirmationModal();
        objOrderPage.confirmOrder();
        Assert.assertTrue("Модальное окно успешного оформления заказа не появилось", objOrderPage.isSuccessOrderModalDisplayed());
    }

    @Test
    public void shouldCreateOrderUsingHeaderButton() {
        createOrder(true);
    }

    @Test
    public void shouldCreateOrderUsingBottomButton() {
        createOrder(false);
    }

    @After
    public void teardown() {
        driver.quit();
    }
}
