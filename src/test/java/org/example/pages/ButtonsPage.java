package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class ButtonsPage {
    // 1.Локаторы кнопок
    private final SelenideElement doubleClickBtn = $("#doubleClickBtn");
    private final SelenideElement rightClickBtn = $("#rightClickBtn");
    private final SelenideElement dynamicClickBtn = $(byText("Click Me"));

    // Локаторы сообщений после кликов
    private final SelenideElement doubleClickMessage = $("#doubleClickMessage");
    private final SelenideElement rightClickMessage = $("#rightClickMessage");
    private final SelenideElement dynamicClickMessage = $("#dynamicClickMessage");

    // 2. Действия на странице
    @Step("Открыть страницу Buttons")
    public ButtonsPage openPage(){
        open("/buttons");
        return this;
    }
    @Step("Выполнить двойной клик")
    public ButtonsPage makeDoubleClick(){
        doubleClickBtn.doubleClick();
        return this;
    }
    @Step("Выполнить правый клик")
    public ButtonsPage makeRightClick() {
        rightClickBtn.contextClick();
        return this;
    }

    @Step("Выполнить обычный клик")
    public ButtonsPage makeSimpleClick() {
        dynamicClickBtn.click();
        return this;
    }

    // 3.
    @Step("Проверить текст после двойного клика: {expectedText}")
    public ButtonsPage checkDoubleClickMessage(String expectedText) {
        doubleClickMessage.shouldHave(text(expectedText));
        return this;
    }

    @Step("Проверить текст после правого клика: {expectedText}")
    public ButtonsPage checkRightClickMessage(String expectedText) {
        rightClickMessage.shouldHave(text(expectedText));
        return this;
    }

    @Step("Проверить текст после обычного клика: {expectedText}")
    public ButtonsPage checkSimpleClickMessage(String expectedText) {
        dynamicClickMessage.shouldHave(text(expectedText));
        return this;
    }
}
