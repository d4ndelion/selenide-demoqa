package elements;

import base.BaseTest;
import base.model.TextBoxTestModel;
import base.model.aggregator.TextBoxTestModelAggregator;
import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.aggregator.AggregateWith;
import org.junit.jupiter.params.provider.CsvFileSource;

import static com.codeborne.selenide.Condition.hidden;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class ElementsTextBoxUiTest extends BaseTest {

    @BeforeEach
    void beforeEach() {
        open("/elements");
    }

    @Test
    void elementsAccordionCollapsing() {
        log.info("Get accordion");
        var accordion = $x("//span[@class='group-header']/div[contains(., 'Elements')]");
        log.info("Accordion don't have class .show");
        accordion.shouldNotHave(Condition.cssClass("show"));
    }

    @Test
    void textBoxPageOpened() {
        log.info("Open text box page");
        $x("//div[contains(@class, 'element-list')]//span[text()='Text Box']")
                .click();
        log.info("Text box page header showing");
        $x("//h1[contains(text(), 'Text Box')][@class='text-center']")
                .shouldHave(visible);
    }

    @DisplayName("Проверка Test Box для положительных классов эквивалентности")
    @ParameterizedTest(name = "[{index}] {0}")
    @CsvFileSource(resources = "/data/textbox/text_box_positive_case.csv", numLinesToSkip = 1)
    void textBoxHandlePositiveFormSubmissions(
            @AggregateWith(TextBoxTestModelAggregator.class) TextBoxTestModel textBox
    ) {
        readAndSubmitInputs(textBox);
        if (isInputNull(textBox)) {
            $x("//div[@id='output']").shouldBe(hidden);
            return;
        }
        log.info("Check output is opened");
        $x("//div[@id='output']").shouldBe(visible);
        log.info("Read outputs");
        var outputName = $x("//p[@id='name']");
        var outputEmail = $x("//p[@id='email']");
        var outputCurrentAddress = $x("//p[@id='currentAddress']");
        var outputPermanentAddress = $x("//p[@id='permanentAddress']");
        assert (outputName.text().contains(textBox.fullName()));
        assert (outputEmail.text().contains(textBox.email()));
        assert (outputCurrentAddress.text().contains(textBox.currentAddress()));
        assert (outputPermanentAddress.text().contains(textBox.permanentAddress()));
    }

    @DisplayName("Проверка Test Box для негативных классов эквивалентности")
    @ParameterizedTest(name = "[{index}] {0}")
    @CsvFileSource(resources = "/data/textbox/text_box_negative_case.csv", numLinesToSkip = 1)
    void textBoxHandleNegativeFormSubmissions(
            @AggregateWith(TextBoxTestModelAggregator.class) TextBoxTestModel textBox
    ) {
        readAndSubmitInputs(textBox);
        log.info("Check if email has error");
        $x("//input[@id='userEmail']").shouldHave(Condition.cssClass("field-error"));
    }

    private boolean isInputNull(TextBoxTestModel textBox) {
        if (textBox.fullName() == null) return true;
        if (textBox.email() == null) return true;
        if (textBox.currentAddress() == null) return true;
        return textBox.permanentAddress() == null;
    }

    private void readAndSubmitInputs(TextBoxTestModel textBox) {
        log.info("At text box page");
        open("/text-box");
        log.info("Read inputs");
        var userNameInput = $x("//input[@id='userName']");
        var emailInput = $x("//input[@id='userEmail']");
        var currentAddressInput = $x("//textarea[@id='currentAddress']");
        var permanentAddressInput = $x("//textarea[@id='permanentAddress']");
        log.info("Write inputs");
        if (!isInputNull(textBox)) {
            userNameInput.sendKeys(textBox.fullName());
            emailInput.sendKeys(textBox.email());
            currentAddressInput.sendKeys(textBox.currentAddress());
            permanentAddressInput.sendKeys(textBox.permanentAddress());
        }
        log.info("Send inputs");
        var submitButton = $x("//button[@id='submit']");
        submitButton.click();
    }
}
