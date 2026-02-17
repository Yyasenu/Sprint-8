import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ChronotypeAnalysisFunctionTest {

    @Test
    void testDominantLark() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 21, 0),
                        LocalDateTime.of(2025, 10, 2, 5, 0),
                        SleepQuality.GOOD),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 20, 0),
                        LocalDateTime.of(2025, 10, 3, 4, 0),
                        SleepQuality.NORMAL)
        );

        ChronotypeAnalysisFunction func = new ChronotypeAnalysisFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Хронотип пользователя:", result.getDescription());
        assertEquals(Chronotype.LARK, result.getValue());
    }

    @Test
    void testTieDoveDominant() {
        // Равное количество Owl и Lark → побеждает Dove (по логике determineDominantChronotype)
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 0, 30),
                        LocalDateTime.of(2025, 10, 1, 9, 30), // Owl
                        SleepQuality.NORMAL),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 21, 0),
                        LocalDateTime.of(2025, 10, 3, 5, 0),
                        SleepQuality.GOOD)
        );

        ChronotypeAnalysisFunction func = new ChronotypeAnalysisFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Хронотип пользователя", result.getDescription());
        assertEquals(Chronotype.DOVE, result.getValue());
    }
}
