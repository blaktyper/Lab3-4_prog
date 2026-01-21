package test;

import entities.enemies.Monster;
import entities.people.Human;
import enums.Location;
import enums.Skills;
import enums.Stat;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MonsterTest {
    @Test
    void testScareChangesVictimStat() {
        Monster monster = new Monster("Громила", Location.STUMP);
        Human victim = new Human("Бедолага", Location.STUMP, Skills.STAY);
        monster.scare(victim);
        assertEquals(Stat.AFRAID, victim.stat, "Монстр должен вводить жертву в состояние AFRAID");
    }
}