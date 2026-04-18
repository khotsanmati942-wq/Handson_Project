package StepDefination;

import Pages.AccountPage;
import Pages.PageManager;
import ReportSection.ExtentLogger;
import TestBase.Test_base;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

public class Step_defination extends StepManager {

    public Step_defination(PageManager pom) {
        super(pom);
    }

    @Given("I navigate to landing page")
    public void iNavigateToLandingPage() {
      try {
            ExtentLogger.createNode("I navigate to landing page");
          landingPage.navigateToLandingPage();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }
    }

    @And("I click on account link")
    public void iClickOnAccountLink() {
        try {
            ExtentLogger.createNode("I click on account page");
            landingPage.clickOnAccountLink();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }

    }

    @And("I enter the Username")
    public void iEnterTheUsername() {
        try {
            ExtentLogger.createNode("I enter the Username");
            accountPage.clickOnUsername();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }
    }

    @And("I enter the Email ID of user {string}")
    public void iEnterTheEmailIDOfUser(String arg0) {
        try {
            ExtentLogger.createNode("I enter the Email ID of user" +arg0);
           accountPage.clickOnEmailId(arg0);
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }
    }

    @And("I enter the user Password")
    public void iEnterTheUserPassword() {
        try {
            ExtentLogger.createNode("I enter teh user Password");
            accountPage.clickOnPassword();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }
    }

    @And("I click on Register Button")
    public void iClickOnRegisterButton() {
        try {
            ExtentLogger.createNode("I click on Register Button");
            accountPage.clickOnRegisterButton();
        } catch (Exception e) {
            ExtentLogger.fail("Step failed", e);
        }
    }
}


