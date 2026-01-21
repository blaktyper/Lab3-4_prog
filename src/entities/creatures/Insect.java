package entities.creatures;

import entities.Entity;
import enums.*;

public abstract class Insect extends Entity {
    protected double bodyLength;

    public Insect(String name, Location loc, Skills skill, double bodyLength) {
        super(name, loc, skill);
        this.bodyLength = bodyLength;
    }

    public void chirp() {
        System.out.println(name + " издает характерное стрекотание.");
    }
}