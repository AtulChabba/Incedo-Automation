package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

    public class DriverFactory {

        private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

        // Get driver
        public static WebDriver getDriver() {
            return driver.get();
        }

        // Initialize driver
        public static void initDriver() {

            WebDriverManager.chromedriver().setup();

            driver.set(new ChromeDriver());

            getDriver().manage().window().maximize();
            getDriver().manage().deleteAllCookies();
        }

        // Quit driver
        public static void quitDriver() {
            if (driver.get() != null) {
                getDriver().quit();
                driver.remove();
            }
        }
    }
