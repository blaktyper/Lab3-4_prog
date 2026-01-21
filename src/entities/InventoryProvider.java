package entities;
import enums.Item;

public interface InventoryProvider {
    void addItem(Item item);
    boolean hasItem(Item item);
}