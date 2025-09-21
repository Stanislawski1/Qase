package tests;

import org.testng.annotations.Test;

public class ProjectTest extends BaseTest {

    @Test
    public void checkCreateProject() {
        loginStep.auth(user, password);
        projectStep.checkPositiveCreateOfProject("Stas");
    }

    @Test
    public void checkDeletingProject() {
        loginStep.auth(user, password);
        projectStep.checkOfDeletingTheProject("Stas");
    }
}
