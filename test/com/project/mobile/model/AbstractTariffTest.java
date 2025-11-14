package com.project.mobile.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AbstractTariffTest {

    @Test
    void testCompareTo() {
        AbstractTariff low = new BasicTariff("Дешевий", 100, 0, 0, 0, 0);
        AbstractTariff mid = new BasicTariff("Середній", 200, 0, 0, 0, 0);
        AbstractTariff mid_clone = new BasicTariff("Інший", 200, 0, 0, 0, 0);
        AbstractTariff high = new BasicTariff("Дорогий", 300, 0, 0, 0, 0);

        assertTrue(low.compareTo(mid) < 0, "100 має бути менше 200");
        assertTrue(high.compareTo(mid) > 0, "300 має бути більше 200");
        assertEquals(0, mid.compareTo(mid_clone), "200 має бути рівне 200");
    }
}