package test;
import enums.DayPhase;
import environment.TimeOfDay;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TimeOfDayTest {

    @Test
    void testNextPhaseCycle() {
        TimeOfDay time = new TimeOfDay(DayPhase.MORNING);

        time.nextPhase();
        assertEquals(DayPhase.DAY, time.getCurrentPhase(), "После утра должен быть день");

        time.nextPhase();
        assertEquals(DayPhase.EVENING, time.getCurrentPhase(), "После дня должен быть вечер");

        time.nextPhase();
        assertEquals(DayPhase.NIGHT, time.getCurrentPhase(), "После вечера должна быть ночь");

        time.nextPhase();
        assertEquals(DayPhase.MORNING, time.getCurrentPhase(), "После ночи цикл должен вернуться к утру");
    }

    @Test
    void testLightLevels() {
        assertEquals(1.0, DayPhase.DAY.getLightLevel(), 0.001);
        assertEquals(0.1, DayPhase.NIGHT.getLightLevel(), 0.001);
    }
}