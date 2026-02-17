import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AverageDurationFunctionTest {

    @Test
    void testAverageDuration_NormalCase() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 22, 0),
                        LocalDateTime.of(2025, 10, 2, 6, 0),  // 480 мин
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 23, 0),
                        LocalDateTime.of(2025, 10, 3, 3, 0),  // 240 мин
                        SleepQuality.NORMAL
                )
        );

        AverageDurationFunction func = new AverageDurationFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Средняя продолжительность сна (минут)", result.getDescription());
        assertEquals(360L, result.getValue());
    }

    @Test
    void testAverageDuration_SingleSession() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 23, 0),
                        LocalDateTime.of(2025, 10, 2, 7, 0),
                        SleepQuality.BAD
                )
        );

        AverageDurationFunction func = new AverageDurationFunction();
        SleepAnalysisResult result = func.apply(sessions);

        assertEquals("Средняя продолжительность сна (минут)", result.getDescription());
        assertEquals(480L, result.getValue());
    }

    @Test
    void testAverageDuration_FractionalResult_Rounded() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 0, 0),
                        LocalDateTime.of(2025, 10, 1, 1, 30),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 0, 0),
                        LocalDateTime.of(2025, 10, 2, 2, 30),
                        SleepQuality.NORMAL
                )
        );

        AverageDurationFunction func = new AverageDurationFunction();
        SleepAnalysisResult result = func.apply(sessions);

        double exactAverage = (90 + 150) / 2.0;
        assertEquals("Средняя продолжительность сна (минут)", result.getDescription());
        assertEquals((long) Math.round(exactAverage), result.getValue());
    }

    @Test
    void testAverageDuration_RoundingUp() {
        List<SleepingSession> sessions = Arrays.asList(
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 1, 0, 0),
                        LocalDateTime.of(2025, 10, 1, 1, 40),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 2, 0, 0),
                        LocalDateTime.of(2025, 10, 2, 2, 50),
                        SleepQuality.NORMAL
                ),
                new SleepingSession(
                        LocalDateTime.of(2025, 10, 3, 0, 0),
                        LocalDateTime.of(2025, 10, 3, 2, 0),
                        SleepQuality.BAD
                )
        );

        AverageDurationFunction func = new AverageDurationFunction();
        SleepAnalysisResult result = func.apply(sessions);

        double exactAverage = (100 + 170 + 120) / 3.0;
        assertEquals("Средняя продолжительность сна (минут)", result.getDescription());
        assertEquals((long) Math.round(exactAverage), result.getValue());
    }
}
