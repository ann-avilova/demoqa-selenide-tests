package org.example.tests;

import io.qameta.allure.Feature;
import org.example.pages.TextBoxPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Формы ввода")
public class TextBoxTest extends BaseTest {

    @Test
    @DisplayName("Успешная отправка формы Text Box")
    void fillTextBoxFormTest(){
        new TextBoxPage()
                .openPage()
                .setFullName("Anna")
                .setEmail("anna@gmail.com")
                .setAddress("СПб")
                .submitForm()
                .checkResult("Anna", "anna@gmail.com", "СПб");
    }
}
