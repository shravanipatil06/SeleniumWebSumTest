package com.example;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.assertEquals;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class SumWebTest {
    private WebDriver driver;

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        driver = new ChromeDriver(options);
    }

    @Test
    public void testSum() {
        File f = new File("src/test/resources/sum.html");
        String url = f.toURI().toString();
        driver.get(url);

        driver.findElement(By.id("num1")).sendKeys("10");
        driver.findElement(By.id("num2")).sendKeys("20");
        driver.findElement(By.id("calcBtn")).click();

        String result = driver.findElement(By.id("result")).getText().trim();
        assertEquals("Sum = 30", result);
    }

    @After
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
