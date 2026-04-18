package StepDefination;

import Pages.AccountPage;
import Pages.LandingPage;
import Pages.PageManager;

public class StepManager {

    LandingPage landingPage;
    AccountPage accountPage;

    public StepManager(PageManager pom){

        this.landingPage = pom.getlandingPage();
        this.accountPage = pom.getAccountPage();

    }
}
