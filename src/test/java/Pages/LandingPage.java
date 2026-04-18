package Pages;

import ReportSection.ExtentLogger;
import TestBase.Global_Constant;
import TestBase.Test_base;
import TestBase.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LandingPage extends Test_base {
    LandingPage.LandingPageObjects landingPageObjects;
    Utilities ul;

      public LandingPage(){
        landingPageObjects = new LandingPageObjects();
        ul = new Utilities();
          PageFactory.initElements(getDriver(), landingPageObjects);
      }

    public class LandingPageObjects{

          @FindBy(xpath = "//li[@id='menu-item-1237']//a[@class='menu-link'][normalize-space()='Account']")
          public WebElement ACCOUNTLINK;

    }

    public void navigateToLandingPage(){
        ExtentLogger.pass("I navigate to landing Page");
          getDriver().get(Global_Constant.URL);
        ExtentLogger.attachScreenshotBase64();

    }

    public void clickOnAccountLink(){
          try {
              ExtentLogger.pass("I search order number in check-in page");
              landingPageObjects.ACCOUNTLINK.click();
              ExtentLogger.attachScreenshotBase64();
              ul.WaitForProfileLoad();}
          catch (Exception e) {
              ExtentLogger.fail("Step failed: " + e.getMessage(), e);
              ExtentLogger.attachScreenshotBase64();
              throw e;
          }
    }
}

