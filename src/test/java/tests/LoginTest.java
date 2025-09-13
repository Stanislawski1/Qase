package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void checkPositiveLogin() {
        loginPage.openPage()
                .login("stasgolovnev16@gmail.com", "Poolishukk12");
    }
    @Test
    public void checkNegativeLoginWithEmptyPassword() {
        loginStep.checkNegativeLoginWithEmptyPassword();
    }
    @Test
    public void checkNegativeLoginWithEmptyEmail() {
        loginStep.checkNegativeLoginWithEmptyEmail();
    }
    @Test
    public void checkWithTestCred() {
        loginStep.checkNegativeLoginWithTestCred();
    }
}
