package enums;
public enum Stat {
    NORMAL("спокоен"),
    THIRST("жажда"),
    TRANSFORMED("трухлявый пень"),
    AFRAID("напуган");
    private final String title;
    Stat(String t) {
        this.title = t;
    }
    public String getTitle() {
        return title;
    }
}