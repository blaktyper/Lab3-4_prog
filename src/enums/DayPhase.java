package enums;

public enum DayPhase {

    MORNING("Утро", 0.5),
    DAY("День", 1.0),
    EVENING("Вечер", 0.3),
    NIGHT("Ночь", 0.1);

    private final String title;
    private final double lightLevel;

    DayPhase(String title, double lightLevel) {
        this.title = title;
        this.lightLevel = lightLevel;
    }


    public DayPhase next() {
        return switch (this) {
            case MORNING -> DAY;
            case DAY     -> EVENING;
            case EVENING -> NIGHT;
            case NIGHT   -> MORNING;
        };
    }

    public double getLightLevel() { return lightLevel; }
    public String getTitle() { return title; }
}