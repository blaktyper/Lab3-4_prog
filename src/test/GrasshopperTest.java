package test;

import entities.creatures.Grasshopper;
import enums.Item;
import enums.Location;
import enums.Skills;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GrasshopperTest {
    @Test
    void testPerformRoleWithMagnifier() {
        Grasshopper hopper = new Grasshopper("Исследователь", Location.STUMP, Skills.JUMP);
        hopper.addItem(Item.MAGNIFIER);
        hopper.performRole();
        assertEquals(Skills.RESEARCH, hopper.skill, "С лупой кузнечик должен сменить навык на RESEARCH");
    }

    @Test
    void testPerformRoleWithoutItems() {
        Grasshopper hopper = new Grasshopper("Кузнечик", Location.FIELD, Skills.STAY);
        hopper.performRole();
        assertEquals(Skills.JUMP, hopper.skill, "Без предметов кузнечик должен просто прыгать");
    }
}