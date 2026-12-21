package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class AutomationScripts {

    public AutomationScripts() {
        System.setProperty("webdriver.chrome.driver", "src/main/resources/chromedriver");
    }

    /**
     * Task 1: Retrieve Webpage Title
     * - Open the URL: https://projects.hackerearth.com/p3/index.html#/
     * - Retrieve the page title using driver.getTitle().
     * - Return the page title as a String.
     */
    public String getTitle(WebDriver driver) {
        driver.get("https://projects.hackerearth.com/p3/index.html#/");

        // Wait for page to load
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.titleContains("Shopping"));

        return driver.getTitle();
    }

    /**
     * Task 2: Get the Header and Navigate
     * - Open the URL: https://projects.hackerearth.com/p3/index.html#/
     * - Extract the header text that contains "Sale is Live!".
     * - Click on the "Shop Now" button.
     * - Capture the current URL after navigation.
     * - Return the extracted header text and URL as a List of Strings `[Header, URL]`.
     */
    public List<String> home(WebDriver driver) {
        driver.get("https://projects.hackerearth.com/p3/index.html#/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Locate and extract the header text "Sale is Live!"
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Sale is Live!')]")
        ));
        String headerText = header.getText().trim();

        // Click the "Shop Now" button
        WebElement shopNowBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//button[contains(text(), 'Shop Now')]")
        ));
        shopNowBtn.click();

        // Wait until navigation to products page happens
        wait.until(ExpectedConditions.urlContains("/products"));
        String currentUrl = driver.getCurrentUrl();

        return Arrays.asList(headerText, currentUrl);
    }

    /**
     * Task 3: Search and Add a Dress to the cart
     * - Open the products page: https://projects.hackerearth.com/p3/index.html#/products
     * - Enter "Women's Summer Dress" in the search bar.
     * - Extract the product name from the search result.
     * - Click on the "Add to Cart" button for the product.
     * - Clear the search bar.
     * - Return the extracted product name.
     */
    public String searchClothing(WebDriver driver) {
        driver.get("https://projects.hackerearth.com/p3/index.html#/products");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Locate search bar and input search query
        WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search...' or @type='search' or contains(@class, 'search')]")
        ));
        searchBar.clear();
        searchBar.sendKeys("Women's Summer Dress");

        // Extract product name from search result
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), \"Women's Summer Dress\")]")
        ));
        String productName = productTitle.getText().trim();

        // Click "Add to Cart" button for the product
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(text(), \"Women's Summer Dress\")]/ancestor::*[contains(@class, 'card') or contains(@class, 'product')]//button[contains(text(), 'Add to Cart')]")
        ));
        addToCartBtn.click();

        // Clear search bar
        searchBar.clear();

        return productName;
    }

    /**
     * Task 4: Search and Add a Bookshelf to the cart
     * - Open the products page: https://projects.hackerearth.com/p3/index.html#/products
     * - Enter "Bookshelf" in the search bar.
     * - Extract the product name from the search result.
     * - Click on the "Add to Cart" button for the product.
     * - Clear the search bar.
     * - Return the extracted product name.
     */
    public String searchFurniture(WebDriver driver) {
        driver.get("https://projects.hackerearth.com/p3/index.html#/products");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Locate search bar and input query
        WebElement searchBar = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//input[@placeholder='Search...' or @type='search' or contains(@class, 'search')]")
        ));
        searchBar.clear();
        searchBar.sendKeys("Bookshelf");

        // Extract product name from search result
        WebElement productTitle = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Bookshelf')]")
        ));
        String productName = productTitle.getText().trim();

        // Click "Add to Cart" button for the product
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[contains(text(), 'Bookshelf')]/ancestor::*[contains(@class, 'card') or contains(@class, 'product')]//button[contains(text(), 'Add to Cart')]")
        ));
        addToCartBtn.click();

        // Clear search bar
        searchBar.clear();

        return productName;
    }

    /**
     * Task 5: Retrieve Cart Details
     * - Open the cart page: https://projects.hackerearth.com/p3/index.html#/carts
     * - Click on the "Cart" link in the navigation bar.
     * - Extract the total price from the cart page.
     * - Capture the current URL after navigation.
     * - Return the extracted total price and URL as a List of Strings `[Price, URL]`.
     */
    public List<String> cart(WebDriver driver) {
        driver.get("https://projects.hackerearth.com/p3/index.html#/carts");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click on the "Cart" link in the navigation bar
        WebElement cartLink = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[contains(text(), 'Cart') or contains(@href, 'cart')]")
        ));
        cartLink.click();

        // Wait until navigation to cart is complete
        wait.until(ExpectedConditions.urlContains("/carts"));

        // Extract the total price
        WebElement totalPriceElem = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Total') or contains(@class, 'total')]//following-sibling::*[contains(text(), '$') or contains(text(), '₹') or matches(., '\\d+')] | //*[contains(@class, 'total-price')]")
        ));
        String totalPrice = totalPriceElem.getText().trim();

        // Capture current URL
        String currentUrl = driver.getCurrentUrl();

        return Arrays.asList(totalPrice, currentUrl);
    }
}