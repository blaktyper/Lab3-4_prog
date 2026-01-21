package test;
import entities.Entity;
import enums.*;

import exceptions.InvalidActionException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EntityTest {
    private Entity testEntity;
    private Location startLoc;

    private static class TestEntity extends Entity {
         public TestEntity(String name, Location loc, Skills skill) {
             super(name, loc,skill);
         }
         @Override public void performRole() {}
     }

    @BeforeEach
    void setUp() {
        testEntity = new TestEntity("Персонаж", Location.STUMP,Skills.STAY);
    }

    @Test
    void testAddItem() {

        Item flask = Item.FLASK;
        testEntity.addItem(flask);
        assertTrue(testEntity.hasItem(flask), "Предмет должен быть в инвентаре");
    }

    @Test
    void testInventoryOverflow() {

        int inventoriSize = testEntity.inventory.length;
        for (int i = 0; i <inventoriSize ; i++) {
                testEntity.addItem(Item.MAGNIFIER);
        }
        testEntity.addItem(Item.TEST_ITEM1);
        assertFalse(testEntity.hasItem(Item.TEST_ITEM1), "Предмет не влез в инвентарь");
    }

    @Test
    void testAddNullInventory(){

        InvalidActionException exception = assertThrows(InvalidActionException.class, () ->{
            testEntity.addItem(null);
        });
        assertEquals("Предмета не существует",exception.getMessage());
    }


    @Test
    void testMove(){

        testEntity.move(Location.FIELD);
        assertEquals(Location.FIELD, testEntity.location,"Персонаж не в FIELD ");
    }

    @Test
    void testMove2(){

        testEntity.move(Location.STUMP);
        assertEquals(Location.STUMP,testEntity.location,"Персонаж не в STUMP");
    }

    @Test
    void testMoveAndReturn(){

        assertEquals(Location.STUMP, testEntity.location, "Персонаж должен начинать на STUMP");

        testEntity.move(Location.FIELD);
        assertEquals(Location.FIELD,testEntity.location,"Персонаж должен быть в FIELD");

        testEntity.move(Location.STUMP);
        assertEquals(Location.STUMP, testEntity.location, "Персонаж должен вернуться в STUMP");
    }

    @Test
    void testDefaultStat(){
        assertEquals(Stat.NORMAL, testEntity.stat, "Начальное состояние должно быть NORMAL");
    }

    @Test
    void testChangeStat(){

        assertEquals(Stat.NORMAL,testEntity.stat,"Начальное состояние должно быть NORMAL");

        testEntity.setStat(Stat.THIRST);
        assertEquals(Stat.THIRST,testEntity.stat,"Состояние должно быть THIRST");

        testEntity.setStat(Stat.NORMAL);
        assertEquals(Stat.NORMAL, testEntity.stat, "Состояние должно вернуться к  NORMAL");

    }

    @Test
    void testHasItem() {
        Item magnifyingGlass = Item.MAGNIFIER;

        assertFalse(testEntity.hasItem(Item.MAGNIFIER), "В начале инвентарь должен быть пуст");


        testEntity.addItem(magnifyingGlass);
        assertTrue(testEntity.hasItem(Item.MAGNIFIER), "Метод hasItem должен найти добавленный предмет");
    }

    @Test
    void testToString(){

        String result = testEntity.toString();

        assertTrue(result.contains(testEntity.name), "toString должен содержать имя");
        assertTrue(result.contains(testEntity.location.getTitle()), "toString должен содержать название локации");
        assertTrue(result.startsWith("Персонаж:"), "toString должен начинаться с 'Персонаж:'");
    }

    @Test
    void testLogicalEquality(){

        TestEntity e1 = new TestEntity("Персонаж",Location.STUMP,Skills.STAY);
        TestEntity e2 = new TestEntity("Персонаж",Location.FIELD,Skills.JUMP);

        assertNotSame(e1,e2);

        assertEquals(e1,e2, "Персонажи должны быть равны, если их имена совпадают");
    }

    @Test
    void testMemoryAddress(){

        TestEntity e1 = new TestEntity("Персонаж",Location.STUMP,Skills.STAY);
        TestEntity e2 = new TestEntity("Персонаж",Location.STUMP,Skills.STAY);
        TestEntity e3 = new TestEntity("Другой",Location.STUMP,Skills.STAY);

        System.out.println("ID e1 = " + System.identityHashCode(e1));
        System.out.println("ID e1 = " + System.identityHashCode(e2));
        System.out.println("ID e1 = " + System.identityHashCode(e3));

        System.out.println(e1.hashCode());
        System.out.println(e2.hashCode());
        System.out.println(e3.hashCode());
    }

    @Test
    void testHashCode(){

        int initialHash = testEntity.hashCode();
        testEntity.move(Location.FIELD);
        testEntity.setSkill(Skills.STAY);

        assertEquals(initialHash, testEntity.hashCode(),"Хэш-код не должен меняться " +
                "при смене локации или навыка, так как имя осталось прежним");
    }


    @Test
    void testGetName() {

        assertEquals("Персонаж", testEntity.getName());
    }

    @Test
    void testChangeName(){

        TestEntity another = new TestEntity("Другой", Location.STUMP, Skills.STAY);

        System.out.println(" До: " + testEntity.getName() + " == " + another.getName() + " -> " + testEntity.equals(another));

        testEntity.name = "Другой";
        System.out.println(" имя изменено: теперь персонажа зовут " + testEntity.name);

        System.out.println(" После: " + testEntity.getName() + " == " + another.getName() + " -> " + testEntity.equals(another));

        assertEquals(testEntity, another);
    }

    @Test
    void testInstallTestSkillAssignment(){
        assertEquals(Skills.STAY, testEntity.skill,"Навык должен соответствовать переданному в конструктор");
        assertEquals("стоит",testEntity.skill.getTitle());
    }

    @Test
    void testAddNullSkill(){
        testEntity.setSkill(null);
        assertNull(testEntity.skill,"Поле skill должно стать null");
    }

    @Test
    void testSetNullSkillThrowsException() {
        assertThrows(InvalidActionException.class, () -> testEntity.setSkill(null));
    }

    @Test
    void testSetSkillSuccess() {
        testEntity.setSkill(Skills.RESEARCH);
        assertEquals(Skills.RESEARCH, testEntity.skill);
    }
}
