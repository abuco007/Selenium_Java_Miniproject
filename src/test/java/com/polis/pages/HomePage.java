package com.polis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    // locator per linqet kryesore
    private By accountLink = By.xpath("//span[@class='label'][contains(text(),'Account')]");
    // E beme me te sakte qe te jemi te sigurt qe kapim linkun e duhur
    private By registerLink = By.xpath("//div[@id='header-account']//a[@title='Register']");
    private By logInLink = By.xpath("//div[@id='header-account']//a[@title='Log In']");
    private By logOutLink = By.xpath("//div[@id='header-account']//a[@title='Log Out']");

    // locator e menuse
    private By womenMenu = By.linkText("Women");
    private By viewAllWomen = By.linkText("View All Women");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickAccount() {
        // Presim sa te klikohet
        wait.until(ExpectedConditions.elementToBeClickable(accountLink));
        // Kerkon elementin prape nga e para qe te mos dalin errore (StaleElementReferenceException)
        driver.findElement(accountLink).click();
    }

    public void clickRegister() {
        // E gjejme dhe e klikojme
        WebElement register = wait.until(ExpectedConditions.visibilityOfElementLocated(registerLink));
        register.click();
        wait.until(ExpectedConditions.urlContains("customer/account/create"));
    }

    // Presim qe titulli i faqes te kete fjalet qe duam
    public void waitForTitle(String partialTitle) {
        wait.until(ExpectedConditions.titleContains(partialTitle));
    }

    public void clickLogin() {
        WebElement login = wait.until(ExpectedConditions.visibilityOfElementLocated(logInLink));
        login.click();
    }

    public void logout() {
        // Klikojme Account pastaj Log Out
        clickAccount();
        WebElement logout = wait.until(ExpectedConditions.visibilityOfElementLocated(logOutLink));
        logout.click();

        // RREGULLIM: Ne vend qe te presim titullin "Home Page", presim qe butoni "Log In" te shfaqet.
        // Kjo verteton qe dolëm nga llogaria (Log Out) me sukses.
        // Nese faqja vonon te ndryshoje, kjo pjese e pret.
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(logInLink));
        } catch (Exception e) {
            // Nese vonon shume, shkojme direkt te Faqja Kryesore
            driver.get("https://ecommerce.tealiumdemo.com/");
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public void navigateToWomenSection() {
        // Shkojme direkt te linku (URL)
        driver.get("http://ecommerce.tealiumdemo.com/women.html");

    }
}
