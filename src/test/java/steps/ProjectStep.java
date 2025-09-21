package steps;

import pages.LoginPage;
import pages.ProjectPage;

public class ProjectStep {

    LoginPage loginPage;
    ProjectPage projectPage;

    public ProjectStep() {
        loginPage = new LoginPage();
        projectPage = new ProjectPage();
    }

    public void checkPositiveCreateOfProject(String project) {
        projectPage.waitTillOpen()
                .createProject(project);
//                .openPage()
//                .waitTillOpen();
    }

    public void checkOfDeletingTheProject(String project) {
        checkPositiveCreateOfProject(project);
                projectPage.deleteProject(project)
                .checkOfDeleting(project);
    }
}
