package autotest.ui.pages;


import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import java.util.ArrayList;
import java.util.List;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;

public class PracticeFormPage {
    private SelenideElement
            firstNameInput = $("#firstName"),
            lastNameInput = $("#lastName"),
            emailInput = $("#userEmail"),
            mobileInput = $("#userNumber"),
            dateOfBirthInput = $("#dateOfBirthInput"),
            subjectsInput = $("#subjectsInput"),
            uploadPictureInput = $("#uploadPicture"),
            addressInput = $("#currentAddress"),
            submitButton = $("#submit");

    private String selectedGender;
    private List<String> selectedHobbies = new ArrayList<>();
    private ResultModalPage resultModal;
    private String enteredFirstName;
    private String enteredLastName;
    private String enteredEmail;
    private String enteredPhone;
    private String enteredAddress;

    @Step("Открываем страницу формы")
    public PracticeFormPage openPage() {
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").shouldBe(visible);

        executeJavaScript("$('footer').remove()");
        executeJavaScript("$('#fixedban').remove()");

        return this;
    }

    @Step("Вводим Имя: {value}")
    public PracticeFormPage setFirstName(String value) {
        firstNameInput.setValue(value);
        enteredFirstName = value;
        return this;
    }

    @Step("Вводим фамилию: {value}")
    public PracticeFormPage setLastName(String value) {
        lastNameInput.setValue(value);
        enteredLastName = value;
        return this;
    }

    @Step("Вводим email: {value}")
    public PracticeFormPage setEmail(String value) {
        emailInput.setValue(value);
        enteredEmail = value;
        return this;
    }

    @Step("Выбор пола")
    public PracticeFormPage choiceGender() {
        selectedGender = autotest.ui.utils.RandomUtils.getRandomGender();

        switch(selectedGender) {
            case "Male": $("label[for='gender-radio-1']").click(); break;
            case "Female": $("label[for='gender-radio-2']").click(); break;
            case "Other": $("label[for='gender-radio-3']").click(); break;
        }
        return this;
    }

    @Step("Получаем выбранный пол")
    public String getSelectedGender() {
        return selectedGender;
    }

    @Step("Вводим телефон: {value}")
    public PracticeFormPage setPhone(String value) {
        mobileInput.setValue(value);
        enteredPhone = value;
        return this;
    }

    @Step("Выбираем дату рождения: {day} {month} {year}")
    public PracticeFormPage choiceDateBirth(String day, String month, String year) {
        dateOfBirthInput.click();
        $(".react-datepicker__month-select").selectOption(month);
        $(".react-datepicker__year-select").selectOption(year);

        String dayWithoutZero = day.replaceFirst("^0", "");
        $$(".react-datepicker__day:not(.react-datepicker__day--outside-month)")
                .findBy(text(dayWithoutZero))
                .click();
        return this;
    }

    @Step("Выбираем предмет: {value}")
    public PracticeFormPage setSubjects(String value) {
        subjectsInput.setValue(value).pressEnter();
        return this;
    }

    @Step("Выбираем хобби")
    public PracticeFormPage choiseHobbies() {
        List<String> hobbies = autotest.ui.utils.RandomUtils.getRandomHobbies();
        selectedHobbies = hobbies;

        for (String hobby : hobbies) {
            switch(hobby) {
                case "Sports": $("label[for='hobbies-checkbox-1']").click(); break;
                case "Reading": $("label[for='hobbies-checkbox-2']").click(); break;
                case "Music": $("label[for='hobbies-checkbox-3']").click(); break;
            }
        }
        return this;
    }

    @Step("Получаем выбранные хобби")
    public String getSelectedHobbies() {
        return String.join(", ", selectedHobbies);
    }

    @Step("Загружаем фото")
    public PracticeFormPage downloadPicture(String fileName) {
        try {
            uploadPictureInput.uploadFromClasspath(fileName);
        } catch (Exception e) {
            System.out.println("Файл " + fileName + " не найден, пропускаем");
        }
        return this;
    }

    @Step("Вводим адрес: {value}")
    public PracticeFormPage setAddress(String value) {
        addressInput.setValue(value);
        enteredAddress = value;
        return this;
    }

    @Step("Выбираем штат: {state}")
    public PracticeFormPage setState(String state) {
        $("#state").click();
        $(byText(state)).click();
        return this;
    }

    @Step("Выбираем город: {city}")
    public PracticeFormPage setCity(String city) {
        $("#city").click();
        $(byText(city)).click();
        return this;
    }

    @Step("Нажимаем Submit")
    public ResultModalPage pressSubmit() {
        submitButton.scrollIntoView(true).click();
        resultModal = new ResultModalPage();
        return resultModal;
    }

    @Step("Получаем модальное окно результатов")
    public ResultModalPage getResultModal() {
        return resultModal;
    }

    @Step("Проверяем, что попап не появился")
    public PracticeFormPage verifyNoPopup() {
        $("#example-modal-sizes-title-lg").shouldNotBe(visible);
        return this;
    }

    public String getEnteredFirstName() {
        return enteredFirstName;
    }

    public String getEnteredLastName() {
        return enteredLastName;
    }

    public String getEnteredEmail() {
        return enteredEmail;
    }

    public String getEnteredPhone() {
        return enteredPhone;
    }

    public String getEnteredAddress() {
        return enteredAddress;
    }
}