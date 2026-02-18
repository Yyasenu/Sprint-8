import java.time.Duration;
import java.util.List;

public class MinimalSessionsCountFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long minMinutes = sessions.stream()
                .mapToLong(session -> Duration.between(session.getStart(), session.getEnd())
                        .toMinutes())
                .min()
                .orElse(0);
        return new SleepAnalysisResult("Минимальная продолжительность сессии: ", minMinutes);
    }

    @Override
    public String getName() {
        return "MinimalSleepCount";
    }
}
