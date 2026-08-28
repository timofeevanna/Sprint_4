package ru.praktikumservices.qascooter.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class Header extends BasePage {
    private final By orderButton = By.xpath("//div[starts-with(@class, 'Header_Nav')]//button[text()='Заказать']");

    public Header(WebDriver driver) {
        super(driver);
    }

    public void clickOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(orderButton)).click();
    }
}
