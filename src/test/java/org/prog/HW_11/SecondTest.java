package org.prog.HW_11;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.util.List;

public class SecondTest {

    private WebDriver driver;

    @BeforeSuite
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
        public void checkSamsungPhones() {
        AlloPage alloPage = new AlloPage(driver);
        alloPage.loadPage();
        alloPage.searchPhone("Samsung A57");


        List<String> urls = alloPage.getFirstProductUrls(3);
        Assert.assertFalse(urls.isEmpty(), "Список ссылок пустой");

        for (String url : urls) {
            driver.get(url);
            String code = alloPage.getProductCode();
            String processor = alloPage.getProcessor();
            System.out.println(url + " | " + code + " | " + processor);
            Assert.assertFalse(code.isEmpty(), "Код товара пустой");
            Assert.assertFalse(processor.isEmpty(), "Информация о процессоре отсутствует");
        }
    }
    @AfterSuite
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}