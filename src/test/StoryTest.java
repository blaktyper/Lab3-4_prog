package test;

import entities.creatures.Grasshopper;
import entities.people.SevenAndHalf;
import enums.*;
import exceptions.InvalidActionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntityLogicTest {
    private SevenAndHalf sah;
    private Grasshopper hopper;

    @BeforeEach
    void setup() {
        sah = new SevenAndHalf("Тестовый Человек", Location.FIELD, Skills.STAY);
        hopper = new Grasshopper("Тестовый Кузнечик", Location.FIELD, Skills.STAY);
    }

    @Test
    @DisplayName("Проверка работы инвентаря")
    void testInventoryMechanics() {
        sah.addItem(Item.NET);
        assertTrue(sah.hasItem(Item.NET), "Предмет должен быть в инвентаре");
        assertFalse(sah.hasItem(Item.MAGNIFIER), "Этого предмета не должно быть");
    }

    @Test
    @DisplayName("Grasshopper меняет навык при наличии лупы")
    void testGrasshopperRoleWithItem() {
        hopper.addItem(Item.MAGNIFIER);
        hopper.performRole();
        assertEquals(Skills.RESEARCH, hopper.skill, "Кузнечик с лупой должен исследовать");
    }

    @Test
    @DisplayName("Grasshopper просто прыгает без лупы")
    void testGrasshopperRoleWithoutItem() {
        hopper.performRole();
        assertEquals(Skills.JUMP, hopper.skill, "Без лупы кузнечик должен прыгать");
    }

    @Test
    @DisplayName("Бросание исключения при установке null-навыка")
    void testInvalidSkillException() {
        assertThrows(InvalidActionException.class, () -> {
            sah.setSkill(null);
        }, "Установка null навыка должна вызывать RuntimeException");
    }

    @Test
    @DisplayName("Проверка корректности переопределения equals")
    void testEntityEquality() {
        SevenAndHalf sameSah = new SevenAndHalf("Тестовый Человек", Location.STUMP, Skills.RUN);
        assertEquals(sah, sameSah, "Сущности с одинаковыми именами должны быть равны");
    }
}