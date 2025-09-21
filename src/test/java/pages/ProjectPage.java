package pages;

import com.codeborne.selenide.SelenideElement;
import dto.Elements;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static dto.Elements.*;

public class ProjectPage {

    public ProjectPage openPage() {
        open("/projects");
        return this;
    }

    public ProjectPage waitTillOpen() {
        logo.shouldBe(visible).shouldHave(
                text(CREATE_NEW_PROJECT)
        );
        return this;
    }

    public ProjectPage createProject(String project) {
        $(byText(CREATE_NEW_PROJECT)).click();
        $(PROJECT_NAME).setValue(project);
        $(byText(CREATE_NEW_PROJECT)).click();
        return this;
    }

    public ProjectPage deleteProject(String project) {
        $(byText(project))
                .ancestor("tr")
                .find(OPEN_ACTION_MENU)
                .click();
        $(REMOVE_BUTTON).click();
        $x(DELETE_PROJECT).click();
        $x(MARK_IS_FAVORITE)
                .sibling(1)
                .find("Алиса")
                .click();

        return this;
    }

    public ProjectPage checkOfDeleting(String project) {
        $(project).shouldNotBe(visible);
        return this;
    }
}
