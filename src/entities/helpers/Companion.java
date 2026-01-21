package entities.helpers;
import entities.Entity;
import enums.*;
public class Companion extends Helper {

    public Companion(String name, Location loc) {
        super(name, loc, Skills.STAY);
        this.inventory = new Item[8];
        System.out.println(name + " подготовил сумку побольше (слотов: " + inventory.length + ")");
    }

    @Override
    public void performRole() {
        System.out.println(name + " верно следует за группой и несет вещи.");
    }

    public void support(Entity leader) {
        System.out.println(name + " подбадривает " + leader.getName());
        leader.setStat(Stat.NORMAL);
    }
}