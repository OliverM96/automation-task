package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;



public class Main {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        

        try {
            driver.get("https://www.booking.com/");
            driver.manage().window().maximize();
            Thread.sleep(4000);

            WebElement searchInput = driver.findElement(By.name("ss"));
            searchInput.sendKeys("Kopaonik");
            Thread.sleep(2000);

            driver.findElement(By.cssSelector("[data-testid='searchbox-dates-container']")).click();
            Thread.sleep(2000);
            driver.findElement(By.cssSelector("[aria-label='Next month']")).click();
            Thread.sleep(1000);
            driver.findElement(By.cssSelector("[aria-label='Mo 1 September 2025']")).click();
            Thread.sleep(1000);
            driver.findElement(By.cssSelector("[aria-label='We 10 September 2025']")).click();
            Thread.sleep(2000);


            WebElement element = driver.findElement(By.cssSelector("#indexsearch > div.hero-banner-searchbox > div > form > div > div:nth-child(3) > div > button"));
            element.click();
            Thread.sleep(3000);
            driver.findElement(By.xpath("//*[@id=\":ri:\"]/div/div[1]/div[2]/button[2]")).click();
            Thread.sleep(2000);
            WebElement search = driver.findElement(By.xpath("//*[@id=\"indexsearch\"]/div[2]/div/form/div/div[4]/button"));
            search.click();
            Thread.sleep(3000);


            WebElement title = driver.findElement(By.cssSelector("#main > div > div > div > div > div > div > div > div > div.f75d3e1279 > div.c39d0c9226 > div.df80b34405 > div.d4a98186ec.bcadb1ad26.caf6a23fb4 > h1"));
            String text = title.getText();

            if (text.contains("no properties found")) {
                System.out.println("No search results");
            } else {
                System.out.println("Search results are displayed.");
            }



        } finally {
            driver.quit();

        }
    }
}
