package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    // Кнопка Заказать
    private final By orderButton = By.xpath(".//div[starts-with(@class, 'Home_FinishButton')]//button[text()='Заказать']");
    // Кнопка аккордеона
    private final By accordionHeading = By.className("accordion__heading");
    // Содержимое аккордеона
    private final By accordionPanel = By.className("accordion__panel");

    public HomePage(WebDriver driver){
        super(driver);
    }
    public void clickOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }
    public String openAccordionAndGetContent() {
        WebElement heading = wait.until(
                ExpectedConditions.elementToBeClickable(accordionHeading)
        );
        heading.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(accordionPanel));
        return driver.findElement(accordionPanel).getText();
    }
}
