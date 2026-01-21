package entities.enemies;

import entities.Entity;
import enums.*;

public abstract class Enemy extends Entity {
    protected int dangerLevel;

    public Enemy(String name, Location loc, int dangerLevel) {
        super(name, loc, Skills.STAY);
        this.dangerLevel = dangerLevel;
    }

    public abstract void scare(Entity target);
}


