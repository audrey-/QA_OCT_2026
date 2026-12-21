package org.prog.HW_10;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.List;

public class MyFirstTest {

    private WebDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void navigateToAlloTest() {
        driver.get("https://allo.ua/");

        Assert.assertTrue(
                driver.getCurrentUrl().contains("allo.ua"),
                "Ожидался переход на allo.ua, но текущий URL: " + driver.getCurrentUrl()
        );
    }

    @Test (dependsOnMethods = "navigateToAlloTest")
    public void searchPhoneBrandTest() {
        String brand = "Samsung A57";

        WebElement searchInput = driver.findElement(By.id("search-form__input"));
        searchInput.clear();
        searchInput.sendKeys(brand, Keys.ENTER);

        List<WebElement> results = driver.findElements(By.cssSelector("a.product-card__title"));
        Assert.assertFalse(results.isEmpty(), "Не найдено ни одного товара по запросу: " + brand);
    }

    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}