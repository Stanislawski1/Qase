package tests;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void checkPositiveLogin() {
        loginPage.openPage()
                .login(user, password);
    }
    @Test
    public void checkNegativeLoginWithEmptyPassword() {
        loginStep.checkNegativeLoginWithEmptyPassword(user, "");
    }
    @Test
    public void checkNegativeLoginWithEmptyEmail() {
        loginStep.checkNegativeLoginWithEmptyEmail("", password);
    }
    @Test
    public void checkWithTestCred() {
        loginStep.checkNegativeLoginWithTestCred("test", "test");
    }
}
