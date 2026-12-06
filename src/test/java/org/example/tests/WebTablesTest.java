package org.example.tests;

import io.qameta.allure.Feature;
import org.example.pages.WebTablesPage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@Feature("Проверка данных и удаление")
public class WebTablesTest extends BaseTest{
    @Test
    @DisplayName("Проверка данных сотрудника и его удаление из таблицы")
     void checkAndDeleteUserFromTableTest() {
        new WebTablesPage()
                .openPage()
                .checkFilledRowsCount(3)
                .checkUserSalary("Alden", "12000")
                .deleteUserByName("Alden")
                .checkFilledRowsCount(2)
                .checkUserNotPresent("Alden");
    }
}
