package entities.creatures;
import entities.Entity;
import enums.*;

public class Grasshopper extends Entity {
    public Grasshopper(String name, Location loc, Skills skill) {
        super(name, loc, skill);
    }


    public void performRole() {
        if (hasItem(Item.MAGNIFIER)) {
            setSkill(Skills.RESEARCH);
            System.out.println(name + " демонстративно изучает всё через лупу, ища смысл.");
        } else {
            setSkill(Skills.JUMP);
            System.out.println(name + " просто прыгает рядом.");
        }
    }
}