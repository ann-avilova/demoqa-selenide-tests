package org.example.tests;

import io.qameta.allure.Feature;
import org.example.pages.PracticeFormPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Сложная форма регистрации")
public class PracticeFormTest extends BaseTest {

    @Test
    @DisplayName("Заполнение формы регистрации")
    void fillFirstPartOfFormTest() {
        new PracticeFormPage()
                .openPage()
                .setFullName("Anna", "Petrova")
                .setEmail("anna@test.com")
                .selectGender("Female")
                .setPhoneNumber("9991234567")
                .setBirthDate(30, "May", "1995")
                .setSubject("Maths")
                .selectHobby("Reading")
                //вторая часть
                .uploadPicture("testSelenide.png") // <-- укажите имя вашего файла из src/test/resources
                .setAddress("Санкт-Петербург, Невский проспект")
                .selectStateAndCity("NCR", "Delhi")
                .submitForm()
                // Проверяем итоговую таблицу
                .checkResultRow("Student Name", "Anna Petrova")
                .checkResultRow("Student Email", "anna@test.com")
                .checkResultRow("Gender", "Female")
                .checkResultRow("Mobile", "9991234567")
                .checkResultRow("Date of Birth", "30 May,1995")
                .checkResultRow("Subjects", "Maths")
                .checkResultRow("Hobbies", "Reading")
                .checkResultRow("Picture", "testSelenide.png")
                .checkResultRow("Address", "Санкт-Петербург, Невский проспект")
                .checkResultRow("State and City", "NCR Delhi");
    }
}
