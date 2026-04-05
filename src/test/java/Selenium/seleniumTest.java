package Selenium;

import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class seleniumTest {
    @Test
    public void ovning9_1_slide1()
    {
        WebDriver driver;

        driver = new ChromeDriver();
        driver.get("https://duckduckgo.com/");
        WebElement searchField = driver.findElement(By.id("searchbox_input"));
        searchField.sendKeys("regnjackor");
        searchField.submit();
        driver.findElement(By.cssSelector("[href='https://www.naturkompaniet.se/klader/jackor/skaljackor-regnjackor/regnjackor/']")).click();
        //driver.findElement(By.className("header_headerCenter__eGzCr")).click();
        //header_headerCenter__eGzCr header_headerSection___XMRI header_hasSearchbox__ttBRw header_hasAiSearchbox__uIeMS
        String actual = driver.getTitle();
        String expected = "Regnjackor | Köp online | Naturkompaniet";
        assertEquals(expected,actual);

        driver = new EdgeDriver();
        driver.get("https://duckduckgo.com/");
        WebElement searchField1 = driver.findElement(By.id("searchbox_input"));
        searchField1.sendKeys("regnjackor");
        searchField1.submit();
        driver.findElement(By.cssSelector("[href='https://www.naturkompaniet.se/klader/jackor/skaljackor-regnjackor/regnjackor/']")).click();
        //driver.findElement(By.className("header_headerCenter__eGzCr")).click();
        //header_headerCenter__eGzCr header_headerSection___XMRI header_hasSearchbox__ttBRw header_hasAiSearchbox__uIeMS
        String actual1 = driver.getTitle();
        String expected1 = "Regnjackor | Köp online | Naturkompaniet";
        assertEquals(expected1,actual1);

        driver = new EdgeDriver();
        driver.get("https://duckduckgo.com/");
        WebElement searchField2 = driver.findElement(By.id("searchbox_input"));
        searchField2.sendKeys("regnjackor");
        searchField2.submit();
        driver.findElement(By.cssSelector("[href='https://www.naturkompaniet.se/klader/jackor/skaljackor-regnjackor/regnjackor/']")).click();
        //driver.findElement(By.className("header_headerCenter__eGzCr")).click();
        //header_headerCenter__eGzCr header_headerSection___XMRI header_hasSearchbox__ttBRw header_hasAiSearchbox__uIeMS
        String actual2 = driver.getTitle();
        String expected2 = "Regnjackor | Köp online | Naturkompaniet";
        assertEquals(expected2,actual2);

    }
}