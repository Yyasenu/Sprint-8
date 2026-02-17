import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TotalSessionsCountFunctionTest {

    @Test
    void testNormalCase() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 4, 0),
                        SleepQuality.NORMAL)
        );

        TotalSessionsCountFunction func = new TotalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Общее количество сессий сна", result.getDescription());
        assertEquals(2, result.getValue());
    }

    @Test
    void testEmptyList() {
        List<SleepingSession> sessions = List.of();

        TotalSessionsCountFunction func = new TotalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Общее количество сессий сна", result.getDescription());
        assertEquals(0, result.getValue());
    }

    @Test
    void testSingleSession() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.BAD)
        );

        TotalSessionsCountFunction func = new TotalSessionsCountFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Общее количество сессий сна", result.getDescription());
        assertEquals(1, result.getValue());
    }
}
