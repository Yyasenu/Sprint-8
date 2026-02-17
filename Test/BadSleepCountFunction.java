import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BadSleepCountFunctionTest {

    @Test
    void testNoBadSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 4, 0),
                        SleepQuality.NORMAL
                )
        );

        BadSleepCountFunction func = new BadSleepCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество сессий плохого сна", result.getDescription());
        assertEquals(0L, result.getValue());
    }

    @Test
    void testAllBadSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.BAD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 4, 0),
                        SleepQuality.BAD
                )
        );

        BadSleepCountFunction func = new BadSleepCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество сессий плохого сна", result.getDescription());
        assertEquals(2L, result.getValue());
    }

    @Test
    void testEmptyList() {
        List<SleepingSession> sessions = List.of();

        BadSleepCountFunction func = new BadSleepCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество сессий плохого сна", result.getDescription());
        assertEquals(0L, result.getValue());
    }

    @Test
    void testSingleGoodSession() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                )
        );

        BadSleepCountFunction func = new BadSleepCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Количество сессий плохого сна", result.getDescription());
        assertEquals(0L, result.getValue());
    }
}
