package Pages;

public class PageManager {

    LandingPage landingPage;
    AccountPage accountPage;

    public LandingPage getlandingPage(){
        if(landingPage == null){
            landingPage = new LandingPage();
        }
        return landingPage;

    }

    public AccountPage getAccountPage(){
        if(accountPage == null){
            accountPage = new AccountPage();
        }
        return accountPage;
    }
}

