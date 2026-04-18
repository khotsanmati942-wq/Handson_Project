package ReportSection;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {

    public static String takeScreenshotBase64(WebDriver driver) {

        if (driver == null) {
            System.out.println("❌ Driver is NULL. Screenshot not taken.");
            return null;
        }

        try {
            return ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.BASE64);
        } catch (Exception e) {
            System.out.println("❌ Screenshot failed: " + e.getMessage());
            return null;
        }
    }
}

