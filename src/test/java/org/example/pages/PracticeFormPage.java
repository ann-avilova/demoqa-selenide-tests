package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class PracticeFormPage {
    // 1. Локаторы
    private final SelenideElement firstNameInput = $("#firstName");
    private final SelenideElement lastNameInput = $("#lastName");
    private final SelenideElement userEmailInput = $("#userEmail");
    private final SelenideElement genderWrapper = $("#genterWrapper"); // да, на сайте опечатка в id (genter)
    private final SelenideElement userNumberInput = $("#userNumber");
    private final SelenideElement dateOfBirthInput = $("#dateOfBirthInput");
    private final SelenideElement hobbiesWrapper = $("#hobbiesWrapper");

    // --- Новые локаторы для второй части формы ---
    private final SelenideElement subjectsInput = $("#subjectsInput");
    private final SelenideElement uploadPictureInput = $("#uploadPicture");
    private final SelenideElement currentAddressInput = $("#currentAddress");
    private final SelenideElement stateSelect = $("#state");
    private final SelenideElement citySelect = $("#city");
    private final SelenideElement submitButton = $("#submit");

    // Модальное окно с итоговой таблицей
    private final SelenideElement modalWindow = $(".modal-content");
    private final SelenideElement resultsTable = $(".table-responsive");

    // 2. Действия
    @Step("Открыть страницу формы регистрации")
    public PracticeFormPage openPage(){
        open("/automation-practice-form");
        return this;
    }
    @Step("Заполнить имя и фамилию: {firstName} {lastName}")
    public PracticeFormPage setFullName(String firstName, String lastName){
        firstNameInput.setValue(firstName);
        lastNameInput.setValue(lastName);
        return this;
    }
    @Step("Заполнить email: {email}")
    public PracticeFormPage setEmail(String email) {
        userEmailInput.setValue(email);
        return this;
    }
    @Step("Выбрать пол: {gender}")
    public PracticeFormPage selectGender(String gender){
        genderWrapper.$(byText(gender)).click();
        return this;
    }
    @Step("Заполнить номер телефона (10 цифр): {phone}")
    public PracticeFormPage setPhoneNumber(String phone) {
        userNumberInput.setValue(phone);
        return this;
    }
    @Step("Выбрать дату рождения: {day} {month} {year}")
    public PracticeFormPage setBirthDate(int day, String month, String year){
        dateOfBirthInput.click();
        $(".react-datepicker__month-select").selectOption(month);
        $(".react-datepicker__year-select").selectOption(year);
        // Формируем селестор дня, например .react-datepicker__day--015
        $(".react-datepicker__day--" + String.format("%03d", day) +
                ":not(.react-datepicker__day--outside-month)").click();
        return this;
    }
    @Step("Выбрать хобби: {hobby}")
    public PracticeFormPage selectHobby(String hobby) {
        hobbiesWrapper.$(byText(hobby)).scrollTo().click();
        return this;
    }
    // --- Новые методы действий ---
    @Step("Выбрать предмет: {subject}")
    public PracticeFormPage setSubject(String subject) {
        subjectsInput.setValue(subject).pressEnter();
        return this;
    }

    @Step("Загрузить файл из ресурсов: {fileName}")
    public PracticeFormPage uploadPicture(String fileName) {
        uploadPictureInput.uploadFromClasspath(fileName);
        return this;
    }

    @Step("Заполнить адрес: {address}")
    public PracticeFormPage setAddress(String address) {
        currentAddressInput.setValue(address);
        return this;
    }

    @Step("Выбрать штат: {state} и город: {city}")
    public PracticeFormPage selectStateAndCity(String state, String city) {
        stateSelect.scrollTo().click();
        stateSelect.$(byText(state)).click();

        citySelect.click();
        citySelect.$(byText(city)).click();
        return this;
    }

    @Step("Отправить форму")
    public PracticeFormPage submitForm() {
        submitButton.scrollTo().click();
        return this;
    }

    // --- Проверка итоговой таблицы ---
    @Step("Проверить, что в итоговой таблице в строке '{label}' указано значение '{expectedValue}'")
    public PracticeFormPage checkResultRow(String label, String expectedValue) {
        modalWindow.shouldBe(visible);
        resultsTable.$(byText(label)).parent().shouldHave(text(expectedValue));
        return this;
    }

}
