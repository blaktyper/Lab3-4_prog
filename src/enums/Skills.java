package enums;
public enum Skills {
    JUMP("прыгает"),
    RUN("бежит"),
    STAY("стоит"),
    RESEARCH("ищет изъяны через лупу"),
    PREACH("вещает как оратор");

    private final String title;
    Skills(String t) { this.title = t; }
    public String getTitle() { return title; }
}