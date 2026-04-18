package Pages;

import ReportSection.ExtentLogger;
import TestBase.Test_base;
import TestBase.Utilities;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class AccountPage extends Test_base {
    AccountPage.AccountPageObject accountPageObject;
    Utilities Ul;

    public AccountPage(){
         accountPageObject = new AccountPageObject();
         Ul = new Utilities();
        PageFactory.initElements(getDriver(), accountPageObject);
    }

    public class AccountPageObject{
       @FindBy(xpath = "//input[@id='reg_username']")
        public WebElement USER_NAME;

       @FindBy(xpath = "//input[@id='reg_email']")
        public WebElement EMAIL_ID;

       @FindBy(xpath = "//input[@id='reg_password']")
        public WebElement PASSWORD;

       @FindBy(xpath = "//button[normalize-space()='Register']")
        public WebElement REGISTER_BUTTON;

    }

    public void clickOnUsername(){
        try{
            ExtentLogger.pass("I fill the Username");
            accountPageObject.USER_NAME.sendKeys(Ul.getRandomName());
            Ul.WaitForProfileLoad();
            ExtentLogger.attachScreenshotBase64();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
            throw e;
        }

    }

    public void clickOnEmailId(String email){
        try{
        ExtentLogger.pass("I fill on Email ID");
        accountPageObject.EMAIL_ID.sendKeys(email);
            Ul.WaitForProfileLoad();
            ExtentLogger.attachScreenshotBase64();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
            throw e;
        }


    }

    public void clickOnPassword(){
        try{
        ExtentLogger.pass("I fill the Password");
        accountPageObject.PASSWORD.sendKeys(Ul.generateStrongPassword(5));
            Ul.WaitForProfileLoad();
            ExtentLogger.attachScreenshotBase64();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
            throw e;
        }
    }

    public void clickOnRegisterButton(){
        try{
        ExtentLogger.pass("I Click on register button");
        accountPageObject.REGISTER_BUTTON.click();
            Ul.WaitForProfileLoad();
            ExtentLogger.attachScreenshotBase64();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
            throw e;
        }

    }
}
