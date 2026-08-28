package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderPage extends BasePage {

    // Страница заказа
    private final By orderPage = By.xpath(".//div[starts-with(@class, 'Order_Content')]");
    // Поле ввода имени
    private final By firstNameInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Имя')]");
    // Поле ввода фамилии
    private final By lastNameInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Фамилия')]");
    // Поле ввода адреса
    private final By addressInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Адрес')]");
    // Поле ввода станции метро
    private final By metroInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Станция метро')]");
    // Поле ввода телефона
    private final By phoneInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Телефон')]");
    // Кнопка для первого шага
    private final By nextButton = By.xpath("//div[starts-with(@class, 'Order_NextButton')]//button[text()='Далее']");
    // Второй шаг
    private final By secondStep = By.xpath(".//div[starts-with(@class, 'Order_Header') and text()='Про аренду']");
    // Поле даты доставки самоката
    private final By deliveryDateInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Когда привезти самокат')]");
    // Календарь
    private final By calendar = By.className("react-datepicker");
    // День доставки
    private final By deliveryDate = By.xpath("//div[contains(@class, 'react-datepicker__day') and not(contains(@class, 'outside-month')) and text()='15']");
    // Кнопка выбора срока аренды
    private final By rentDurationButton = By.className("Dropdown-control");
    // Чекбокс черный жемчуг
    private final By checkBoxBlackPearl = By.id("black");
    // Чекбокс серая безысходность
    private final By checkBoxGray = By.id("grey");
    // Поле для комментария
    private final By commentInput = By.xpath(".//div[starts-with(@class, 'Order_Form')]//input[contains(@placeholder, 'Комментарий')]");
    // Кнопка отправки
    private final By submitButton = By.xpath("//div[contains(@class, 'Order_Buttons')]//button[text()='Заказать']");
    // Модалка подтверждения заказа
    private final By orderConfirmationModal = By.xpath("//div[starts-with(@class, 'Order_ModalHeader') and text()='Хотите оформить заказ?']");
    // Кнопка Да в модалке подтверждения
    private final By confirmOrderButton = By.xpath("//div[contains(@class, 'Order_Modal')]//button[text()='Да']");
    // Модалка успешной отправки
    private final By successOrderModal = By.xpath("//div[starts-with(@class, 'Order_ModalHeader') and text()='Заказ оформлен']");


    public OrderPage(WebDriver driver) {
        super(driver);
    }

    public void setIsBlackPearlColor(boolean value) {
        if (value) {
            driver.findElement(checkBoxBlackPearl).click();
        } else {
            driver.findElement(checkBoxGray).click();
        }
    }

    private By rentDurationOption(String text) {
        return By.xpath("//div[contains(@class, 'Dropdown-option') and text()='" + text + "']");
    }

    private final By metroOption = By.xpath("//button[contains(@class, 'Order_SelectOption')]");

    public void fillFirstStep(String firstName, String lastName, String address, String metroStation, String phone) {
        driver.findElement(firstNameInput).sendKeys(firstName);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(addressInput).sendKeys(address);
        driver.findElement(metroInput).sendKeys(metroStation);
        wait.until(ExpectedConditions.elementToBeClickable(metroOption)).click();
        driver.findElement(phoneInput).sendKeys(phone);
        wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();
    }

    public void waitForPageVisibility() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderPage));
    }

    public void waitForSecondStep() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(secondStep));
    }

    public void fillSecondStep(String rentDuration, boolean isBlackPearlColor, String comment) {
        driver.findElement(deliveryDateInput).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(calendar));
        driver.findElement(deliveryDate).click();
        setRentDuration(rentDuration);
        setIsBlackPearlColor(isBlackPearlColor);
        driver.findElement(commentInput).sendKeys(comment);

    }
    private void setRentDuration(String text) {
        driver.findElement(rentDurationButton).click();
        wait.until(ExpectedConditions.elementToBeClickable(rentDurationOption(text)));
        driver.findElement(rentDurationOption(text)).click();
    }
    public void submitOrderForm(String firstName, String lastName, String address, String metroStation, String phone, String rentDuration, boolean isBlackPearlColor, String comment) {
        fillFirstStep(firstName, lastName, address, metroStation, phone);
        waitForSecondStep();
        fillSecondStep(rentDuration, isBlackPearlColor, comment);
        driver.findElement(submitButton).click();
    }
    public void waitForConfirmationModal() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(orderConfirmationModal));
    }
    public void confirmOrder() {
        driver.findElement(confirmOrderButton).click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(orderConfirmationModal));
    }
    public boolean isSuccessOrderModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successOrderModal)).isDisplayed();
    }


}
