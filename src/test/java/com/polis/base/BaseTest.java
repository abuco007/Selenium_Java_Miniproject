package com.polis.base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import java.time.Duration;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        // fullwindow
        driver.manage().window().maximize();
        // Presigit : The term 'git' is not recognized as the name of a cmdlet, function, script file, or operable program. Check the spelling of the name, or if a path was included, verify that the path is
        //correct and try again.
        //At line:1 char:1
        //+ git init
        //+ ~~~
        //    + CategoryInfo          : ObjectNotFound: (git:String) [], CommandNotFoundException
        //    + FullyQualifiedErrorId : CommandNotFoundException
        //  10 sekonda
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("http://ecommerce.tealiumdemo.com/");

        // --- mbyllim Cookies ---
        handleConsentPopup();
    }

    private void handleConsentPopup() {
        try {
            System.out.println("Duke kërkuar popup-in e Cookies...");

            // Zgjedhim "Opt-In"
            try {
                WebElement optIn = driver.findElement(By.xpath("//label[contains(text(),'Opt-In')] | //input[@value='1']"));
                optIn.click();
                System.out.println("U klikua 'Opt-In'.");
                Thread.sleep(500);
            } catch (Exception e) {
                System.out.println("Nuk u gjet opsioni Opt-In (vazhdojme me Submit).");
            }

            // Klikojme butonin
            WebElement submitBtn = null;

            try {
                submitBtn = driver.findElement(By.xpath("//a[contains(text(),'SUBMIT')]"));
            } catch (Exception e1) {
                try {
                    submitBtn = driver.findElement(By.xpath("//button[contains(text(),'SUBMIT')]"));
                } catch (Exception e2) {
                    submitBtn = driver.findElement(By.id("consent_prompt_submit"));
                }
            }

            if (submitBtn != null && submitBtn.isDisplayed()) {
                submitBtn.click();
                System.out.println("U klikua 'SUBMIT'. Popup duhet të mbyllet.");
            }

            // 3. Nese asgje nuk funksionon, mbyllim window me force (JS)
            // Kjo e ben window te padukshem
            ((JavascriptExecutor) driver).executeScript(
                    "var popup = document.querySelector('#consent_blackbar_container'); if(popup) { popup.style.display='none'; }"
            );
            ((JavascriptExecutor) driver).executeScript(
                    "var popup2 = document.querySelector('#consent_prompt_layer'); if(popup2) { popup2.style.display='none'; }"
            );

            Thread.sleep(1000); // Presim pak qe te mbyllet

        } catch (Exception e) {
            System.out.println("Popup nuk u shfaq ose u mbyll.");
        }
    }

    @AfterClass
    public void tearDown() {
        // Mbyllim browserin kur mbarojne testet
        if (driver != null) {
            driver.quit();
        }
    }

    public void captureScreenshot(String testName) {
        // Ketu behet sc nese testi deshton
    }
}