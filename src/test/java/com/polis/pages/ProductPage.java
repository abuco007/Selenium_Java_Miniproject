package com.polis.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    // Lokatoret
    private By productLink = By.cssSelector(".products-grid .product-image, .products-grid .product-name a");
    private By addToCartBtnDetail = By.cssSelector(".add-to-cart button.btn-cart");

    // Opsionet e Produktit
    private By requiredDropdowns = By.cssSelector(".product-options select.required-entry");
    private By colorSwatches = By.cssSelector("#configurable_swatch_color li a");
    private By sizeSwatches = By.cssSelector("#configurable_swatch_size li a");

    // Filtrat dhe Çmimet
    private By colorFilter = By.xpath("//dt[text()='Color']/following-sibling::dd[1]//a");
    private By priceElements = By.cssSelector(".regular-price .price, .special-price .price");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void hoverOverProduct(int index) {
        // Metoda hover nuk eshte kritike per kete pjese
    }

    public void filterByColor(String color) {
        try {
            List<WebElement> filters = driver.findElements(colorFilter);
            if (!filters.isEmpty()) {
                filters.get(0).click();
            }
        } catch (Exception e) {
            System.out.println("Nuk u gjet filtri i ngjyrave.");
        }
    }

    public void sortBy(String sortType) {
        try {
            driver.findElement(By.linkText("Price")).click();
        } catch (Exception e) {}
    }

    public List<Double> getProductPrices() {
        List<Double> prices = new ArrayList<>();
        List<WebElement> elements = driver.findElements(priceElements);
        for (WebElement el : elements) {
            String priceText = el.getText().replace("$", "").replace(",", "").trim();
            if (!priceText.isEmpty()) {
                prices.add(Double.parseDouble(priceText));
            }
        }
        return prices;
    }


    public void addProductToCart(int index) {
        List<WebElement> products = driver.findElements(productLink);

        if (index < products.size()) {
            WebElement prodLink = products.get(index);

            // Scroll dhe Click per te hapur detajet
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", prodLink);
            try { Thread.sleep(500); } catch (InterruptedException e) {}

            try {
                wait.until(ExpectedConditions.elementToBeClickable(prodLink)).click();
            } catch (Exception e) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].click();", prodLink);
            }

            // Zgjidh Opsionet nese duhet
            handleProductOptions();

            // 3. Kliko Add to Cart
            WebElement addBtn = wait.until(ExpectedConditions.visibilityOfElementLocated(addToCartBtnDetail));
            addBtn.click();

        } else {
            throw new RuntimeException("Indexi i produktit eshte jashte limitit: " + index);
        }
    }

    private void handleProductOptions() {
        // Kontrollo per Dropdowns
        List<WebElement> dropdowns = driver.findElements(requiredDropdowns);
        for (WebElement dropdown : dropdowns) {
            try {
                Select select = new Select(dropdown);
                select.selectByIndex(1); // Zgjidh opsionin e dyte
            } catch (Exception e) {}
        }

        // Kontrollo per Swatches
        try {
            List<WebElement> colors = driver.findElements(colorSwatches);
            if (!colors.isEmpty()) colors.get(0).click();

            List<WebElement> sizes = driver.findElements(sizeSwatches);
            if (!sizes.isEmpty()) sizes.get(0).click();
        } catch (Exception e) {}
    }
}
