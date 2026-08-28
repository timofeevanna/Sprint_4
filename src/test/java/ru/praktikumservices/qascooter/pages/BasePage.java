package ru.praktikumservices.qascooter.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    private final By cookieButton = By.id("rcc-confirm-button");

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, 10);
    }

    public void acceptCookies() {
        WebElement cookieButtonElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cookieButton)
        );
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                cookieButtonElement
        );
        wait.until(ExpectedConditions.invisibilityOfElementLocated(cookieButton));
    }
}
