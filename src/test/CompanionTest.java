package test;

import entities.helpers.Companion;
import enums.Item;
import enums.Location;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompanionTest {
    @Test
    void testCompanionInventoryExpansion() {
        Companion companion = new Companion("Верный Спутник", Location.FIELD);
        assertEquals(8, companion.inventory.length, "У Спутника должно быть 8 слотов");

        for (int i = 0; i < 8; i++) {
            companion.addItem(Item.MAGNIFIER);
        }

        companion.addItem(Item.FLASK);
        assertFalse(companion.hasItem(Item.FLASK), "Девятый предмет не должен поместиться");
    }
}