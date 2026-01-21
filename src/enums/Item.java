package enums;

public enum Item {
    NET("сачок"),
    FLASK("фляга"),
    NOTEBOOK("блокнот"),
    MAGNIFIER("лупа"),
    TEST_ITEM1("TEST_ITEM1");

    private final String title;
    Item(String t) {
        this.title = t;
    }
    public String getTitle() {
        return title;
    }
}