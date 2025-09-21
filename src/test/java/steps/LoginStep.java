package steps;

import dto.Elements;
import pages.LoginPage;
import pages.ProjectPage;

import static dto.Elements.ERROR_MESSAGE;

public class LoginStep {

    LoginPage loginPage;
    ProjectPage projectPage;

    public LoginStep() {
        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    public void auth(String user, String password) {
        loginPage.openPage()
                .login(user, password);
    }

    public void checkNegativeLoginWithEmptyPassword(String user, String password) {
        loginPage.openPage()
                .login(user, password);
        loginPage.checkErrorMessage(ERROR_MESSAGE);
    }

    public void checkNegativeLoginWithEmptyEmail(String user, String password) {
        loginPage.openPage()
                .login(user, password);
        loginPage.checkErrorMessage(ERROR_MESSAGE);
    }
    public void checkNegativeLoginWithTestCred(String user, String password) {
        loginPage.openPage()
                .login(user, password);
        loginPage.checkPopUpErrorMessage();

    }
}
