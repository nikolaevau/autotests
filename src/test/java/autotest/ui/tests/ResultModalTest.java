package autotest.ui.tests;

import autotest.ui.pages.PracticeFormPage;
import io.qameta.allure.Allure;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;


@Epic("UI: Форма регистрации")
@Feature("Модальное окно")
@Tag("popup")
@Tag("results")
@DisplayName("Проверка popup с результатами заполнения формы")
public class ResultModalTest extends TestBase {

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @Tag("positive")
    @DisplayName("Проверка отображения результатов в модальном окне")
    void checkResultsPopupAfterFormSubmission() {
        PracticeFormPage practiceForm = new PracticeFormPage();

        Allure.step("1. Открываем страницу с формой", () -> {
            practiceForm.openPage();
        });

        Allure.step("2. Заполняем и отправляем форму", () -> {
            var resultModal = practiceForm
                    .setFirstName("Ульяна")
                    .setLastName("Николаева")
                    .setEmail("test@example.com")
                    .choiceGender()
                    .setPhone("9879870303")
                    .choiceDateBirth("30", "May", "1996")
                    .setSubjects("Social Studies")
                    .choiseHobbies()
                    .downloadPicture("1.jpg")
                    .setAddress("Казань, Космонавтов, д.23, кв.122")
                    .setState("NCR")
                    .setCity("Gurgaon")
                    .pressSubmit();

            Allure.step("3. Проверяем появление popup", () -> {
                resultModal.verifyModalAppears();
            });

            Allure.step("4. Проверяем данные в popup", () -> {
                resultModal
                        .verifyField("Student Name", "Ульяна Николаева")
                        .verifyField("Student Email", "test@example.com")
                        .verifyField("Gender", practiceForm.getSelectedGender())
                        .verifyField("Mobile", "9879870303")
                        .verifyField("Date of Birth", "30 May,1996")
                        .verifyField("Subjects", "Social Studies")
                        .verifyField("Hobbies", practiceForm.getSelectedHobbies())
                        .verifyField("Picture", "1.jpg")
                        .verifyField("Address", "Казань, Космонавтов, д.23, кв.122")
                        .verifyField("State and City", "NCR Gurgaon");
            });

            Allure.step("5. Закрываем popup", () -> {

                $("#closeLargeModal").shouldBe(visible).click();
                resultModal.verifyModalNotAppears();
            });
        });
    }
}