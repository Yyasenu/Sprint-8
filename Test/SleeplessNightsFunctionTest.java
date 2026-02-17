import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class SleeplessNightsFunctionTest {

    @Test
    void testSingleNightWithNoSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 7, 0),
                        LocalDateTime.of(2025, 10, 1, 12, 0),
                        SleepQuality.BAD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 5, 0),
                        LocalDateTime.of(2025, 10, 2, 10, 0),
                        SleepQuality.NORMAL
                )
        );

        SleeplessNightsFunction func = new SleeplessNightsFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество бессонных ночей", result.getDescription());
        assertEquals(1L, result.getValue());
    }

    @Test
    void testNoSessionsInNight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 7, 0),
                        LocalDateTime.of(2025, 10, 1, 12, 0),
                        SleepQuality.BAD
                )
        );

        SleeplessNightsFunction func = new SleeplessNightsFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество бессонных ночей", result.getDescription());
        assertEquals(1L, result.getValue());
    }
}
