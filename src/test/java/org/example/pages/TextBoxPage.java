package org.example.pages;

import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;


public class TextBoxPage {
    // 1.Локаторы элементов (ищем по id через символ #)
    private final SelenideElement fullNameInput = $("#userName");
    private final SelenideElement emailInput = $("#userEmail");
    private final SelenideElement currentAddressInput = $("#currentAddress");
    private final SelenideElement submitButton = $("#submit");

    //  Блок с результатом после отправки формы
    private final SelenideElement outputBox = $("#output");
    private final SelenideElement outputFullName = $("#name");
    private final SelenideElement outputEmail = $("#email");
    private final SelenideElement outputAddress = $("p#currentAddress");

    // 2. Действия на странице
    @Step("Открыть страницу Text Box")
    public TextBoxPage openPage() {
        open("/text-box");
        return this;
    }

    @Step("Заполнить имя: {name}")
    public TextBoxPage setFullName(String name) {
        fullNameInput.setValue(name);
        return this;
    }

    @Step("Заполнить email: {email}")
    public TextBoxPage setEmail(String email){
        emailInput.setValue(email);
        return this;
    }

    @Step("Заполнить текущий адрес: {address}")
    public TextBoxPage setAddress(String address){
        currentAddressInput.setValue(address);
        return this;
    }

    @Step("Нажать кнопку Submit")
    public TextBoxPage submitForm(){
        //Скроллим до кнопки, чтобы ее не перекрывал футер сайта, и кликаем
        submitButton.scrollTo().click();
        return this;
    }

    // 3. Проверки (Assertions)
    @Step("Проверить, что в результате отображаются имя '{expectedFullName}' , почта '{expectedEmail}', адрес '{expectedAddress}'")
    public TextBoxPage checkResult(String expectedFullName, String expectedEmail, String expectedAddress){
        outputBox.shouldBe(visible);
        outputFullName.shouldHave(text(expectedFullName));
        outputEmail.shouldHave(text(expectedEmail));
        outputAddress.shouldHave(text(expectedAddress));
        return this;
    }
}
