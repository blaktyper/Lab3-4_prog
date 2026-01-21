package entities.enemies;

import entities.Entity;
import enums.*;

public class Monster extends Enemy {
    public Monster(String name, Location loc) {
        super(name, loc, 80);
    }

    @Override
    public void scare(Entity target) {
        System.out.println(name + " внезапно рычит на " + target.getName() + "!");
        target.setStat(Stat.AFRAID);
    }

    @Override
    public void performRole() {
        System.out.println(name + " прячется в тени локации " + location.getTitle());
    }
}
