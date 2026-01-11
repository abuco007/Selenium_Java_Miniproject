package com.polis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CartPage {
    WebDriver driver;
    WebDriverWait wait;

    // Lokatoret
    private By quantityInput = By.cssSelector("input.qty");
    private By updateCartBtn = By.cssSelector("button[title='Update']");
    // Ose shpesh ne Magento butoni update eshte "button.btn-update"
    private By emptyCartBtn = By.id("empty_cart_button");
    private By emptyMessageTitle = By.cssSelector(".page-title h1");
    private By emptyMessageContent = By.cssSelector(".cart-empty > p");
    private By grandTotal = By.cssSelector(".a-right .price");

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }


    public void updateQuantity(String quantity) {
        try {
            WebElement qtyField = driver.findElement(quantityInput);
            qtyField.clear();
            qtyField.sendKeys(quantity);

            WebElement updateBtn = driver.findElement(updateCartBtn);
            updateBtn.click();
        } catch (Exception e) {
            System.out.println("Nuk u arrit te behet update quantity: " + e.getMessage());
        }
    }


    public void emptyCart() {
        try {
            WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(emptyCartBtn));
            btn.click();
        } catch (Exception e) {
            System.out.println("Butoni Empty Cart nuk u gjet");
        }
    }

    public String getEmptyCartMessage() {
        try {
            WebElement message = wait.until(ExpectedConditions.visibilityOfElementLocated(emptyMessageTitle));
            return message.getText();
        } catch (Exception e) {
            try {
                return driver.findElement(emptyMessageContent).getText();
            } catch (Exception ex) {
                return "Message not found";
            }
        }
    }

    public double getGrandTotal() {
        try {
            WebElement priceElement = driver.findElement(grandTotal);
            String priceText = priceElement.getText().replace("$", "").replace(",", "").trim();
            return Double.parseDouble(priceText);
        } catch (Exception e) {
            return 0.0;
        }
    }
}
