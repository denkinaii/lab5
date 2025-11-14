package com.project.mobile.service; // Пакет має бути той самий!

import com.project.mobile.model.AbstractTariff;
import com.project.mobile.model.BasicTariff;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MobileCompanyTest {

    private MobileCompany company;

    @BeforeEach
    void setUp() {
        company = new MobileCompany();
    }


    @Test
    void testAddTariffAndGetTotalClients() {
        assertEquals(0, company.getTotalClients(), "Нова компанія має 0 клієнтів");

        company.addTariff(new BasicTariff("Лайт", 100, 10, 0, 0, 0));

        assertEquals(10, company.getTotalClients(), "Має бути 10 клієнтів");

        company.addTariff(new BasicTariff("Ультра", 300, 25, 0, 0, 0));

        assertEquals(35, company.getTotalClients(), "Має бути 35 (10 + 25) клієнтів");
    }

    @Test
    void testSortTariffsByFee() {
        company.addTariff(new BasicTariff("Середній", 200, 10, 0, 0, 0));
        company.addTariff(new BasicTariff("Дешевий", 100, 10, 0, 0, 0));
        company.addTariff(new BasicTariff("Дорогий", 300, 10, 0, 0, 0));

        company.sortTariffsByFee();

        List<AbstractTariff> sortedList = company.getTariffs();
        assertEquals("Дешевий", sortedList.get(0).getName(), "Першим має бути найдешевший");
        assertEquals("Середній", sortedList.get(1).getName(), "Другим - середній");
        assertEquals("Дорогий", sortedList.get(2).getName(), "Третім - найдорожчий");
    }

    @Test
    void testFindTariffsByFeeRange() {
        company.addTariff(new BasicTariff("A (100)", 100, 10, 0, 0, 0)); // Входить
        company.addTariff(new BasicTariff("B (150)", 150, 10, 0, 0, 0)); // Входить
        company.addTariff(new BasicTariff("C (200)", 200, 10, 0, 0, 0)); // Не входить (межа)

        // 2. Act (Дія)
        List<AbstractTariff> found = company.findTariffsByFeeRange(100, 199.9);

        // 3. Assert (Перевірка)
        assertEquals(2, found.size(), "Має знайти 2 тарифи");
        assertEquals("A (100)", found.get(0).getName());
        assertEquals("B (150)", found.get(1).getName());
    }

    @Test
    void testGetTariffsAndSetTariffs() {
        // Перевіряємо, що getTariffs повертає порожній список
        assertTrue(company.getTariffs().isEmpty(), "Список має бути порожнім");

        // Створюємо новий список і "заливаємо" його через setTariffs
        List<AbstractTariff> newList = new ArrayList<>();

        // ВИПРАВЛЕНО ТУТ: .add з маленької літери
        newList.add(new BasicTariff("Новий", 50, 5, 0, 0, 0));

        company.setTariffs(newList);

        // Перевіряємо, що getTariffs повернув не порожній список
        assertEquals(1, company.getTariffs().size(), "Тепер у списку 1 тариф");
    }
}