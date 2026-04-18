package TestBase;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test_base {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    public static WebDriver getDriver() {
        if (driver.get() == null) {
            createDriver();
        }
        return driver.get();
    }

    public static void createDriver() {

        String browser = Global_Constant.BROWSER.toLowerCase();
        WebDriver localDriver;

        switch (browser) {

            case "chrome":

                localDriver = new ChromeDriver();
                break;

            case "firefox":

                localDriver = new FirefoxDriver();
                break;

            default:
                throw new RuntimeException("Invalid Browser Name in Global_Constant: " + browser);
        }

        localDriver.manage().window().maximize();


        driver.set(localDriver);
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
