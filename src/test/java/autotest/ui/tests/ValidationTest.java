package autotest.ui.tests;

import autotest.ui.data.TestDataGenerator;
import autotest.ui.pages.PracticeFormPage;
import autotest.ui.utils.RandomUtils;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Selenide.$;

@Epic("UI: Форма регистрации")
@Feature("Проверка валидации полей")
public class ValidationTest extends TestBase {

    enum RequiredField {
        FIRST_NAME,
        LAST_NAME,
        GENDER,
        PHONE
    }

    private void clickGenderRadio(String gender) {
        switch(gender) {
            case "Male":
                $("label[for='gender-radio-1']").click();
                break;
            case "Female":
                $("label[for='gender-radio-2']").click();
                break;
            case "Other":
                $("label[for='gender-radio-3']").click();
                break;
        }
    }

    @Tag("negative")
    @ParameterizedTest(name = "Проверка обязательного поля: {0}")
    @EnumSource(RequiredField.class)
    @Story("Валидация обязательных полей")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка обязательных полей")
    void requiredFieldsValidation(RequiredField field) {
        PracticeFormPage formPage = new PracticeFormPage();

        String randomFirstName = TestDataGenerator.getRandomFirstName();
        String randomLastName = TestDataGenerator.getRandomLastName();
        String randomPhone = TestDataGenerator.getRandomPhone();
        String randomGender = RandomUtils.getRandomGender();

        formPage.openPage();

        switch (field) {
            case FIRST_NAME:
                formPage.setLastName(randomLastName)
                        .setPhone(randomPhone);
                clickGenderRadio(randomGender);
                break;

            case LAST_NAME:
                formPage.setFirstName(randomFirstName)
                        .setPhone(randomPhone);
                clickGenderRadio(randomGender);
                break;

            case GENDER:
                formPage.setFirstName(randomFirstName)
                        .setLastName(randomLastName)
                        .setPhone(randomPhone);
                break;

            case PHONE:
                formPage.setFirstName(randomFirstName)
                        .setLastName(randomLastName);
                clickGenderRadio(randomGender);
                break;
        }

        formPage.pressSubmit()
                .verifyModalNotAppears();
    }

    @Tag("negative")
    @ParameterizedTest(name = "Невалидный email: {0}")
    @ValueSource(strings = {
            "test",
            "test@",
            "test@domain",
            "@domain.com",

    })
    @Story("Валидация email")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка невалидных email")
    void invalidEmailValidation(String invalidEmail) {
        PracticeFormPage formPage = new PracticeFormPage();

        formPage.openPage()
                .setFirstName(TestDataGenerator.getRandomFirstName())
                .setLastName(TestDataGenerator.getRandomLastName())
                .setEmail(invalidEmail)
                .choiceGender()
                .setPhone(TestDataGenerator.getRandomPhone())
                .pressSubmit()
                .verifyModalNotAppears();
    }

    @Tag("negative")
    @ParameterizedTest(name = "Невалидный телефон: {0}")
    @ValueSource(strings = {
            "123",
            "abcdefghij",


    })
    @Story("Валидация телефона")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка невалидных телефонов")
    void invalidPhoneValidation(String invalidPhone) {
        PracticeFormPage formPage = new PracticeFormPage();

        formPage.openPage()
                .setFirstName(TestDataGenerator.getRandomFirstName())
                .setLastName(TestDataGenerator.getRandomLastName())
                .setEmail(TestDataGenerator.getRandomEmail())
                .choiceGender()
                .setPhone(invalidPhone)
                .pressSubmit()
                .verifyModalNotAppears();
    }

    @Tag("positive")
    @ParameterizedTest(name = "Валидный телефон: {0}")
    @ValueSource(strings = {
            "9123456789",
            "9876543210",

    })
    @Story("Валидация телефона")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Проверка валидных телефонов")
    void validPhoneValidation(String validPhone) {
        PracticeFormPage formPage = new PracticeFormPage();

        formPage.openPage()
                .setFirstName(TestDataGenerator.getRandomFirstName())
                .setLastName(TestDataGenerator.getRandomLastName())
                .setEmail(TestDataGenerator.getRandomEmail())
                .choiceGender()
                .setPhone(validPhone)
                .pressSubmit()
                .verifyModalAppears();
    }

}