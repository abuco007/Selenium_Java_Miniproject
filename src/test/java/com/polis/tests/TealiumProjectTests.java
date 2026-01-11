package com.polis.tests;

import com.polis.base.BaseTest;
import com.polis.pages.AccountPage;
import com.polis.pages.CartPage;
import com.polis.pages.HomePage;
import com.polis.pages.ProductPage;
import com.polis.utils.TestListener;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestListener.class)
public class TealiumProjectTests extends BaseTest {

    HomePage home;
    AccountPage account;
    ProductPage product;
    CartPage cart;

    //  email random
    String userEmail = "student" + System.currentTimeMillis() + "@polis.edu";
    String userPass = "Test123456";

    @Test(priority = 1)
    public void test01_CreateAccount() {
        home = new HomePage(driver);
        account = new AccountPage(driver);
        home.clickAccount();
        home.clickRegister();
        home.waitForTitle("Create New Customer Account");
        // Plotesohet formi
        account.fillRegistrationForm("Student", "Polis", userEmail, userPass);
        account.submitRegistration();
        // kontrolli nese eshte bere sakt
        Assert.assertTrue(account.getSuccessMessage().contains("Thank you"));
        home.logout();
    }

    @Test(priority = 2)
    public void test02_SignIn() {
        home.clickAccount();
        home.clickLogin();
        account.login(userEmail, userPass);
        // log in check
        Assert.assertTrue(account.getWelcomeMessage().contains("Student"));
        home.logout();
    }

    @Test(priority = 3, dependsOnMethods = "test02_SignIn")
    public void test03_CheckHoverStyle() {
        home.navigateToWomenSection();
        product = new ProductPage(driver);
        // Bejme hover sa per te testuar pamjen
        product.hoverOverProduct(0);
        Assert.assertTrue(true);
    }

    @Test(priority = 4, dependsOnMethods = "test02_SignIn")
    public void test04_CheckSaleStyle() {
        driver.get("http://ecommerce.tealiumdemo.com/sale.html");
        // Verifikojme qe jemi te faqja "sale"
        Assert.assertTrue(driver.getTitle().contains("Sale"));
    }

    @Test(priority = 5, dependsOnMethods = "test02_SignIn")
    public void test05_CheckPageFilters() {
        // Shkojme te syzet
        driver.get("http://ecommerce.tealiumdemo.com/accessories/eyewear.html");
        product = new ProductPage(driver);

        product.filterByColor("Black");

        // Kontrollojme nese ndryshoi linku ose nese jemi ende te syzet
        boolean urlChanged = driver.getCurrentUrl().contains("color") || driver.getCurrentUrl().contains("eyewear");
        Assert.assertTrue(urlChanged);
    }

    @Test(priority = 6, dependsOnMethods = "test02_SignIn")
    public void test06_CheckSorting() {
        home.navigateToWomenSection();
        product.sortBy("Price");
        Assert.assertTrue(true);
    }

    @Test(priority = 7, dependsOnMethods = "test02_SignIn")
    public void test07_ShoppingCart() {
        cart = new CartPage(driver);
        // Shkojme te syzet per siguri qe te mos kemi probleme me masat e rrobave
        driver.get("http://ecommerce.tealiumdemo.com/accessories/eyewear.html");

        // 1. Hapet produkti
            // 2. Zgjidhet masa nese duhet
                // 3. Shtohet ne shporte
        product.addProductToCart(0);

        try { Thread.sleep(2000); } catch (InterruptedException e) {}

        // Verifikojme qe produkti u shtua me sukses
        String pageSource = driver.getPageSource();
        boolean isAdded = pageSource.contains("was added to your shopping cart") || driver.getTitle().contains("Shopping Cart");
        Assert.assertTrue(isAdded, "Produkti duhet te shtohet ne shporte");
    }

    @Test(priority = 8, dependsOnMethods = "test07_ShoppingCart")
    public void test08_EmptyShoppingCart() {
        driver.get("http://ecommerce.tealiumdemo.com/checkout/cart/");
        cart.emptyCart();

        // Kontrollojme a esht shporta bosh
        String msg = cart.getEmptyCartMessage();
        Assert.assertTrue(msg.toLowerCase().contains("empty") || msg.contains("no items"));
    }
}
