package org.example.tests;

import io.qameta.allure.Feature;
import org.example.pages.TextBoxPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Формы ввода")
public class TextBoxTest extends BaseTest {

    @Test
    @DisplayName("Успешная отправка формы Tex Box")
    void fillTextBoxFormTest(){
        new TextBoxPage()
                .openPage()
                .setFullName("Anna")
                .setEmail("Anna@gmail.com")
                .setAddress("Спб")
                .submitForm()
                .checkResult("Anna", "Anna@gmail.com", "Спб");
    }
}
