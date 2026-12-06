package org.example.tests;

import io.qameta.allure.Feature;
import org.example.pages.ButtonsPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Кнопки")
public class ButtonsTest extends BaseTest {
    @Test
    @DisplayName("Двойной клик по кнопке → сообщение \"You have done a double click\"")
    void checkDoubleClickTest() {
        new ButtonsPage()
                .openPage()
                .makeDoubleClick()
                .checkDoubleClickMessage("You have done a double click");
    }

    @Test
    @DisplayName("Правый клик по кнопке -> \"You have done a right click\"")
    void checkRightClickTest() {
        new ButtonsPage()
                .openPage()
                .makeRightClick()
                .checkRightClickMessage("You have done a right click");
    }

    @Test
    @DisplayName("Обычный клик по кнопке -> \"You have done a dynamic click\"")
    void checkSimpleClickTest() {
        new ButtonsPage()
                .openPage()
                .makeSimpleClick()
                .checkSimpleClickMessage("You have done a dynamic click");
    }
}
