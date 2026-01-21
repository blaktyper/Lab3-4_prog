package enums;
public enum Location {
    FIELD("поле"),
    STUMP("пень");
    private final String title;
    Location(String t) { this.title = t; }
    public String getTitle() { return title; }
}