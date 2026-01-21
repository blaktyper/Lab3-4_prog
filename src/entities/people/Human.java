package entities.people;
import entities.Entity;
import enums.*;

public class Human extends Entity {
    public Human(String name, Location loc, Skills skill){
        super(name, loc, skill);
    }
    @Override
    public void performRole(){
        setSkill(Skills.STAY);
        System.out.println(name + " просто стоит и слушает.");
    }
}