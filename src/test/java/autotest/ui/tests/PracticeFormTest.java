package autotest.ui.tests;

import autotest.ui.data.TestDataGenerator;
import autotest.ui.pages.PracticeFormPage;
import autotest.ui.utils.RandomUtils;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static com.codeborne.selenide.Selenide.*;

@Epic("UI: Форма регистрации")
@Feature("Основное заполнение формы")
public class PracticeFormTest extends TestBase {

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Tag("positive")
    @Story("Успешное заполнение формы")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Заполнение всех полей формы с случайными данными")
    void fillAllFieldsWithRandomData() {
        PracticeFormPage formPage = new PracticeFormPage();

        String firstName = TestDataGenerator.getRandomFirstName();
        String lastName = TestDataGenerator.getRandomLastName();
        String email = TestDataGenerator.getRandomEmail();
        String phone = TestDataGenerator.getRandomPhone();
        String address = TestDataGenerator.getRandomAddress();
        List<String> hobbies = RandomUtils.getRandomHobbies();
        String subject = RandomUtils.getRandomSubject();
        String state = RandomUtils.getRandomState();
        String city = RandomUtils.getRandomCity(state);

        formPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .choiceGender()
                .setPhone(phone)
                .choiceDateBirth("15", "March", "1990")
                .setSubjects(subject)
                .choiseHobbies()
                .setAddress(address)
                .setState(state)
                .setCity(city)
                .pressSubmit()
                .verifyModalAppears()
                .verifyField("Student Name", firstName + " " + lastName)
                .verifyField("Student Email", email)
                .verifyField("Gender", formPage.getSelectedGender())
                .verifyField("Mobile", phone)
                .verifyField("Date of Birth", "15 March,1990")
                .verifyField("Subjects", subject)
                .verifyField("Hobbies", formPage.getSelectedHobbies())
                .verifyField("Address", address)
                .verifyField("State and City", state + " " + city);
    }

    @Test
    @Tag("positive")
    @Story("Случайные данные")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Заполнение только обязательных полей")
    void fillOnlyRequiredFields() {
        PracticeFormPage formPage = new PracticeFormPage();

        String firstName = TestDataGenerator.getRandomFirstName();
        String lastName = TestDataGenerator.getRandomLastName();
        String phone = TestDataGenerator.getRandomPhone();

        formPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .choiceGender()
                .setPhone(phone)
                .pressSubmit()
                .verifyModalAppears()
                .verifyField("Student Name", firstName + " " + lastName)
                .verifyField("Gender", formPage.getSelectedGender())
                .verifyField("Mobile", phone);
    }

    @Test
    @Tag("negative")
    @Story("Валидация формы")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Отправка пустой формы")
    void submitEmptyForm() {
        PracticeFormPage formPage = new PracticeFormPage();

        formPage.openPage()
                .pressSubmit()
                .verifyModalNotAppears();
    }

    @ParameterizedTest
    @Tag("positive")
    @ValueSource(ints = {1, 2, 3, 4, 5})
    @Story("Многократный запуск")
    @Severity(SeverityLevel.NORMAL)
    @DisplayName("Многократная проверка заполнения обязательных полей")
    void multipleRunsRequiredFields(int runNumber) {
        PracticeFormPage formPage = new PracticeFormPage();

        System.out.println("=== Запуск #" + runNumber + " ===");

        String firstName = TestDataGenerator.getRandomFirstName();
        String lastName = TestDataGenerator.getRandomLastName();
        String phone = TestDataGenerator.getRandomPhone();

        formPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .choiceGender()
                .setPhone(phone)
                .pressSubmit()
                .verifyModalAppears()
                .verifyField("Student Name", firstName + " " + lastName)
                .verifyField("Gender", formPage.getSelectedGender())
                .verifyField("Mobile", phone);

        System.out.println("Данные запуска #" + runNumber + ":");
        System.out.println("- Имя: " + firstName);
        System.out.println("- Фамилия: " + lastName);
        System.out.println("- Телефон: " + phone);
        System.out.println("- Пол: " + formPage.getSelectedGender());
    }

    @Test
    @Tag("validation")
    @Story("Валидация email")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка валидации email - неверный формат")
    void validationInvalidEmailFormat() {
        PracticeFormPage formPage = new PracticeFormPage();

        String firstName = TestDataGenerator.getRandomFirstName();
        String lastName = TestDataGenerator.getRandomLastName();
        String phone = TestDataGenerator.getRandomPhone();

        formPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail("@gmail")
                .choiceGender()
                .setPhone(phone)
                .pressSubmit()
                .verifyModalNotAppears();
    }

    @Test
    @Tag("positive")
    @Story("Минимальные данные")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Заполнение только имени и фамилии")
    void fillOnlyNameAndLastName() {
        PracticeFormPage formPage = new PracticeFormPage();

        String firstName = TestDataGenerator.getRandomFirstName();
        String lastName = TestDataGenerator.getRandomLastName();

        System.out.println("Тестовые данные:");
        System.out.println("Имя: " + firstName);
        System.out.println("Фамилия: " + lastName);

        formPage.openPage()
                .setFirstName(firstName)
                .setLastName(lastName)
                .pressSubmit();

        System.out.println("Тест выполнен с данными: " + firstName + " " + lastName);
    }
}