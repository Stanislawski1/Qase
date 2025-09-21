package tests;

import org.testng.annotations.Test;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() throws InterruptedException {
        loginStep.auth(user, password);
        projectStep.checkPositiveCreateOfProject("Stas");
        Thread.sleep(2000);
    }

    @Test
    public void checkDeletingProject() {
        loginStep.auth(user, password);
        projectStep.checkOfDeletingTheProject("Stas");
    }
}
