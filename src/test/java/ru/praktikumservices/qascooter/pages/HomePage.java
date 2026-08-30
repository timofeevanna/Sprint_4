package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    public static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    // Кнопка Заказать
    private final By orderButton = By.xpath(".//div[starts-with(@class, 'Home_FinishButton')]//button[text()='Заказать']");
    public HomePage(WebDriver driver){
        super(driver);
    }
    public void clickOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }
    private By accordionHeading(int index) {
        return By.id("accordion__heading-" + index);
    }

    private By accordionPanel(int index) {
        return By.id("accordion__panel-" + index);
    }

    public String openAccordionAndGetContent(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(accordionHeading(index))).click();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(accordionPanel(index))).getText();
    }
}
