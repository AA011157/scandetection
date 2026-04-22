package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.net.URL;

public class DriverFactory {

    public static WebDriver driver;

    public static WebDriver initDriver() {

        try {
            System.out.println("Starting driver...");

            ChromeOptions options = new ChromeOptions();

            driver = new RemoteWebDriver(
                    new URL("http://localhost:4444"),
                    options
            );

            System.out.println("Driver created: " + driver);

        } catch (Exception e) {
            System.out.println("Driver creation FAILED ❌");
            e.printStackTrace();
        }

        return driver;
    }

    public static WebDriver getDriver() {
        return driver;
    }
}