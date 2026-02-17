import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;


class MaxSessionsCountFunctionTest {

    @Test
    void testMultipleSessions_ReturnsMaxDuration() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 3, 0),
                        SleepQuality.NORMAL
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 4, 1, 0),
                        LocalDateTime.of(2025, 10, 4, 10, 0),
                        SleepQuality.BAD
                )
        );

        MaxSessionsCountFunction func = new MaxSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Максимальная продолжительность сессии (минут)", result.getDescription());
        assertEquals(540L, result.getValue());
    }

    @Test
    void testEmptySessionsList_ReturnsZero() {
        List<SleepingSession> sessions = List.of();

        MaxSessionsCountFunction func = new MaxSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);


        assertEquals("Максимальная продолжительность сессии (минут)", result.getDescription());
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

        MaxSessionsCountFunction func = new MaxSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);


        assertEquals("Максимальная продолжительность сессии (минут)", result.getDescription());
        assertEquals(480L, result.getValue());
    }
}
