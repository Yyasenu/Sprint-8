import java.time.Duration;
import java.util.List;

public class MaxSessionsCountFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long maxMinutes = sessions.stream().
                mapToLong(session -> Duration.between(session.getStart(), session.getEnd())
                        .toMinutes())
                .max()
                .orElse(0);
        return new SleepAnalysisResult("Максимальная продолжительность сессии: ", maxMinutes);
    }

    @Override
    public String getName() { return "MaxSleepCount"; }
}