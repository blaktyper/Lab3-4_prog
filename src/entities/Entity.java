
package entities;

import enums.*;
import exceptions.InvalidActionException;
import java.util.Objects;

public abstract class Entity implements InventoryProvider {
    public Skills skill;
    public  String name;
    public Location location;
    public Stat stat = Stat.NORMAL;
    public Item[] inventory = new Item[5];

    public Entity(String name, Location location, Skills skill) {
        this.name = name;
        this.location = location;
        this.skill = skill;
    }

    public abstract void performRole() throws exceptions.StoryException;

    public void setSkill(Skills newSkill) {
        if (newSkill == null) throw new InvalidActionException("Навык null не существует");
        this.skill = newSkill;
        System.out.println(" > " + name + " теперь использует навык: " + skill.getTitle());
    }

    @Override
    public void addItem(Item item) {
        if (item == null) throw new InvalidActionException("Предмет не существует!");
        for (int i = 0; i < inventory.length; i++) {
            if (inventory[i] == null) {
                inventory[i] = item;
                System.out.println(" + " + name + " теперь имеет: " + item.getTitle());
                return;
            }
        }
        System.out.println("Инвентарь " + name + " переполнен! " + item.getTitle() + " не поместился.");
    }

    @Override
    public boolean hasItem(Item target) {
        for (Item i : inventory) {
            if (i != null && i == target) return true;
        }
        return false;
    }

    public void setStat(Stat stat) {
        this.stat = stat;
        System.out.println(" ! СОСТОЯНИЕ: " + name + " -> " + stat.getTitle());
    }

    public void move(Location newLoc) {
        this.location = newLoc;
        System.out.println(name + " перемещается в локацию: " + newLoc.getTitle());
    }

    public String getName() {
        return name;
    }

    @Override public String toString() {
        return "Персонаж: " + name + " [" + location.getTitle() + "]";
    }

    @Override public boolean equals(Object o) {
        if (this == o)
            return true;
        if (!(o instanceof Entity entity))
            return false;
        return Objects.equals(name, entity.name);
    }

    @Override public int hashCode() {
        return Objects.hash(name);
    }
}