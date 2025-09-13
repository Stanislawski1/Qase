package steps;

import pages.LoginPage;
import pages.ProjectPage;

public class LoginStep {

    LoginPage loginPage;
    ProjectPage projectPage;

    public LoginStep() {
        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    public void auth() {
        loginPage.openPage()
                .login("stasgolovnev16@gmail.com", "Poolishukk12");
    }

    public void checkNegativeLoginWithEmptyPassword() {
        loginPage.openPage()
                .login("stasgolovnev16@gmail.com", "");
        loginPage.checkErrorMessage("This field is required");
    }

    public void checkNegativeLoginWithEmptyEmail() {
        loginPage.openPage()
                .login("", "Poolishukk12");
        loginPage.checkErrorMessage("This field is required");
    }
    public void checkNegativeLoginWithTestCred() {
        loginPage.openPage()
                .login("test", "test");
        loginPage.checkPopUpErrorMessage();

    }
}
