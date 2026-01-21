package environment;
import enums.*;
public class TimeOfDay {
    private DayPhase currentPhase;

    public TimeOfDay(DayPhase initialPhase) {
        this.currentPhase = initialPhase;
    }

    public void nextPhase() {

        this.currentPhase = currentPhase.next();

        System.out.println("Время сменилось на: " + currentPhase.getTitle() +
                  (currentPhase.getLightLevel() * 100) );
    }

    public DayPhase getCurrentPhase() { return currentPhase; }
}