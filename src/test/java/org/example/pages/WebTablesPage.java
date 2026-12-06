package org.example.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;

import static com.codeborne.selenide.CollectionCondition.size;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

public class WebTablesPage {
    // Поиск конкретной строки по тексту
    private SelenideElement findRowByText(String text) {
        return tableRows.findBy(text(text)).shouldBe(visible);
    }

    // Коллекция всех строк таблицы
    private final ElementsCollection tableRows = $$("table tbody tr");

    @Step("Открыть страницу Web Tables")
    public WebTablesPage openPage(){
        open("/webtables");
        return this;
    }
    @Step("Удалить из таблицы сотрудника с именем '{firstName}'")
    public WebTablesPage deleteUserByName(String firstName) {
        findRowByText(firstName).$("[title='Delete'], span[id^='delete-record']").click();
        return this;
    }
    @Step("Проверить, что количество заполненных строк в таблице равно {expectedCount}")
    public WebTablesPage checkFilledRowsCount(int expectedCount) {
        tableRows.filterBy(text("@")).shouldHave(size(expectedCount));
        return this;
    }
    @Step("Проверить, что в строке сотрудника '{firstName}' указана зарплата '{expectedSalary}'")
    public WebTablesPage checkUserSalary(String firstName, String expectedSalary) {
        findRowByText(firstName).shouldHave(text(expectedSalary));
    return this;
    }
    @Step("Проверить, что сотрудник '{firstName}' отсутствует в таблице")
    public WebTablesPage checkUserNotPresent(String firstName) {
        tableRows.filterBy(text(firstName)).shouldHave(size(0));
        return this;
    }
}
