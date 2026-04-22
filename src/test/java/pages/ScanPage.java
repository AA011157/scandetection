package pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.DriverFactory;

import java.time.Duration;

public class ScanPage {

    WebDriverWait wait = new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(10));

    By urlBox = By.id("url");
    By scanBtn = By.id("scanBtn");
    By result = By.id("result");

    public void enterUrl(String url) {

        WebDriver driver = DriverFactory.getDriver();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement urlInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("url"))
        );

        urlInput.click();        
        urlInput.clear();        
        urlInput.sendKeys(url);

        System.out.println("URL entered: " + url);
    }

    public void clickScan() {

        WebElement btn = wait.until(
                ExpectedConditions.elementToBeClickable(scanBtn)
        );

        btn.click();
    }

    public String getResult() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(result)
        ).getText();
    }
}