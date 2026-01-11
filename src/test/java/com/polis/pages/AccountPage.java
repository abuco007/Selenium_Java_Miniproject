package com.polis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AccountPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Elementet per Regjistrim ---
    private By firstName = By.id("firstname");
    private By lastName = By.id("lastname");
    private By email = By.id("email_address");
    private By password = By.id("password");
    private By confirmPassword = By.id("confirmation");
    private By registerBtn = By.xpath("//button[@title='Register']");

    // --- Elementet per Login ---
    private By loginEmail = By.id("email");
    private By loginPassword = By.id("pass"); // Kjo eshte ID e sakte per passwordin
    private By loginBtn = By.id("send2");

    // --- Mesazhet qe shfaqen ne ekran ---
    private By successMsg = By.cssSelector(".success-msg");
    private By welcomeMsg = By.cssSelector("p.hello strong");

    public AccountPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void fillRegistrationForm(String fName, String lName, String mail, String pass) {

        // Mbyll Cookies
        try {
            driver.findElement(By.xpath("//*[text()='SUBMIT']")).click();
        } catch (Exception e) {

        }

        wait.until(ExpectedConditions.visibilityOfElementLocated(firstName)).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(email).sendKeys(mail);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(confirmPassword).sendKeys(pass);
    }

    public void submitRegistration() {
        // Mbyll tabelen e zeze qe bllokon butonin e regjistrimit
        WebElement btn = driver.findElement(registerBtn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
    }


    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(successMsg)).getText();
    }

    public void login(String mail, String pass) {
        // 1. Shkruan emailin
        WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(loginEmail));
        emailField.clear();
        emailField.sendKeys(mail);

        // 2. Shkruan passwordin
        WebElement passField = driver.findElement(loginPassword);
        passField.clear();
        passField.sendKeys(pass);

        // 3. Klikojme Login
        WebElement btn = driver.findElement(loginBtn);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
    }

    public String getWelcomeMessage() {
        WebElement msg = wait.until(ExpectedConditions.visibilityOfElementLocated(welcomeMsg));
        return msg.getText();
    }
}