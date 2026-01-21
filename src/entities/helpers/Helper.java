package entities.helpers;

import entities.Entity;
import enums.*;

public abstract class Helper extends Entity {
    public Helper(String name, Location loc, Skills skill) {
        super(name, loc, skill);
    }
}

