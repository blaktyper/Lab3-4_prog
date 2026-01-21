package entities.people;
import entities.Entity;
import enums.*;

public class SevenAndHalf extends Entity {
    public SevenAndHalf(String name, Location loc, Skills skill) {
        super(name, loc, skill);
    }

    @Override
    public void performRole() {
        setSkill(Skills.PREACH);
        System.out.println(name + " вещает с пня, размахивая сачком.");
    }
}