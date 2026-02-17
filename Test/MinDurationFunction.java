import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MinimalSessionsCountFunctionTest {

    @Test
    void testMultipleSessions_ReturnsMinDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 1, 0),
                        SleepQuality.NORMAL
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 4, 1, 0),
                        LocalDateTime.of(2025, 10, 4, 10, 0),
                        SleepQuality.BAD
                )
        );

        MinimalSessionsCountFunction func = new MinimalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Минимальная продолжительность сессии (минут)", result.getDescription());
        assertEquals(120L, result.getValue());
    }

    @Test
    void testEmptySessionsList_ReturnsZero() {
        List<SleepingSession> sessions = List.of();

        MinimalSessionsCountFunction func = new MinimalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Минимальная продолжительность сессии (минут)", result.getDescription());
        assertEquals(0L, result.getValue());
    }

    @Test
    void testSingleSession_ReturnsItsDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.GOOD
                )
        );

        MinimalSessionsCountFunction func = new MinimalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Минимальная продолжительность сессии (минут)", result.getDescription());
        assertEquals(480L, result.getValue());
    }
}
