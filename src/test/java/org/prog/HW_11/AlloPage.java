package org.prog.HW_11;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AlloPage {

    private WebDriver driver;
    private final By productCode = By.cssSelector("span.p-view__header-sku__code");

    private final By productCard = By.cssSelector("a.product-card__title");
    private final WebDriverWait wait;
    private final By processorValue = By.xpath("//div[contains(@class,'product-details__label') and normalize-space()='Процесор']" + "/following-sibling::*[contains(@class,'product-details__value')][1]");


    public AlloPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(12));
    }

    public void loadPage() {
        driver.get("https://allo.ua/");

    }

    public void searchPhone(String brand) {

        WebElement searchInput = driver.findElement(By.id("search-form__input"));
        searchInput.clear();
        searchInput.sendKeys(brand, Keys.ENTER);


    }
    public String getProductCode() {

        WebElement sku = wait.until(ExpectedConditions.presenceOfElementLocated(productCode));

        String text = sku.getDomProperty("textContent");
        if (text == null) {
            return "";
        } else {
            return text.trim();
        }
    }

    public String getProcessor() {
        WebElement processor = wait.until(ExpectedConditions.visibilityOfElementLocated(processorValue));
        return processor.getText().trim();
    }



    public List<String> getFirstProductUrls(int productsCount) {
        List<WebElement> results = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(productCard));
        List<String> urls = new ArrayList<>();
        for (int i = 0; i < Math.min(productsCount, results.size()); i++) {
                        urls.add(results.get(i).getAttribute("href"));
        }
         return urls;
    }
}
