package elements;

import base.BaseTest;
import com.codeborne.selenide.CollectionCondition;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;

import static com.codeborne.selenide.Selenide.*;

public class ElementsCheckBoxUiTest extends BaseTest {

    @BeforeEach
    void beforeEach() {
        open("/checkbox");
    }

    @Test
    public void checkIfParentClickSelectsAndDeselectsAllChildren() {
        log.info("Get parent (Home) and check it");
        var homeCheck = findTreeCheckboxWithText("Home");
        homeCheck.click();
        log.info("Check if all children selected");
        $$x("//span[@class='text-success']")
                .shouldHave(
                        CollectionCondition.containExactTextsCaseSensitive(
                                List.of("desktop", "documents", "downloads")));
        log.info("Uncheck parent");
        homeCheck.click();
        log.info("Check if no children selected");
        $x("//div[@id='result']").shouldNotBe(Condition.exist);
    }

    @ParameterizedTest
    @MethodSource("homeChildrenTexts")
    public void checkIfChildrenSemiSelectsParent(List<String> children) {
        log.info("Get parent (Home) and expand it");
        findTreeSwitchWithText("Home").click();
        log.info("Select children");
        selectChildrenCheckboxes(children);
        log.info("Check if parent is semi-selected");
        findTreeCheckboxWithText("Home")
                .shouldHave(Condition.attribute("aria-checked", "mixed"));
        log.info("Uncheck children");
        selectChildrenCheckboxes(children);
        log.info("Check if parent is unselected");
        findTreeCheckboxWithText("Home")
                .shouldHave(Condition.attribute("aria-checked", "false"));
    }

    @Test
    public void checkIfNestedChildrenSemiSelectsParent() {
        log.info("Get parent (Home) and expand it");
        findTreeSwitchWithText("Home").click();
        log.info("Expand child");
        findTreeSwitchWithText("Desktop").click();
        log.info("Select child");
        findTreeCheckboxWithText("Notes").click();
        log.info("Check if parent is semi-selected");
        findTreeCheckboxWithText("Desktop")
                .shouldHave(Condition.attribute("aria-checked", "mixed"));
        findTreeCheckboxWithText("Home")
                .shouldHave(Condition.attribute("aria-checked", "mixed"));
        log.info("Uncheck child");
        findTreeCheckboxWithText("Notes").click();
        log.info("Check if parent is unselected");
        findTreeCheckboxWithText("Desktop")
                .shouldHave(Condition.attribute("aria-checked", "false"));
        findTreeCheckboxWithText("Home")
                .shouldHave(Condition.attribute("aria-checked", "false"));
        log.info("Select all nested children");
        selectChildrenCheckboxes(List.of("Notes", "Commands"));
        log.info("Check if root parent is semi-selected and first parent is fully selected");
        findTreeCheckboxWithText("Desktop")
                .shouldHave(Condition.attribute("aria-checked", "true"));
        findTreeCheckboxWithText("Home")
                .shouldHave(Condition.attribute("aria-checked", "mixed"));
    }

    private SelenideElement findTreeSwitchWithText(String text) {
        return $x("//span[@class='rc-tree-title'][text()='" + text
                + "']/../preceding-sibling::span[contains(@class, 'rc-tree-switcher')]");
    }

    private SelenideElement findTreeCheckboxWithText(String text) {
        return $x("//span[@class='rc-tree-title'][text()='" + text
                + "']/../preceding-sibling::span[@role='checkbox']");
    }

    private void selectChildrenCheckboxes(List<String> children) {
        children.forEach((child) -> findTreeCheckboxWithText(child).click());
    }

    static private List<List<String>> homeChildrenTexts() {
        return List.of(List.of("Desktop"), List.of("Desktop", "Documents"));
    }
}
