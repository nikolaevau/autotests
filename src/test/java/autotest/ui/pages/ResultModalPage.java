package autotest.ui.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.$;

public class ResultModalPage {
    private SelenideElement modalTitle = $("#example-modal-sizes-title-lg");
    private SelenideElement modalTable = $(".table-responsive");

    @Step("Проверяем, что модальное окно с результатами появилось")
    public ResultModalPage verifyModalAppears() {
        modalTitle.should(appear)
                .shouldHave(text("Thanks for submitting the form"));
        return this;
    }

    @Step("Проверяем значение поля '{fieldName}'")
    public ResultModalPage verifyField(String fieldName, String expectedValue) {
        modalTable.$$("tr")
                .findBy(text(fieldName))
                .shouldHave(text(expectedValue));
        return this;
    }

    @Step("Проверяем, что модальное окно НЕ появилось")
    public void verifyModalNotAppears() {
        modalTitle.shouldNotBe(visible);
    }
}